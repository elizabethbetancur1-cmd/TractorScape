package Controlador;

import Vista.VentanaBienvenida;

import javax.sound.sampled.Clip;

// CONTROLADOR: maneja los eventos de la ventana de bienvenida
public class ControladorBienvenida {

    private final VentanaBienvenida vista;
    private static Clip sonidoInicio;

    public ControladorBienvenida() {
        this.vista = new VentanaBienvenida();
    }

    // Reproduce la música, conecta los botones y muestra la ventana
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

    public static void reproducirMusicaInicio() {
        if (sonidoInicio == null || !sonidoInicio.isOpen()) {
            sonidoInicio = ControladorSonido.cargarSonido("/Multimedia/AudioInicio.wav");
        }
        if (sonidoInicio != null && !sonidoInicio.isRunning()) {
            sonidoInicio.setFramePosition(0);
            sonidoInicio.loop(Clip.LOOP_CONTINUOUSLY);
            sonidoInicio.start();
        }
    }

    public void detenerMusica() {
        ControladorSonido.detener(sonidoInicio);
        sonidoInicio = null;
    }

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