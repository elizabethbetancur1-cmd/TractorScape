package Controlador;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import java.net.URL;

// CONTROLADOR: se encarga de cargar y detener los sonidos del videojuego
/**
 * Carga, reproduce y detiene los sonidos utilizados por el videojuego.
 */

public class ControladorSonido {

    /** Crea el controlador de utilidades de audio. */
    public ControladorSonido() {
    }

    // Método encargado de cargar archivos de sonido del videojuego
    /**
     * Carga un sonido de los recursos del proyecto.
     * @param ruta dato recibido por este método
     * @return resultado de la operación
     */

    public static Clip cargarSonido(String ruta) {

        try {
            // Obtiene la ruta del archivo de sonido
            URL url = ControladorSonido.class.getResource(ruta);

            // Convierte el archivo de sonido en un flujo de audio
            AudioInputStream audio = AudioSystem.getAudioInputStream(url);

            // Crea un clip de audio para reproducir el sonido
            Clip clip = AudioSystem.getClip();

            // Carga el sonido dentro del clip
            clip.open(audio);

            // Retorna el sonido cargado correctamente
            return clip;

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    // Reproduce un sonido desde el inicio (si se cargó correctamente)
    /**
     * Reproduce un clip desde el comienzo si está disponible.
     * @param clip dato recibido por este método
     */

    public static void reproducir(Clip clip) {
        if (clip != null) {
            clip.stop();
            clip.setFramePosition(0);
            clip.start();
        }
    }

    // Detiene y libera un sonido (si se cargó correctamente)
    /**
     * Detiene y libera un clip si está disponible.
     * @param clip dato recibido por este método
     */

    public static void detener(Clip clip) {
        if (clip != null) {
            clip.stop();
            clip.close();
        }
    }
}