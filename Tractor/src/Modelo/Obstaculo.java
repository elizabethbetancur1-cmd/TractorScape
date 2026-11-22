package Modelo;

public class Obstaculo {

    package Modelo;

import java.awt.*;
import java.awt.geom.Area; //une todas las figuras para formar un solo objeto completo.
import java.awt.geom.Ellipse2D;//Para crear figuras circulares


    // MODELO: obstáculo (vaca) con su posición, velocidad y área de colisión
    public class Obstaculo {

        // Variables que delimitan el área
        private Area cabeza, cuerpo, vaca;

        // Tamaño obstáculo
        private int anchoObstaculo = 90;
        private int altoObstaculo = 90;

        // Coordenadas iniciales
        private int x_inicial = 1300;
        private int y_inicial = 270;

        // Velocidad
        private int x_auxiliar = -5;


        // Movimiento normal del obstáculo hacia la izquierda
        public void mover() {
            x_inicial += x_auxiliar;
        }

        // Indica si el obstáculo ya salió completamente de la pantalla
        public boolean salioDePantalla() {
            return x_inicial <= -100;
        }

        // Reinicia posición de la vaca (vuelve a aparecer por la derecha)
        public void reaparecer() {
            x_inicial = 1300;
        }

        // Aumenta la velocidad al subir de nivel
        public void aumentarVelocidad() {
            x_auxiliar += -2;
        }

        // Área colisión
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
        public boolean colision(Auto auto) {

            Area areaA = new Area(auto.getBounds());
            areaA.intersect(getBounds());
            return !areaA.isEmpty();
            // Verifica si las áreas del tractor y el obstáculo colisionaron (IsEmpty)
        }

        public int getX() {
            return x_inicial;
        }

        public int getY() {
            return y_inicial;
        }

        public int getAncho() {
            return anchoObstaculo;
        }

        public int getAlto() {
            return altoObstaculo;
        }
    }

}
