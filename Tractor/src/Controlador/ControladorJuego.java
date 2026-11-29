package Controlador;

import Modelo.Auto;
import Modelo.Fondo;
import Modelo.Juego;
import Modelo.Obstaculo;
import Vista.PanelJuego;
import Vista.VentanaJuego;

import javax.sound.sampled.Clip;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import javax.swing.Timer;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

// CONTROLADOR: coordina el modelo (Juego, Auto, Obstaculo, Fondo) con la vista (PanelJuego, VentanaJuego).
// Contiene el ciclo del juego, las colisiones, la invencibilidad, los sonidos y el fin de la partida.
/**
 * Coordina el estado del juego, el movimiento, las colisiones, los sonidos y los controles.
 */

public class ControladorJuego {

    /** Crea el controlador que coordina una partida. */
    public ControladorJuego() {
    }

    // Modelo
    private Juego juego;
    private Auto auto;
    private Obstaculo obstaculo;
    private Fondo fondo;

    // Vista
    private PanelJuego panel;
    private VentanaJuego ventana;

    // Sonidos del juego
    private Clip sonidoChoque;
    private Clip sonidoSalto;
    private Clip sonidoGamerOver;
    private Clip sonidoMusicafondo;

    // Temporizador que actualiza el movimiento y los gráficos del videojuego
    /** Indica si el ciclo del juego debe continuar. */
    private volatile boolean juegoActivo;

    /** Hilo que programa las actualizaciones y animaciones de la partida. */
    private Thread hiloJuego;

    // Temporizador que cuenta el tiempo transcurrido (cada segundo)
    private Timer timerTiempo;

    // Temporizador de la invencibilidad
    private Timer timerInvencible;

    // Control opcional de joystick/gamepad físico
    private ControladorJoystick controladorJoystick;
    private boolean resultadoRegistrado;

    // Inicializa y arranca una nueva partida
    /**
     * Solicita el nombre y configura el modelo, la vista, los temporizadores y los controles.
     */

    public void iniciar() {

        // Mantiene la música de la portada durante el ingreso del nombre,
        // incluso al elegir jugar de nuevo después de un Game Over.
        ControladorBienvenida.reproducirMusicaInicio();

        // Solicita un nombre. Cancelar o cerrar el diálogo regresa a la portada;
        // un campo vacío muestra un aviso y vuelve a solicitarlo.
        String nombre;
        while (true) {
            nombre = JOptionPane.showInputDialog(null, "Ingrese el nombre del jugador");

            if (nombre == null) {
                ControladorBienvenida.detenerMusicaInicio();
                new ControladorBienvenida().iniciar();
                return;
            }

            nombre = nombre.trim();
            if (!nombre.isEmpty()) {
                break;
            }

            JOptionPane.showMessageDialog(
                    null,
                    "No se ha ingresado un nombre. Por favor, escribe el nombre del jugador.",
                    "Nombre requerido",
                    JOptionPane.WARNING_MESSAGE
            );
        }

        ControladorBienvenida.detenerMusicaInicio();

        // Crea el modelo (todas las variables comienzan en su valor inicial)
        juego = new Juego();
        juego.setNombreJugador(nombre);
        auto = new Auto();
        obstaculo = new Obstaculo();
        fondo = new Fondo();

        // Crea la vista
        panel = new PanelJuego(juego, auto, obstaculo, fondo);
        ventana = new VentanaJuego(panel);

        // Sonidos
        sonidoChoque = ControladorSonido.cargarSonido("/Resource/ChoqueVaca.wav");
        sonidoSalto = ControladorSonido.cargarSonido("/Resource/salto.wav");
        sonidoGamerOver = ControladorSonido.cargarSonido("/Resource/sonidoGamerOver (1).wav");
        sonidoMusicafondo = ControladorSonido.cargarSonido("/Resource/MusicaFondo.wav");

        if (sonidoMusicafondo != null) {
            sonidoMusicafondo.loop(Clip.LOOP_CONTINUOUSLY);
            sonidoMusicafondo.start();
        }

        // Teclado
        panel.addKeyListener(new Teclado(this));

        // Timer encargado de aumentar el tiempo de juego cada segundo
        timerTiempo = new Timer(1000, e -> {
            // Incrementa el tiempo mientras la partida siga activa
            if (!juego.isJuegoFinalizado()) {
                juego.aumentarTiempo();
            }
            panel.repaint();
        });

        // Timer encargado de actualizar continuamente el movimiento y los gráficos del videojuego
        ventana.setVisible(true);

        controladorJoystick = new ControladorJoystick(this);
        boolean joystickDetectado = controladorJoystick.iniciar();
        if (!joystickDetectado) {
            JOptionPane.showMessageDialog(
                    ventana,
                    "No se detectó un joystick o gamepad. Puedes jugar con la barra espaciadora.\n\n"
                            + controladorJoystick.getMensajeDiagnostico(),
                    "Control adicional no detectado",
                    JOptionPane.INFORMATION_MESSAGE
            );
        }

        ventana.addWindowListener(new WindowAdapter() {
            /**
             * Ejecuta la operación windowClosing de la clase ControladorJuego.
             * @param evento dato recibido por este método
             */

            @Override
            public void windowClosing(WindowEvent evento) {
                juego.setJuegoFinalizado(true);
                registrarResultado();
                detenerHiloJuego();
                timerTiempo.stop();
                if (timerInvencible != null) {
                    timerInvencible.stop();
                }
                if (controladorJoystick != null) {
                    controladorJoystick.detener();
                }
                ControladorSonido.detener(sonidoMusicafondo);
            }
        });

        timerTiempo.start();
        iniciarHiloJuego();
    }

