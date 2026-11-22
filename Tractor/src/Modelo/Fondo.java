package Modelo;

public class Fondo{
package Modelo;

    // MODELO: posición y movimiento del fondo del juego
    public class Fondo {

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
        public void mover() {
            x1 -= 2;
            x2 -= 2;

            // Reinicia posiciones para crear animación continua
            if (x1 == 0 && x2 == -1300) {
                x1 = 1300;
                x2 = 0;
            }
        }

        public int getAnchFondo() {

            return anchFondo;
        }

        public int getAltoFondo() {
            return alto_Fondo;
        }

        public int getX1() {
            return x1;
        }

        public int getY1() {
            return y1;
        }

        public int getX2() {
            return x2;
        }

        public int getY2() {
            return y2;
        }
    }


}