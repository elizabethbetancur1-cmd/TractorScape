package Vista;

import javax.swing.*;

// VISTA: ventana principal donde se juega ("Tractor Escape")
public class VentanaJuego extends JFrame {

    private final PanelJuego panel;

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

    public PanelJuego getPanel() {
        return panel;
    }
}