    /**
     * Inicia el ciclo de animación de la partida en un hilo independiente.
     * Las actualizaciones se ejecutan en el hilo de eventos de Swing.
     */
    private void iniciarHiloJuego() {
        juegoActivo = true;
        hiloJuego = new Thread(() -> {
            while (juegoActivo) {
                try {
                    SwingUtilities.invokeAndWait(() -> {
                        if (juegoActivo && !juego.isJuegoFinalizado()) {
                            actualizar();
                            panel.repaint();
                        }
                    });
                    Thread.sleep(10);
                } catch (InterruptedException interrupcion) {
                    Thread.currentThread().interrupt();
                    break;
                } catch (java.lang.reflect.InvocationTargetException error) {
                    juegoActivo = false;
                    System.err.println("Error en el ciclo del juego: " + error.getCause());
                }
            }
        }, "hilo-juego");

        hiloJuego.setDaemon(true);
        hiloJuego.start();
    }

    /**
     * Detiene el ciclo de animación si el hilo está activo.
     */
    private void detenerHiloJuego() {
        juegoActivo = false;
        if (hiloJuego != null) {
            hiloJuego.interrupt();
        }
    }

    // Actualiza la posición de todos los elementos del juego
    private void actualizar() {
        moverObstaculo();
        auto.mover(panel.getWidth());
        fondo.mover();
    }

    // Movimiento del obstáculo y reglas de puntaje, nivel y colisión
    private void moverObstaculo() {

        // Durante la invencibilidad solo avanza la vaca verde. Al tocar al
        // tractor entrega una vida y desaparece hasta que termine el poder.
        if (juego.isInvencible()) {
            if (!juego.isVacaVisible()) {
                return;
            }

            if (obstaculo.colision(auto)) {
                juego.recuperarVida();
                juego.setVacaVisible(false);
                return;
            }

            if (obstaculo.salioDePantalla()) {
                juego.setVacaVisible(false);
                return;
            }

            obstaculo.mover();
            return;
        }

        if (!juego.isVacaVisible()) {
            return;
        }

        // Si sale de pantalla
        if (obstaculo.salioDePantalla()) {
            juego.sumarPunto();
            obstaculo.reaparecer();

            // Subir nivel
            int puntos = juego.getPuntos();
            if (puntos == 10|| puntos == 20 || puntos == 30|| puntos == 40) {
                obstaculo.aumentarVelocidad();
                juego.subirNivel();
                obstaculo.aparecerVacaVerde();
                juego.setVacaVisible(true);

                // Activar invencibilidad
                juego.setInvencible(true);
                contadorInvencibilidad();
            }

        } else {
            // Detectar colisión
            if (obstaculo.colision(auto)) {

                // Solo quitar vida si NO es invencible
                if (!juego.isInvencible()) {
                    pierdeVida();

                    // Reiniciar posición de la vaca
                    obstaculo.reaparecer();
                }

            } else {
                // Movimiento normal
                obstaculo.mover();
            }
        }
    }

