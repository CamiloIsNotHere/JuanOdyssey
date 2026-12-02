package Frontend;

import javax.sound.sampled.*;
import java.io.IOException;
import java.net.URL;

/**
 * Carga y reproduce la música y los efectos de sonido del juego.
 */
public class AudioManager {
    public static String MUSICA_MENU = "/Sonidos/Inicio.wav";
    public static String MUSICA_JUEGO = "/Sonidos/Durante el juego.wav";
    public static String EFECTO_COLISION = "/Sonidos/Colision (mp3cut.net).wav";
    public static String EFECTO_GAME_OVER = "/Sonidos/GameOver.wav";

    private static Clip musica;

    private AudioManager() {
    }

    /**
     * Reproduce una pista en bucle.
     */
    public static synchronized void reproducirMusica(String ruta) {
        detenerMusica();
        try {
            musica = cargar(ruta);
            musica.loop(Clip.LOOP_CONTINUOUSLY);
        } catch (IllegalStateException e) {
            detenerMusica();
            System.err.println(e.getMessage());
        }
    }

    /**
     * Detiene la música actual.
     */
    public static synchronized void detenerMusica() {
        if (musica != null) {
            musica.stop();
            musica.close();
            musica = null;
        }
    }

    /**
     * Reproduce un efecto una vez.
     */
    public static synchronized void reproducirEfecto(String ruta) {
        Clip efecto = null;
        try {
            efecto = cargar(ruta);
            Clip clip = efecto;
            efecto.addLineListener(evento -> {
                if (evento.getType() == LineEvent.Type.STOP) {
                    clip.close();
                }
            });
            efecto.start();
        } catch (IllegalStateException e) {
            if (efecto != null) {
                efecto.close();
            }
            System.err.println(e.getMessage());
        }
    }

    private static Clip cargar(String ruta) {
        URL recurso = AudioManager.class.getResource(ruta);
        if (recurso == null) {
            throw new IllegalStateException("No se encontro el sonido: " + ruta);
        }

        try (AudioInputStream audio = AudioSystem.getAudioInputStream(recurso)) {
            Clip clip = AudioSystem.getClip();
            clip.open(audio);
            return clip;
        } catch (IOException | UnsupportedAudioFileException | LineUnavailableException e) {
            throw new IllegalStateException("No se pudo cargar el sonido: " + ruta, e);
        }
    }
}
