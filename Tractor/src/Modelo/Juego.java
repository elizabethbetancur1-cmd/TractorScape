package Modelo;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;

// MODELO: estado del juego (vidas, puntos, nivel, tiempo, invencibilidad) y ranking de jugadores
/**
 * Mantiene el estado de la partida y el ranking temporal de jugadores.
 */
public class Juego {

    /**
     * Crea una partida con los valores iniciales de vidas, puntos y nivel.
     */
    public Juego() {
    }

    // Variables generales del juego
    private boolean juegoFinalizado = false;

    //Sistemas de vida y puntajes
    private int vidas = 3;
    private static final int MAX_VIDAS = 5;
    private int puntos = 0;
    private int nivel = 1;

    // Nombre del jugador
    private String nombreJugador = "";

    //Tiempo transcurrido
    private int tiempo = 0;

    // Variables para el poder de invencibilidad
    private boolean invencible = false;
    private int contadorInvencible = 0;
    private boolean vacaVisible = true;
    private boolean corazonVisible = false;

    // PROTECCIÓN (CLAVE PARA EVITAR DOBLE DAÑO)
    private boolean protegido = false;

    // Arreglos utilizados para almacenar la información del ranking de jugadores
    // (son estáticos para conservar el ranking entre una partida y otra)
    /** Nombres de los jugadores registrados durante la ejecución. */
    public static String[] nombres = new String[100];

    /** Puntajes correspondientes a cada jugador registrado. */
    public static int[] puntajes = new int[100];

    /** Tiempos de partida, en segundos, de cada jugador registrado. */
    public static int[] tiempos = new int[100];

    /** Cantidad de jugadores guardados en los arreglos del ranking. */
    public static int totalJugadores = 0;

    /** Archivo local donde se conserva el historial entre ejecuciones del juego. */
    private static final File ARCHIVO_RANKING = new File(System.getProperty("user.dir"), "top jugadores.txt");

    static {
        cargarRanking();
    }


    /** Suma un punto al puntaje actual. */
    public void sumarPunto() {
        puntos++;
    }

    /** Aumenta en uno el nivel de la partida. */
    public void subirNivel() {
        nivel++;
    }

    /** Resta una vida al jugador. */
    public void perderVida() {
        vidas--;
    }

    // Recupera una vida sin superar el máximo permitido
    /** Añade una vida sin superar el máximo de cinco. */
    public void recuperarVida() {
        if (vidas < MAX_VIDAS) {
            vidas++;
        }
    }

    /** Incrementa en un segundo el tiempo de la partida. */
    public void aumentarTiempo() {
        tiempo++;
    }

    /** Reduce en un segundo el contador de invencibilidad. */
    public void restarContadorInvencible() {
        contadorInvencible--;
    }

    /**
     * Indica si la partida ya finalizó.
     * @return {@code true} si el juego terminó
     */
    public boolean isJuegoFinalizado() {
        return juegoFinalizado;
    }

    /**
     * Actualiza el estado de finalización de la partida.
     * @param juegoFinalizado nuevo estado de finalización
     */
    public void setJuegoFinalizado(boolean juegoFinalizado) {
        this.juegoFinalizado = juegoFinalizado;
    }

    /**
     * Obtiene la cantidad actual de vidas.
     * @return cantidad actual de vidas
     */
    public int getVidas() {
        return vidas;
    }

    /**
     * Obtiene el puntaje acumulado en la partida.
     * @return puntaje actual
     */
    public int getPuntos() {
        return puntos;
    }

    /**
     * Obtiene el nivel actual de la partida.
     * @return nivel actual
     */
    public int getNivel() {
        return nivel;
    }

    /**
     * Obtiene el tiempo transcurrido de la partida.
     * @return tiempo en segundos
     */
    public int getTiempo() {
        return tiempo;
    }

    /**
     * Obtiene el nombre del jugador.
     * @return nombre registrado para esta partida
     */
    public String getNombreJugador() {
        return nombreJugador;
    }

    /**
     * Define el nombre del jugador de esta partida.
     * @param nombreJugador nombre que se mostrará durante y al final del juego
     */
    public void setNombreJugador(String nombreJugador) {
        this.nombreJugador = nombreJugador;
    }

    /**
     * Indica si el poder de invencibilidad está activo.
     * @return {@code true} mientras esté activo el poder
     */
    public boolean isInvencible() {
        return invencible;
    }

    /**
     * Activa o desactiva la invencibilidad.
     * @param invencible {@code true} para activar el poder
     */
    public void setInvencible(boolean invencible) {
        this.invencible = invencible;
    }

