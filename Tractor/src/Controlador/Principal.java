package Controlador;

import javax.swing.SwingUtilities;

// Clase encargada de iniciar la ejecución del videojuego
/**
 * Punto de entrada de la aplicación; inicia la interfaz en el hilo de eventos de Swing.
 */

public class Principal {

    /** Crea el punto de entrada de la aplicación. */
    public Principal() {
    }

    /**
     * Inicia la aplicación en el hilo de eventos de Swing.
     * @param args dato recibido por este método
     */

    public static void main(String[] args) {

        // Ejecuta la interfaz gráfica en el hilo de eventos de Swing
        SwingUtilities.invokeLater(new Runnable() {
            /**
             * Ejecuta la operación run de la clase Principal.
             */

            @Override
            public void run()   {
                new ControladorBienvenida().iniciar();
            }
        });
    }
}
