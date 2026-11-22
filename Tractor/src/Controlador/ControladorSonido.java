package Controlador;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import java.net.URL;

// CONTROLADOR: se encarga de cargar y detener los sonidos del videojuego
public class ControladorSonido {

    // Metodo encargado de cargar archivos de sonido del videojuego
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
    public static void reproducir(Clip clip) {
        if (clip != null) {
            clip.stop();
            clip.setFramePosition(0);
            clip.start();
        }
    }

    // Detiene y libera un sonido (si se cargó correctamente)
    public static void detener(Clip clip) {
        if (clip != null) {
            clip.stop();
            clip.close();
        }
    }
}
