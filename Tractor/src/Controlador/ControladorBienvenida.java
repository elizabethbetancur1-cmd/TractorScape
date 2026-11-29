package Controlador;

import Vista.VentanaBienvenida;

import javax.sound.sampled.Clip;

// CONTROLADOR: maneja los eventos de la ventana de bienvenida
/**
 * Conecta los botones de la portada con el inicio, las instrucciones y el ranking.
 */

public class ControladorBienvenida {

    private final VentanaBienvenida vista;
    private static Clip sonidoInicio;

    /**
     * Crea una instancia de ControladorBienvenida.
     */

    public ControladorBienvenida() {

        this.vista = new VentanaBienvenida();
    }

    // Reproduce la música, conecta los botones y muestra la ventana
    /**
     * Inicia la música de portada, conecta sus botones y muestra la ventana.
     */

    public void iniciar() {

        reproducirMusicaInicio();

        vista.getBtnIniciar().addActionListener(e -> {
            vista.dispose();
            new ControladorJuego().iniciar();
        });

        vista.getBtnInstrucciones().addActionListener(e -> {
            vista.dispose();
            new ControladorReglas().iniciar();
        });

        vista.getBtnTopJugadores().addActionListener(e -> mostrarRanking());

        vista.setVisible(true);
    }

    /**
     * Inicia en bucle la música de portada si todavía no está reproduciéndose.
     */

    public static void reproducirMusicaInicio() {
        if (sonidoInicio == null || !sonidoInicio.isOpen()) {
            sonidoInicio = ControladorSonido.cargarSonido("/Resource/AudioInicio.wav");
        }
        if (sonidoInicio != null && !sonidoInicio.isRunning()) {
            sonidoInicio.setFramePosition(0);
            sonidoInicio.loop(Clip.LOOP_CONTINUOUSLY);
            sonidoInicio.start();
        }
    }

    /**
     * Detiene y libera la música de portada.
     */

    public void detenerMusica() {
        ControladorSonido.detener(sonidoInicio);
        sonidoInicio = null;
    }

    /**
     * Detiene la música de portada desde cualquier controlador.
     */

    public static void detenerMusicaInicio() {
        ControladorSonido.detener(sonidoInicio);
        sonidoInicio = null;
    }

    private void mostrarRanking() {
        Modelo.Juego.ordenarRanking();
        String ranking = "TOP JUGADORES\n\n";
        if (Modelo.Juego.totalJugadores == 0) {
            ranking += "No hay jugadores registrados aún";
        } else {
            ranking += Modelo.Juego.mostrarRankingRecursivo(0, "");
        }
        javax.swing.JOptionPane.showMessageDialog(vista, ranking);
    }
}
