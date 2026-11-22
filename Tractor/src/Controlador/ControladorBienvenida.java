package Controlador;

import Vista.VentanaBienvenida;

import javax.sound.sampled.Clip;

// CONTROLADOR: maneja los eventos de la ventana de bienvenida
public class ControladorBienvenida {

    private final VentanaBienvenida vista;
    private Clip sonidoInicio;

    public ControladorBienvenida() {
        this.vista = new VentanaBienvenida();
    }

    // Reproduce la música, conecta los botones y muestra la ventana
    public void iniciar() {

        sonidoInicio = ControladorSonido.cargarSonido("/Multimedia/AudioInicio.wav");

        if (sonidoInicio != null) {
            sonidoInicio.start();
        }

        vista.getBtnIniciar().addActionListener(e -> {
            detenerMusica();
            vista.dispose();
            new ControladorJuego().iniciar();
        });

        vista.getBtnInstrucciones().addActionListener(e -> {
            detenerMusica();
            vista.dispose();
            new ControladorReglas().iniciar();
        });

        vista.setVisible(true);
    }

    public void detenerMusica() {

        ControladorSonido.detener(sonidoInicio);
    }
}