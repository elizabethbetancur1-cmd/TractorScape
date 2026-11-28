package Modelo;

import java.awt.*;
import java.awt.geom.Area; //une todas las figuras para formar un solo objeto completo.
import java.awt.geom.Ellipse2D;//Para crear figuras circulares


// MODELO: obstáculo (vaca) con su posición, velocidad y área de colisión
/**
 * Representa la vaca o el objeto de recompensa que cruza el escenario.
 */
public class Obstaculo {

    /**
     * Crea un obstáculo en su posición inicial, fuera del borde derecho.
     */
    public Obstaculo() {
    }

    // Variables que delimitan el área
    private Area cabeza, cuerpo, vaca;

    // Tamaño obstáculo
    private int anchoObstaculo = 90;
    private int altoObstaculo = 90;

    // Coordenadas iniciales
    private int x_inicial = 1300;
    private int y_inicial = 270;

    // Velocidad
    private int x_auxiliar = -7;

    // Movimiento normal del obstáculo hacia la izquierda
    /** Desplaza el obstáculo hacia la izquierda según su velocidad actual. */
    public void mover() {
        x_inicial += x_auxiliar;
    }

    // Indica si el obstáculo ya salió completamente de la pantalla
    /**
     * Comprueba si el obstáculo ya salió por el lado izquierdo.
     * @return {@code true} si dejó el área visible
     */
    public boolean salioDePantalla() {
        return x_inicial <= -100;
    }

    // Reinicia posición de la vaca (vuelve a aparecer por la derecha)
    /** Devuelve el obstáculo al punto de aparición del lado derecho. */
    public void reaparecer() {
        x_inicial = 1300;
    }

    // Muestra la vaca verde dentro de la zona visible como aviso del bono
    /** Coloca el objeto de recompensa en la zona visible del escenario. */
    public void aparecerVacaVerde() {
        x_inicial = 1180;
    }

    // Aumenta la velocidad al subir de nivel
    /** Aumenta la velocidad horizontal para el siguiente nivel. */
    public void aumentarVelocidad() {
        x_auxiliar += -2;
    }

    // Área colisión
    /**
     * Construye el área geométrica del obstáculo para detectar colisiones.
     * @return área que representa la cabeza y el cuerpo
     */
    public Area getBounds() {

        //Ellipse crea figuras circulares (Llantas)
        Ellipse2D forma1 = new Ellipse2D.Double(x_inicial, y_inicial, 40, 40);

        //Figuras rectangulares mediante coordenadas, ancho y alto(Tractor)
        Rectangle forma2 = new Rectangle(x_inicial + 12, y_inicial + 16, 50, 53);

        //Area completa de la vaca
        cabeza = new Area(forma1);
        cuerpo = new Area(forma2);
        vaca = cabeza;
        vaca.add(cuerpo);
        return vaca;
    }

    // Detecta si el tractor choca con la vaca
    /**
     * Comprueba si el obstáculo se intersecta con el tractor.
     * @param auto tractor cuyo límite se compara con el del obstáculo
     * @return {@code true} si las áreas se intersectan
     */
    public boolean colision(Auto auto) {

        Area areaA = new Area(auto.getBounds());
        areaA.intersect(getBounds());
        return !areaA.isEmpty();
        // Verifica si las áreas del tractor y el obstáculo colisionaron (IsEmpty)
    }

    /**
     * Obtiene la coordenada horizontal del obstáculo.
     * @return coordenada x en píxeles
     */
    public int getX() {
        return x_inicial;
    }

    /**
     * Obtiene la coordenada vertical del obstáculo.
     * @return coordenada y en píxeles
     */
    public int getY() {
        return y_inicial;
    }

    /**
     * Obtiene el ancho del obstáculo.
     * @return ancho en píxeles
     */
    public int getAncho() {
        return anchoObstaculo;
    }

    /**
     * Obtiene el alto del obstáculo.
     * @return alto en píxeles
     */
    public int getAlto() {
        return altoObstaculo;
    }
}
