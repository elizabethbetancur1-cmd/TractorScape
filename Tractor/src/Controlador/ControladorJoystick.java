package Controlador;

import net.java.games.input.Component;
import net.java.games.input.Controller;
import net.java.games.input.ControllerEnvironment;

import javax.swing.SwingUtilities;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.IdentityHashMap;
import java.util.Map;
import java.util.ArrayList;
import java.util.List;

/**
 * Detecta un joystick o gamepad físico con JInput y usa sus botones para saltar.
 * El sondeo se ejecuta en un hilo daemon para no detener la interfaz de Swing.
 */
public class ControladorJoystick {

    private final ControladorJuego controladorJuego;
    private final Map<Component, Boolean> estadoBotones = new IdentityHashMap<>();
    private volatile boolean activo;
    private volatile Controller joystick;
    private Thread hiloSondeo;
    private volatile String mensajeDiagnostico = "JInput no encontró un mando compatible.";
    private static final long INTERVALO_RECONEXION_MS = 1500L;

    /**
     * Crea el controlador del joystick asociado a la partida.
     *
     * @param controladorJuego controlador que recibe la acción de salto
     */
    public ControladorJoystick(ControladorJuego controladorJuego) {
        this.controladorJuego = controladorJuego;
    }

    /**
     * Busca un gamepad conectado y comienza el sondeo. Si no hay uno, mantiene
     * activo el hilo para volver a buscarlo mientras la partida continúa.
     *
     * @return {@code true} si se detectó un mando al iniciar la partida
     */
    public boolean iniciar() {
        if (activo) {
            return joystick != null;
        }

        estadoBotones.clear();
        joystick = null;
        activo = true;
        boolean detectado = conectarJoystick();

        hiloSondeo = new Thread(this::sondearBotones, "sondeo-joystick");
        hiloSondeo.setDaemon(true);
        hiloSondeo.start();
        return detectado;
    }

    /** Detiene el hilo de lectura del dispositivo. */
    public void detener() {
        activo = false;
        if (hiloSondeo != null) {
            hiloSondeo.interrupt();
        }
    }

    /** Vuelve a enumerar los dispositivos creando un entorno JInput nuevo. */
    private boolean conectarJoystick() {
        try {
            configurarRutaNativa();
            Controller[] dispositivos = consultarDispositivosActuales();
            Controller encontrado = buscarJoystick(dispositivos);

            if (encontrado == null) {
                joystick = null;
                mensajeDiagnostico = describirDispositivos(dispositivos);
                return false;
            }

            if (!encontrado.poll()) {
                joystick = null;
                mensajeDiagnostico = "JInput encontró un mando, pero no respondió. Comprueba que siga conectado.";
                return false;
            }

            estadoBotones.clear();
            joystick = encontrado;
            mensajeDiagnostico = "Mando detectado: " + encontrado.getName();
            return true;
        } catch (RuntimeException | LinkageError | ReflectiveOperationException error) {
            joystick = null;
            Throwable causa = error instanceof java.lang.reflect.InvocationTargetException
                    && error.getCause() != null ? error.getCause() : error;
            mensajeDiagnostico = "No se pudo consultar el mando con JInput: "
                    + causa.getClass().getSimpleName() + " - " + causa.getMessage();
            return false;
        }
    }

    /** Crea un entorno nuevo para evitar reutilizar la lista de dispositivos en caché. */
    private Controller[] consultarDispositivosActuales() throws ReflectiveOperationException {
        Class<?> claseEntorno = Class.forName("net.java.games.input.DefaultControllerEnvironment");
        java.lang.reflect.Constructor<?> constructor = claseEntorno.getDeclaredConstructor();
        constructor.setAccessible(true);
        ControllerEnvironment entorno = (ControllerEnvironment) constructor.newInstance();
        return entorno.getControllers();
    }

    /** Espera el intervalo indicado mientras el controlador siga activo. */
    private boolean esperar(long milisegundos) {
        try {
            Thread.sleep(milisegundos);
            return activo;
        } catch (InterruptedException interrupcion) {
            Thread.currentThread().interrupt();
            return false;
        }
    }
    /**
     * Configura la carpeta local que contiene las bibliotecas nativas de JInput.
     *
     * @throws IllegalStateException si no se encuentran las bibliotecas de Windows
     */
    private void configurarRutaNativa() {
        Path carpetaProyecto = Paths.get(System.getProperty("user.dir")).toAbsolutePath();

        for (int nivel = 0; carpetaProyecto != null && nivel < 6; nivel++) {
            Path[] ubicaciones = {
                    carpetaProyecto.resolve("lib").resolve("natives"),
                    carpetaProyecto.resolve("Programacion orientada a objetos").resolve("lib").resolve("natives"),
                    carpetaProyecto.resolve("Programacion orientada a objetos").resolve("Programacion orientada a objetos")
                            .resolve("lib").resolve("natives")
            };

            for (Path carpetaNativa : ubicaciones) {
                if (Files.isDirectory(carpetaNativa)
                        && Files.exists(carpetaNativa.resolve("jinput-raw_64.dll"))) {
                    System.setProperty("net.java.games.input.librarypath", carpetaNativa.toString());
                    return;
                }
            }
            carpetaProyecto = carpetaProyecto.getParent();
        }

        throw new IllegalStateException("No se encontraron las bibliotecas nativas de JInput.");
    }

