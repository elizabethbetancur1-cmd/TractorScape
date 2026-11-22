package Modelo;

public class Auto {

package Modelo;

import java.awt.*;
import java.awt.geom.Area;
import java.awt.geom.Ellipse2D;

    // MODELO: representa el tractor del jugador (posición, salto y áreas de colisión)
    public class Auto {

        // Variables utilizadas para controlar el salto
        private boolean saltando = false;
        private boolean sube = false;
        private boolean baja = false;

        // Áreas utilizadas para detectar colisiones
        private Area llantaDelantera, llantaTrasera, carroceria, tractor;

        // Tamaño del personaje
        private int anchoPersonaje = 112;
        private int altoPersonaje = 78;

        // Posición inicial del tractor
        private int x_inicial = 50;
        private int y_inicial = 270;

        // Variables auxiliares utilizadas para controlar el movimiento del tractor

        // Controla el movimiento horizontal del tractor
        private int x_auxiliar = 0;

        // Controla el movimiento vertical y el salto del tractor
        private int y_auxiliar = 0;

        // Método encargado de mover el tractor y controlar el salto
        // anchoPanel: ancho de la zona de juego (lo informa el controlador)
        public void mover(int anchoPanel) {

            // Limita el movimiento dentro de la ventana
            if (x_inicial + x_auxiliar > 0 && x_inicial + x_auxiliar < anchoPanel - anchoPersonaje) {
                x_inicial += x_auxiliar;
            }
            // Verifica si el jugador está saltando
            if (saltando) {

                // INICIO DEL SALTO
                if (y_inicial == 270) {
                    sube = true;
                    y_auxiliar = -3;
                    baja = false;
                }

                // Punto más alto del salto
                if (y_inicial == 150) {
                    baja = true;
                    y_auxiliar = 3;
                    sube = false;
                }
                // Movimiento hacia arriba
                if (sube) {
                    y_inicial += y_auxiliar;
                }
                // Movimiento hacia abajo
                if (baja) {
                    y_inicial += y_auxiliar;

                    // REGRESO AL SUELO
                    if (y_inicial >= 270) {
                        y_inicial = 270;
                        saltando = false;
                        sube = false;
                        baja = false;
                        y_auxiliar = 0;
                    }
                }
            }
        }

        // Método que crea las áreas de colisión del tractor
        public Area getBounds() {

            Rectangle forma1 = new Rectangle(x_inicial, y_inicial, 95, 62);
            carroceria = new Area(forma1);

            Ellipse2D forma2 = new Ellipse2D.Double(x_inicial, y_inicial + 28, 48, 48);
            llantaTrasera = new Area(forma2);

            Ellipse2D forma3 = new Ellipse2D.Double(x_inicial + 73, y_inicial + 39, 38, 38);
            llantaDelantera = new Area(forma3);

            // Une todas las partes del tractor
            tractor = carroceria;
            tractor.add(llantaTrasera);
            tractor.add(llantaDelantera);
            return tractor;
        }

        // Reinicia la posición del jugador al comenzar otra partida
        public void reset() {

            x_inicial = 50;
            y_inicial = 270;

            x_auxiliar = 0;
            y_auxiliar = 0;

            saltando = false;
            sube = false;
            baja = false;
        }

        // Activa el salto del tractor
        public void saltar() {

            saltando = true;
        }

        public boolean isSaltando() {

            return saltando;
        }

        public int getX() {


            return x_inicial;
        }

        public int getY() {


            return y_inicial;
        }

        public int getAncho() {

            return anchoPersonaje;
        }

        public int getAlto() {

            return altoPersonaje;
        }
    }



}
