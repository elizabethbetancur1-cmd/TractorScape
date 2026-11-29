package Modelo;

// MODELO: posición y movimiento del fondo del juego
/**
 * Mantiene las coordenadas y el movimiento continuo del fondo del juego.
 */
public class Fondo {

    /**
     * Crea el fondo con sus posiciones iniciales.
     */
    public Fondo() {
    }

    // Tamaño del fondo
    private int anchFondo = 1300;
    private int alto_Fondo = 400;

    // Coordenadas del segundo fondo
    private int x1 = 1300;
    private int y1 = 0;

    //coordenas axuliaries que mueven otro fondo
    private int x2 = 0;
    private int y2 = 0;

    // Genera el efecto de movimiento infinito del escenario
    /**
     * Desplaza las dos copias del fondo para crear un escenario continuo.
     */
    public void mover() {
        x1 -= 2;
        x2 -= 2;

        // Reinicia posiciones para crear animación continua
        if (x1 == 0 && x2 == -1300) {
            x1 = 1300;
            x2 = 0;
        }
    }

    /**
     * Obtiene el ancho de cada copia del fondo.
     *
     * @return ancho en píxeles
     */
    public int getAnchFondo() {
        return anchFondo;
    }

    /**
     * Obtiene el alto del fondo.
     *
     * @return alto en píxeles
     */
    public int getAltoFondo() {
        return alto_Fondo;
    }

    /**
     * Obtiene la coordenada horizontal de la primera copia del fondo.
     *
     * @return coordenada x en píxeles
     */
    public int getX1() {
        return x1;
    }

    /**
     * Obtiene la coordenada vertical de la primera copia del fondo.
     *
     * @return coordenada y en píxeles
     */
    public int getY1() {
        return y1;
    }

    /**
     * Obtiene la coordenada horizontal de la segunda copia del fondo.
     *
     * @return coordenada x en píxeles
     */
    public int getX2() {
        return x2;
    }

    /**
     * Obtiene la coordenada vertical de la segunda copia del fondo.
     *
     * @return coordenada y en píxeles
     */
    public int getY2() {

        return y2;
    }
}
