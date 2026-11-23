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
        private int posicionX = 50;
        private int posicionY = 270;

        // Variables auxiliares utilizadas para controlar el movimiento del tractor

        // Controla el movimiento horizontal del tractor
        private int velocidadX = 0;

        // Controla el movimiento vertical y el salto del tractor
        private int velocidadY = 0;

        // Método encargado de mover el tractor y controlar el salto
        // anchoPanel: ancho de la zona de juego (lo informa el controlador)
        public void mover(int anchoPanel) {

            // Limita el movimiento dentro de la ventana
            if (posicionX + velocidadX > 0 && posicionX + velocidadX < anchoPanel - anchoPersonaje) {
                posicionX += velocidadX;
            }
            // Verifica si el jugador está saltando
            if (saltando) {

                // INICIO DEL SALTO
                if (posicionY == 270) {
                    sube = true;
                    velocidadY = -3;
                    baja = false;
                }

                // Punto más alto del salto
                if (posicionY == 150) {
                    baja = true;
                    velocidadY = 3;
                    sube = false;
                }
                // Movimiento hacia arriba
                if (sube) {
                    posicionY += velocidadY;
                }
                // Movimiento hacia abajo
                if (baja) {
                    posicionY += velocidadY;

                    // REGRESO AL SUELO
                    if (posicionY >= 270) {
                        posicionY = 270;
                        saltando = false;
                        sube = false;
                        baja = false;
                        velocidadY = 0;
                    }
                }
            }
        }

        // Método que crea las áreas de colisión del tractor
        public Area getBounds() {

            Rectangle formaCarroceria = new Rectangle(posicionX, posicionY, 95, 62);
            carroceria = new Area(formaCarroceria);

            Ellipse2D formaLlantaTrasera = new Ellipse2D.Double(posicionX, posicionY + 28, 48, 48);
            llantaTrasera = new Area(formaLlantaTrasera);

            Ellipse2D formaLlantaDelantera = new Ellipse2D.Double(posicionX + 73, posicionY + 39, 38, 38);
            llantaDelantera = new Area(formaLlantaDelantera);

            // Une todas las partes del tractor
            tractor = carroceria;
            tractor.add(llantaTrasera);
            tractor.add(llantaDelantera);
            return tractor;
        }

        // Reinicia la posición del jugador al comenzar otra partida
        public void reset() {

            posicionX = 50;
            posicionY = 270;

            velocidadX = 0;
            velocidadY = 0;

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


            return posicionX;
        }

        public int getY() {


            return posicionY;
        }

        public int getAncho() {

            return anchoPersonaje;
        }

        public int getAlto() {

            return altoPersonaje;
        }
    }



}