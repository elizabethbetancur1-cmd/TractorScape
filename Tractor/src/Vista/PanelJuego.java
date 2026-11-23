package Vista;

import Modelo.Auto;
import Modelo.Fondo;
import Modelo.Juego;
import Modelo.Obstaculo;

import javax.swing.*;
import java.awt.*;

// VISTA: panel que dibuja el juego (fondo, tractor, vaca y marcadores)
// Solo lee los datos del modelo; no modifica nada.
public class PanelJuego extends JPanel {

    private final Juego juego;
    private final Auto auto;
    private final Obstaculo obstaculo;
    private final Fondo fondo;

    // Imágenes del juego (se cargan una sola vez)
    private final Image imagenFondo;
    private final Image imagenTractor;
    private final Image imagenVaca;
    private final Image imagenVacaVerde;

    public PanelJuego(Juego juego, Auto auto, Obstaculo obstaculo, Fondo fondo) {
        this.juego = juego;
        this.auto = auto;
        this.obstaculo = obstaculo;
        this.fondo = fondo;

        imagenFondo = new ImageIcon(getClass().getResource("/Multimedia/fondo.jpg")).getImage();
        imagenTractor = new ImageIcon(getClass().getResource("/Multimedia/tractor.png")).getImage();
        imagenVaca = new ImageIcon(getClass().getResource("/Multimedia/vaquita.png")).getImage();
        imagenVacaVerde = new ImageIcon(getClass().getResource("/Multimedia/VacaVerde2.png")).getImage();

        setFocusable(true);
    }

    // Método encargado de dibujar todos los elementos del juego
    @Override
    public void paintComponent(Graphics graficos) {
        super.paintComponent(graficos);

        Graphics2D graficos2D = (Graphics2D) graficos;
        dibujarFondo(graficos2D);
        dibujarAuto(graficos2D);
        dibujarObstaculo(graficos2D);
        dibujarPuntaje(graficos2D);
    }

    // Dibuja el fondo en pantalla
    private void dibujarFondo(Graphics2D graficos2D) {
        graficos2D.drawImage(imagenFondo, fondo.getX1(), fondo.getY1(), fondo.getAnchFondo(), fondo.getAltoFondo(), null);
        graficos2D.drawImage(imagenFondo, fondo.getX2(), fondo.getY2(), fondo.getAnchFondo(), fondo.getAltoFondo(), null);
    }

    // Dibuja el tractor en pantalla
    private void dibujarAuto(Graphics2D graficos2D) {
        graficos2D.drawImage(imagenTractor, auto.getX(), auto.getY(), auto.getAncho(), auto.getAlto(), null);
    }

    // Dibujar obstáculo (cambia de imagen si el jugador es invencible)
    private void dibujarObstaculo(Graphics2D graficos2D) {
        Image imagenAnimal = juego.isInvencible() ? imagenVacaVerde : imagenVaca;
        graficos2D.drawImage(imagenAnimal, obstaculo.getX(), obstaculo.getY(), obstaculo.getAncho(), obstaculo.getAlto(), null);
    }

    private void dibujarPuntaje(Graphics2D graficos2D) {

        graficos2D.setFont(new Font("Arial", Font.BOLD, 30));
        graficos2D.setColor(Color.BLACK);

        graficos2D.drawString("Jugador: " + juego.getNombreJugador(), 20, 70);
        graficos2D.drawString("Puntos: " + juego.getPuntos(), 950, 30);
        graficos2D.drawString("Vidas: " + juego.getVidas(), 20, 30);
        graficos2D.drawString("Nivel: " + juego.getNivel(), 500, 30);
        graficos2D.drawString("Tiempo: " + juego.getTiempo(), 700, 30);

        if (juego.isInvencible()) {
            graficos2D.drawString("INVENCIBLE: " + juego.getContadorInvencible() + "s", 430, 70);
        }
    }
}