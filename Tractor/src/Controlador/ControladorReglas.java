package Controlador;

import Vista.VentanaReglas;

// CONTROLADOR: maneja los eventos de la ventana de reglas
public class ControladorReglas {

    private final VentanaReglas vista;

    public ControladorReglas() {
        this.vista = new VentanaReglas();
    }

    // Conecta los botones y muestra la ventana
    public void iniciar() {

        vista.getBotonVolver().addActionListener(e -> {
            vista.dispose();
            new ControladorBienvenida().iniciar();
        });

        vista.getBotonJugar().addActionListener(e -> {
            vista.dispose();
            new ControladorJuego().iniciar();
        });

        vista.setVisible(true);
    }
}