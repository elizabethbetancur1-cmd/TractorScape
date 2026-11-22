package Controlador;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

// CONTROLADOR: clase encargada de detectar las teclas presionadas por el jugador
public class Teclado implements KeyListener {

    // Referencia al controlador del juego
    private final ControladorJuego controlador;

    //Constrcutor
    public Teclado(ControladorJuego controlador) {
        this.controlador = controlador;
    }

    @Override
    public void keyTyped(KeyEvent e) {
    }

    @Override
    public void keyPressed(KeyEvent e) {

        // Detecta la tecla espacio para realizar el salto
        if (e.getKeyCode() == KeyEvent.VK_SPACE) {
            controlador.saltar();
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {

    }
}