    // Acción del jugador: salto del tractor (la llama Teclado al presionar espacio)
    /**
     * Activa el salto y reproduce el sonido correspondiente.
     */

    public void saltar() {
        // Reproducir sonido salto
        if (sonidoSalto != null) {
            sonidoSalto.setFramePosition(0);
            sonidoSalto.start();
        }
        // Activa el salto del tractor
        auto.saltar();
    }

    //INVENCIBILIDAD
    private void contadorInvencibilidad() {

        if (timerInvencible != null && timerInvencible.isRunning()) {
            timerInvencible.stop();
        }

        juego.setInvencible(true);
        juego.setContadorInvencible(10);

        timerInvencible = new Timer(1000, e -> {

            juego.restarContadorInvencible();

            if (juego.getContadorInvencible() <= 0) {
                // Aleja la vaca antes de que vuelva a ser normal para evitar
                // que termine la invencibilidad encima del tractor.
                obstaculo.reaparecer();
                juego.setInvencible(false);
                juego.setVacaVisible(true);
                juego.setProtegido(true); // evita daño inmediato al salir

                Timer reset = new Timer(300, ev -> juego.setProtegido(false));
                reset.setRepeats(false);
                reset.start();
                ((Timer) e.getSource()).stop();
            }
        });

        timerInvencible.start();
    }

    private void pierdeVida() {

        // cuando la vaca termina la invencibilidad reinicia nuevamente
        if (juego.isProtegido() || juego.isInvencible()) {
            return;
        }
        juego.perderVida();
        juego.setProtegido(true);

        ControladorSonido.reproducir(sonidoChoque);

        Timer bloqueo = new Timer(1000, e -> juego.setProtegido(false));
        bloqueo.setRepeats(false);
        bloqueo.start();

        // Finaliza la partida
        if (juego.getVidas() <= 0) {
            finJuego();
        }
    }

    //GAME OVER
    private void finJuego() {

        juego.setJuegoFinalizado(true);
        detenerHiloJuego();
        timerTiempo.stop();
        if (timerInvencible != null) {
            timerInvencible.stop();
        }
        if (controladorJoystick != null) {
            controladorJoystick.detener();
        }

        ControladorSonido.detener(sonidoMusicafondo);
        ControladorSonido.reproducir(sonidoGamerOver);

        // Cierra la partida fuera del ciclo de actualización
        SwingUtilities.invokeLater(this::terminarPartida);
    }

    /** Registra una sola vez el resultado, al perder o al cerrar la ventana. */
    private void registrarResultado() {
        if (resultadoRegistrado) {
            return;
        }
        resultadoRegistrado = true;
        if (juego.getNombreJugador() != null && !juego.getNombreJugador().isEmpty()) {
            Juego.registrarJugador(juego.getNombreJugador(), juego.getPuntos(), juego.getTiempo());
        }
    }
    // Guarda la partida, muestra el ranking y permite volver a la portada o jugar de nuevo
    private void terminarPartida() {

        // Cierra y libera los recursos de la ventana del juego
        ventana.dispose();

        registrarResultado();

        Juego.ordenarRanking();
        String ranking = Juego.totalJugadores == 0
                ? "No hay jugadores registrados aún"
                : Juego.mostrarRankingRecursivo(0, "");

        String resumen = "GAME OVER\n"
                + "Jugador: " + juego.getNombreJugador() + "\n"
                + "Puntaje: " + juego.getPuntos() + " puntos\n"
                + "Tiempo: " + juego.getTiempo() + " segundos\n\n"
                + "TOP JUGADORES\n\n" + ranking;

        Object[] opciones = {"VOLVER AL INICIO", "JUGAR DE NUEVO"};
        int opcion = JOptionPane.showOptionDialog(
                null,
                resumen,
                "Fin del juego",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.INFORMATION_MESSAGE,
                null,
                opciones,
                opciones[0]
        );

        if (opcion == 1) {
            new ControladorJuego().iniciar();
        } else {
            new ControladorBienvenida().iniciar();
        }
    }
}