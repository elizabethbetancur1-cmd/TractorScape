package Vista;

import Modelo.Auto;
import Modelo.Fondo;
import Modelo.Juego;
import Modelo.Obstaculo;

import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;

// VISTA: panel que dibuja el juego (fondo, tractor, vaca y marcadores)
// Solo lee los datos del modelo; no modifica nada.
/**
 * Dibuja el escenario, el tractor, los obstáculos y los indicadores de la partida.
 */

public class
 PanelJuego extends JPanel {

    /** Modelo con el estado actual de la partida. */
    private final Juego juego;
    /** Tractor controlado por el jugador. */
    private final Auto auto;
    /** Vaca o corazón que aparece como obstáculo o recompensa. */
    private final Obstaculo obstaculo;
    /** Fondo desplazable del escenario. */
    private final Fondo fondo;

    // Imágenes del juego (se cargan una sola vez)
    /** Imagen de fondo del escenario. */
    private final Image imagenFondo;
    /** Imagen del tractor del jugador. */
    private final Image imagenTractor;
    /** Imagen azul del tractor durante la invencibilidad. */
    private final Image imagenTractorAzul;
    /** Imagen de la vaca normal. */
    private final Image imagenVaca;
    /** Imagen del corazón que otorga una vida al tocarlo. */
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

        imagenFondo = new ImageIcon(getClass().getResource("/Resource/fondo.jpg")).getImage();
        imagenTractor = new ImageIcon(getClass().getResource("/Resource/tractor.png")).getImage();
        imagenTractorAzul = crearTractorAzul(imagenTractor);
        imagenVaca = new ImageIcon(getClass().getResource("/Resource/vaquita.png")).getImage();
        imagenCorazon = new ImageIcon(getClass().getResource("/Resource/corazon.png")).getImage();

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
        Image tractorActual = juego.isInvencible() ? imagenTractorAzul : imagenTractor;
        g.drawImage(tractorActual, auto.getX(), auto.getY(), auto.getAncho(), auto.getAlto(), null);
    }

    /** Genera una copia azul del tractor conservando sus sombras y transparencias. */
    private Image crearTractorAzul(Image original) {
        int ancho = original.getWidth(null);
        int alto = original.getHeight(null);
        if (ancho <= 0 || alto <= 0) {
            return original;
        }

        BufferedImage azul = new BufferedImage(ancho, alto, BufferedImage.TYPE_INT_ARGB);
        Graphics2D graphics = azul.createGraphics();
        graphics.drawImage(original, 0, 0, null);
        graphics.dispose();

        for (int y = 0; y < alto; y++) {
            for (int x = 0; x < ancho; x++) {
                int argb = azul.getRGB(x, y);
                int alpha = (argb >>> 24) & 0xFF;
                int rojo = (argb >>> 16) & 0xFF;
                int verde = (argb >>> 8) & 0xFF;
                int azulOriginal = argb & 0xFF;

                if (alpha > 0 && rojo > verde * 1.2 && rojo > azulOriginal * 1.2) {
                    int rojoAzul = rojo / 4;
                    int verdeAzul = Math.min(255, verde / 2 + rojo / 10);
                    int componenteAzul = Math.min(255, Math.max(azulOriginal, rojo * 9 / 10));
                    azul.setRGB(x, y, (alpha << 24) | (rojoAzul << 16)
                            | (verdeAzul << 8) | componenteAzul);
                }
            }
        }
        return azul;
    }

    // El corazón pulsa cambiando ligeramente de tamaño mientras hay invencibilidad.
    private void dibujarObstaculo(Graphics2D g) {
        if (juego.isVacaVisible()) {
            if (juego.isInvencible() && juego.isCorazonVisible()) {
                int anchoOriginal = obstaculo.getAlto();
                int altoOriginal = obstaculo.getAncho();
                long periodoPulso = 900_000_000L;
                double fase = (System.nanoTime() % periodoPulso) / (double) periodoPulso * Math.PI * 2;
                double escala = 1.0 + 0.10 * Math.sin(fase);
                int ancho = (int) Math.round(anchoOriginal * escala);
                int alto = (int) Math.round(altoOriginal * escala);
                int x = obstaculo.getX() + (anchoOriginal - ancho) / 2;
                int y = obstaculo.getY() + (altoOriginal - alto) / 2;

                g.drawImage(imagenCorazon, x, y, ancho, alto, null);
            } else {
                g.drawImage(imagenVaca, obstaculo.getX(), obstaculo.getY(),
                        obstaculo.getAlto(), obstaculo.getAncho(), null);
            }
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