    /**
     * Selecciona el primer dispositivo cuyo tipo sea joystick o gamepad.
     *
     * @return dispositivo encontrado, o {@code null} si no hay uno conectado
     */
    private Controller buscarJoystick(Controller[] dispositivos) {
        // Primero se prefieren los tipos habituales de mando.
        for (Controller dispositivo : dispositivos) {
            Controller.Type tipo = dispositivo.getType();
            if ((tipo == Controller.Type.STICK || tipo == Controller.Type.GAMEPAD)
                    && tieneBotones(dispositivo)) {
                return dispositivo;
            }
        }

        // Algunos mandos, incluidos ciertos controles de PlayStation, pueden
        // aparecer con tipo UNKNOWN. Se aceptan si exponen botones físicos,
        // evitando seleccionar el mouse o el teclado.
        for (Controller dispositivo : dispositivos) {
            Controller.Type tipo = dispositivo.getType();
            if (tipo != Controller.Type.MOUSE && tipo != Controller.Type.KEYBOARD
                    && tieneBotones(dispositivo)) {
                return dispositivo;
            }
        }
        return null;
    }

    private boolean tieneBotones(Controller dispositivo) {
        for (Component componente : dispositivo.getComponents()) {
            if (componente.getIdentifier() instanceof Component.Identifier.Button) {
                return true;
            }
        }
        return false;
    }

    /**
     * Devuelve los detalles que ayudan a identificar por qué no se encontró el mando.
     *
     * @return diagnóstico de JInput y de los dispositivos enumerados
     */
    public String getMensajeDiagnostico() {
        return mensajeDiagnostico;
    }

    private String describirDispositivos(Controller[] dispositivos) {
        if (dispositivos == null || dispositivos.length == 0) {
            return "JInput no enumeró dispositivos de entrada. Comprueba que el mando esté conectado antes de iniciar.";
        }

        List<String> detectados = new ArrayList<>();
        for (Controller dispositivo : dispositivos) {
            int cantidadBotones = 0;
            for (Component componente : dispositivo.getComponents()) {
                if (componente.getIdentifier() instanceof Component.Identifier.Button) {
                    cantidadBotones++;
                }
            }
            detectados.add(dispositivo.getName() + " (" + dispositivo.getType()
                    + ", botones: " + cantidadBotones + ")");
        }
        return "JInput encontró dispositivos, pero ninguno expone botones compatibles: "
                + String.join("; ", detectados);
    }

    /**
     * Sondea el control y envía un salto al presionar cualquier botón físico.
     */
    private void sondearBotones() {
        while (activo) {
            Controller mandoActual = joystick;
            if (mandoActual == null) {
                if (!esperar(INTERVALO_RECONEXION_MS)) {
                    break;
                }
                if (activo) {
                    conectarJoystick();
                }
                continue;
            }

            boolean conectado;
            try {
                conectado = mandoActual.poll();
            } catch (RuntimeException | LinkageError error) {
                conectado = false;
            }

            if (!conectado) {
                joystick = null;
                estadoBotones.clear();
                mensajeDiagnostico = "El mando se desconectó. Se volverá a buscar automáticamente.";
                continue;
            }

            try {
                for (Component componente : mandoActual.getComponents()) {
                    if (!(componente.getIdentifier() instanceof Component.Identifier.Button)) {
                        continue;
                    }

                    boolean presionado = componente.getPollData() > 0.5f;
                    boolean estabaPresionado = estadoBotones.getOrDefault(componente, false);
                    if (presionado && !estabaPresionado) {
                        SwingUtilities.invokeLater(controladorJuego::saltar);
                    }
                    estadoBotones.put(componente, presionado);
                }
            } catch (RuntimeException | LinkageError error) {
                joystick = null;
                estadoBotones.clear();
                mensajeDiagnostico = "El mando se desconectó. Se volverá a buscar automáticamente.";
            }

            if (!esperar(8)) {
                break;
            }
        }
    }
}