    /**
     * Indica si el objeto actual debe mostrarse en pantalla.
     * @return {@code true} si el obstáculo o el corazón está visible
     */
    public boolean isVacaVisible() {
        return vacaVisible;
    }

    /**
     * Define si se debe dibujar el obstáculo actual.
     * @param vacaVisible {@code true} para mostrar el objeto
     */
    public void setVacaVisible(boolean vacaVisible) {
        this.vacaVisible = vacaVisible;
    }

    /**
     * Indica si el corazón de vida extra está visible.
     * @return {@code true} si el corazón aparece durante la invencibilidad
     */
    public boolean isCorazonVisible() {
        return corazonVisible;
    }

    /**
     * Define si el corazón de vida extra debe mostrarse.
     * @param corazonVisible {@code true} para mostrar el corazón
     */
    public void setCorazonVisible(boolean corazonVisible) {
        this.corazonVisible = corazonVisible;
    }

    /**
     * Obtiene el tiempo restante de invencibilidad.
     * @return segundos restantes
     */
    public int getContadorInvencible() {
        return contadorInvencible;
    }

    /**
     * Establece los segundos restantes de invencibilidad.
     * @param contadorInvencible segundos que mostrará el contador
     */
    public void setContadorInvencible(int contadorInvencible) {
        this.contadorInvencible = contadorInvencible;
    }

    /**
     * Indica si el jugador tiene protección temporal contra otro choque.
     * @return {@code true} si la protección está activa
     */
    public boolean isProtegido() {
        return protegido;
    }

    /**
     * Activa o desactiva la protección temporal contra colisiones repetidas.
     * @param protegido {@code true} para activar la protección
     */
    public void setProtegido(boolean protegido) {
        this.protegido = protegido;
    }


    // Guarda los datos de una partida terminada en el ranking
    /**
     * Añade una partida al ranking mientras haya espacio disponible.
     * @param nombre nombre del jugador
     * @param puntos puntaje obtenido
     * @param tiempo duración de la partida en segundos
     */
    public static void registrarJugador(String nombre, int puntos, int tiempo) {
        if (totalJugadores < nombres.length) {
            nombres[totalJugadores] = nombre;
            puntajes[totalJugadores] = puntos;
            tiempos[totalJugadores] = tiempo;
            totalJugadores++;
            ordenarRanking();
            guardarRanking();
        }
    }

    /** Lee del archivo de texto los resultados de partidas anteriores. */
    private static void cargarRanking() {
        if (!ARCHIVO_RANKING.exists()) {
            return;
        }

        try (Scanner lector = new Scanner(ARCHIVO_RANKING)) {
            while (lector.hasNextLine() && totalJugadores < nombres.length) {
                String[] datos = lector.nextLine().split(";", 3);
                if (datos.length == 3) {
                    try {
                        nombres[totalJugadores] = datos[0];
                        puntajes[totalJugadores] = Integer.parseInt(datos[1]);
                        tiempos[totalJugadores] = Integer.parseInt(datos[2]);
                        totalJugadores++;
                    } catch (NumberFormatException registroInvalido) {
                        // Se ignoran líneas con datos incompletos.
                    }
                }
            }
            ordenarRanking();
        } catch (FileNotFoundException error) {
            System.err.println("No se pudo leer el top: " + error.getMessage());
        }
    }

    /** Guarda cada resultado en una línea de top_jugadores.txt. */
    private static void guardarRanking() {
        try (PrintWriter escritor = new PrintWriter(new FileWriter(ARCHIVO_RANKING))) {
            for (int i = 0; i < totalJugadores; i++) {
                escritor.println(nombres[i] + ";" + puntajes[i] + ";" + tiempos[i]);
            }
            if (escritor.checkError()) {
                System.err.println("No se pudo escribir el archivo: " + ARCHIVO_RANKING.getAbsolutePath());
            }
        } catch (IOException error) {
            System.err.println("No se pudo guardar el top: " + error.getMessage());
        }
    }

    //METODO BUBBLE SORT
    //ordena a los jugadores de mayor a menor segun el puntaje obtenido
    /** Ordena el ranking de mayor a menor puntaje y conserva nombre y tiempo asociados. */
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
    /**
     * Construye recursivamente el texto del top tres de jugadores.
     * @param i índice del jugador que se va a procesar
     * @param texto texto acumulado del ranking
     * @return texto con los jugadores y sus resultados
     */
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
