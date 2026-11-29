package Vista;

import javax.swing.*;

// VISTA: ventana principal donde se juega ("Tractor Escape")
/**
 * Contiene el panel donde se representa la partida.
 */

public class VentanaJuego extends JFrame {

    /** Panel que dibuja los elementos de la partida. */
    private final PanelJuego panel;

    /**
     * Crea una instancia de VentanaJuego.
     * @param panel dato recibido por este método
     */

    public VentanaJuego(PanelJuego panel) {
        super("Tractor Escape");
        this.panel = panel;

        // Agrega el panel del juego a la ventana principal
        add(panel);
        setSize(1300, 400);
        setLocationRelativeTo(null);
        setResizable(false);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    /**
     * Devuelve el panel de juego que contiene esta ventana.
     * @return resultado de la operación
     */

    public PanelJuego getPanel() {
        return panel;
    }
}