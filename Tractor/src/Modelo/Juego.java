package Modelo;

public class Juego {

    package Modelo;

    // MODELO: estado del juego (vidas, puntos, nivel, tiempo, invencibilidad) y ranking de jugadores
    public class Juego {

        // Variables generales del juego
        private boolean juegoFinalizado = false;

        //Sistemas de vida y puntajes
        private int vidas = 3;
        private int puntos = 0;
        private int nivel = 1;

        // Nombre del jugador
        private String nombreJugador = "";

        //Tiempo transcurrido
        private int tiempo = 0;

        // Variables para el poder de invencibilidad
        private boolean invencible = false;
        private int contadorInvencible = 0;

        // PROTECCIÓN (CLAVE PARA EVITAR DOBLE DAÑO)
        private boolean protegido = false;

        // Arreglos utilizados para almacenar la información del ranking de jugadores
        // (son estáticos para conservar el ranking entre una partida y otra)
        public static String[] nombres = new String[100];
        public static int[] puntajes = new int[100];
        public static int[] tiempos = new int[100];
        public static int totalJugadores = 0;

        // ---------- Reglas del estado de la partida ----------

        public void sumarPunto() {
            puntos++;
        }

        public void subirNivel() {
            nivel++;
        }

        public void perderVida() {
            vidas--;
        }

        public void aumentarTiempo() {
            tiempo++;
        }

        public void restarContadorInvencible() {
            contadorInvencible--;
        }

        // ---------- Getters y setters ----------

        public boolean isJuegoFinalizado() {
            return juegoFinalizado;
        }

        public void setJuegoFinalizado(boolean juegoFinalizado) {
            this.juegoFinalizado = juegoFinalizado;
        }

        public int getVidas() {
            return vidas;
        }

        public int getPuntos() {
            return puntos;
        }

        public int getNivel() {
            return nivel;
        }

        public int getTiempo() {
            return tiempo;
        }

        public String getNombreJugador() {
            return nombreJugador;
        }

        public void setNombreJugador(String nombreJugador) {
            this.nombreJugador = nombreJugador;
        }

        public boolean isInvencible() {

            return invencible;
        }

        public void setInvencible(boolean invencible) {

            this.invencible = invencible;
        }

        public int getContadorInvencible() {

            return contadorInvencible;
        }

        public void setContadorInvencible(int contadorInvencible) {

            this.contadorInvencible = contadorInvencible;
        }

        public boolean isProtegido() {

            return protegido;
        }

        public void setProtegido(boolean protegido) {
            this.protegido = protegido;
        }

        // ---------- Ranking ----------

        // Guarda los datos de una partida terminada en el ranking
        public static void registrarJugador(String nombre, int puntos, int tiempo) {
            if (totalJugadores < nombres.length) {
                nombres[totalJugadores] = nombre;
                puntajes[totalJugadores] = puntos;
                tiempos[totalJugadores] = tiempo;
                totalJugadores++;
            }
        }

        //METODO BUBBLE SORT
        //ordena a los jugadores de mayor a menor segun el puntaje obtenido
        public static void ordenarRanking() {


            for (int i = 0; i < totalJugadores - 1; i++) {
                for (int j = 0; j < totalJugadores - i - 1; j++) {

                    if (puntajes[j] < puntajes[j + 1]) {

                        int tempP = puntajes[j];
                        puntajes[j] = puntajes[j + 1];
                        puntajes[j + 1] = tempP;

                        String tempN = nombres[j];
                        nombres[j] = nombres[j + 1];
                        nombres[j + 1] = tempN;

                        int tempT = tiempos[j];
                        tiempos[j] = tiempos[j + 1];
                        tiempos[j + 1] = tempT;
                    }
                }
            }
        }

        //metodo recursivo muestra el top 3 de los jugadores
        public static String mostrarRankingRecursivo(int i, String texto) {

            // Caso base
            if (i >= totalJugadores || i >= 3) {
                return texto;
            }

            // AGREGAR JUGADOR ACTUAL
            texto += (i + 1) + ". "
                    + nombres[i]
                    + " - "
                    + puntajes[i]
                    + " puntos - "
                    + tiempos[i]
                    + " segundos\n";

            // Llamada recursiva
            return mostrarRankingRecursivo(i + 1, texto);
        }
    }

}
