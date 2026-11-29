package Controlador;

import Vista.VentanaReglas;

// CONTROLADOR: maneja los eventos de la ventana de reglas
/**
 * Conecta las acciones de la ventana de reglas con la portada y la partida.
 */

public class ControladorReglas {

    private final VentanaReglas vista;

    /**
     * Crea una instancia de ControladorReglas.
     */

    public ControladorReglas() {
        this.vista = new VentanaReglas();
    }

    // Conecta los botones y muestra la ventana
    /**
     * Conecta los botones de reglas y muestra la ventana.
     */

    public void iniciar() {

        vista.getBtnVolver().addActionListener(e -> {
            vista.dispose();
            new ControladorBienvenida().iniciar();
        });

        vista.getBtnJugar().addActionListener(e -> {
            vista.dispose();
            new ControladorJuego().iniciar();
        });

        vista.setVisible(true);
    }
}
