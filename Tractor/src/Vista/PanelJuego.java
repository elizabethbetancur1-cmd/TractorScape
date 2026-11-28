package Vista;

import Modelo.Auto;
import Modelo.Fondo;
import Modelo.Juego;
import Modelo.Obstaculo;

import javax.swing.*;
import java.awt.*;

// VISTA: panel que dibuja el juego (fondo, tractor, vaca y marcadores)
// Solo lee los datos del modelo; no modifica nada.
/**
 * Dibuja el escenario, el tractor, los obstáculos y los indicadores de la partida.
 */

public class PanelJuego extends JPanel {

    private final Juego juego;
    private final Auto auto;
    private final Obstaculo obstaculo;
    private final Fondo fondo;

    // Imágenes del juego (se cargan una sola vez)
    private final Image imagenFondo;
    private final Image imagenTractor;
    private final Image imagenVaca;
    private final Image imagenCorazon;

    /**
     * Crea una instancia de PanelJuego.
     * @param juego dato recibido por este método
     * @param auto dato recibido por este método
     * @param obstaculo dato recibido por este método
     * @param fondo dato recibido por este método
     */

    public PanelJuego(Juego juego, Auto auto, Obstaculo obstaculo, Fondo fondo) {
        this.juego = juego;
        this.auto = auto;
        this.obstaculo = obstaculo;
        this.fondo = fondo;

        imagenFondo = new ImageIcon(getClass().getResource("/Multimedia/fondo.jpg")).getImage();
        imagenTractor = new ImageIcon(getClass().getResource("/Multimedia/tractor.png")).getImage();
        imagenVaca = new ImageIcon(getClass().getResource("/Multimedia/vaquita.png")).getImage();
        imagenCorazon = new ImageIcon(getClass().getResource("/Multimedia/corazon.png")).getImage();

        setFocusable(true);
    }

    // Método encargado de dibujar todos los elementos del juego
    /**
     * Dibuja todos los elementos visibles de la partida.
     * @param g dato recibido por este método
     */

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g;
        dibujarFondo(g2);
        dibujarAuto(g2);
        dibujarObstaculo(g2);
        dibujarPuntaje(g2);
    }

    // Dibuja el fondo en pantalla
    private void dibujarFondo(Graphics2D g) {
        g.drawImage(imagenFondo, fondo.getX1(), fondo.getY1(), fondo.getAnchFondo(), fondo.getAltoFondo(), null);
        g.drawImage(imagenFondo, fondo.getX2(), fondo.getY2(), fondo.getAnchFondo(), fondo.getAltoFondo(), null);
    }

    // Dibuja el tractor en pantalla
    private void dibujarAuto(Graphics2D g) {
        g.drawImage(imagenTractor, auto.getX(), auto.getY(), auto.getAncho(), auto.getAlto(), null);
    }

    // Dibujar obstáculo (cambia de imagen si el jugador es invencible)
    private void dibujarObstaculo(Graphics2D g) {
        if (juego.isVacaVisible()) {
            Image animal = juego.isInvencible() ? imagenCorazon : imagenVaca;
            g.drawImage(animal, obstaculo.getX(), obstaculo.getY(), obstaculo.getAlto(), obstaculo.getAncho(), null);
        }
    }

    /**
     * Dibuja el nombre, puntaje, vidas, nivel, tiempo e invencibilidad.
     * @param g dato recibido por este método
     */

    public void dibujarPuntaje(Graphics2D g) {

        g.setFont(new Font("Arial", Font.BOLD, 30));
        g.setColor(Color.BLACK);

        g.drawString("Jugador: " + juego.getNombreJugador(), 20, 70);
        g.drawString("Puntos: " + juego.getPuntos(), 950, 30);
        g.drawString("Vidas: " + juego.getVidas(), 20, 30);
        g.drawString("Nivel: " + juego.getNivel(), 500, 30);
        g.drawString("Tiempo: " + juego.getTiempo(), 700, 30);

        if (juego.isInvencible()) {
            g.drawString("INVENCIBLE: " + juego.getContadorInvencible() + "s", 430, 70);
        }
    }
}
