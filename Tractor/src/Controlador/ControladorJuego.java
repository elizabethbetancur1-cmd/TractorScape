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

// CONTROLADOR: coordina el modelo (Juego, Auto, Obstaculo, Fondo) con la vista (PanelJuego, VentanaJuego).
// Contiene el ciclo del juego, las colisiones, la invencibilidad, los sonidos y el fin de la partida.
public class ControladorJuego {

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
    private Timer timerJuego;

    // Temporizador que cuenta el tiempo transcurrido (cada segundo)
    private Timer timerTiempo;

    // Temporizador de la invencibilidad
    private Timer timerInvencible;

    // Inicializa y arranca una nueva partida
    public void iniciar() {

        // Solicita el nombre del jugador mediante una ventana emergente
        String nombre = JOptionPane.showInputDialog(null, "Ingrese el nombre del jugador");

        if (nombre == null || nombre.trim().isEmpty()) {
            nombre = "Jugador";
        }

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
        sonidoChoque = ControladorSonido.cargarSonido("/Multimedia/ChoqueVaca.wav");
        sonidoSalto = ControladorSonido.cargarSonido("/Multimedia/salto.wav");
        sonidoGamerOver = ControladorSonido.cargarSonido("/Multimedia/sonidoGamerOver (1).wav");
        sonidoMusicafondo = ControladorSonido.cargarSonido("/Multimedia/MusicaFondo.wav");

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
        timerJuego = new Timer(10, e -> {
            actualizar();
            panel.repaint();
        });

        ventana.setVisible(true);
        timerTiempo.start();
        timerJuego.start();
    }

    // Actualiza la posición de todos los elementos del juego
    private void actualizar() {
        moverObstaculo();
        auto.mover(panel.getWidth());
        fondo.mover();
    }

    // Movimiento del obstáculo y reglas de puntaje, nivel y colisión
    private void moverObstaculo() {

        // Si sale de pantalla
        if (obstaculo.salioDePantalla()) {
            juego.sumarPunto();
            obstaculo.reaparecer();

            // Subir nivel
            int puntos = juego.getPuntos();
            if (puntos == 10 || puntos == 20 || puntos == 30 || puntos == 40) {
                obstaculo.aumentarVelocidad();
                juego.subirNivel();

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
        juego.setContadorInvencible(5);

        timerInvencible = new Timer(1000, e -> {

            juego.restarContadorInvencible();

            if (juego.getContadorInvencible() <= 0) {
                juego.setInvencible(false);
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
        timerJuego.stop();
        timerTiempo.stop();
        if (timerInvencible != null) {
            timerInvencible.stop();
        }

        ControladorSonido.detener(sonidoMusicafondo);
        ControladorSonido.reproducir(sonidoGamerOver);

        // Cierra la partida fuera del ciclo de actualización
        SwingUtilities.invokeLater(this::terminarPartida);
    }

    // Guarda el ranking y pregunta si el jugador quiere volver a jugar
    private void terminarPartida() {

        // Cierra y libera los recursos de la ventana del juego
        ventana.dispose();

        // Guardar el ranking (con el tiempo real del jugador)
        if (juego.getNombreJugador() != null && !juego.getNombreJugador().isEmpty()) {
            Juego.registrarJugador(juego.getNombreJugador(), juego.getPuntos(), juego.getTiempo());
        }

        // Reinicia la partida si el jugador desea volver a jugar
        int reiniciarJuego = JOptionPane.showConfirmDialog(null, "¿Quieres volver a jugar?");

        if (reiniciarJuego == JOptionPane.YES_OPTION) {
            new ControladorJuego().iniciar();

            // Ordena y muestra el top de mejores jugadores
        } else {
            mostrarRanking();
        }
    }

    // Ordena y muestra el top de mejores jugadores
    private void mostrarRanking() {

        Juego.ordenarRanking();
        String ranking = "TOP JUGADORES\n\n";

        if (Juego.totalJugadores == 0) {
            ranking += "No hay jugadores registrados aún";
        } else {
            ranking += Juego.mostrarRankingRecursivo(0, "");
        }
        JOptionPane.showMessageDialog(null, ranking);
    }
}
