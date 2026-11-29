package Controlador;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

// CONTROLADOR: clase encargada de detectar las teclas presionadas por el jugador
/**
 * Interpreta las teclas del jugador y comunica las acciones al controlador de la partida.
 */

public class Teclado implements KeyListener {

    // Referencia al controlador del juego
    private final ControladorJuego controlador;

    //Constrcutor
    /**
     * Crea una instancia de Teclado.
     * @param controlador dato recibido por este método
     */

    public Teclado(ControladorJuego controlador) {
        this.controlador = controlador;
    }

    /**
     * No procesa caracteres escritos; el juego responde a teclas físicas.
     * @param e dato recibido por este método
     */

    @Override
    public void keyTyped(KeyEvent e) {
    }

    /**
     * Envía la acción de salto cuando se presiona la barra espaciadora.
     * @param e dato recibido por este método
     */

    @Override
    public void keyPressed(KeyEvent e) {

        // Detecta la tecla espacio para realizar el salto
        if (e.getKeyCode() == KeyEvent.VK_SPACE) {
            controlador.saltar();
        }
    }

    /**
     * No requiere acciones al soltar una tecla.
     * @param e dato recibido por este método
     */

    @Override
    public void keyReleased(KeyEvent e) {

    }
}
