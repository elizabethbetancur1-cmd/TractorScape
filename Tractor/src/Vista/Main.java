package Vista;

import Controlador.*;
import javax.swing.SwingUtilities;

// Clase encargada de iniciar la ejecución del videojuego
public class Main extends javax.swing.JFrame {

    public static void main(String[] args) {

        // Ejecuta la interfaz gráfica en el hilo de eventos de Swing
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new ControladorBienvenida().iniciar();
            }
        });
    }
}
