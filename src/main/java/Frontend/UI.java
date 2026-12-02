package Frontend;

import Backend.Player;

import javax.imageio.ImageIO;
import java.awt.Color;
import java.awt.Font;
import java.awt.FontFormatException;
import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.util.Locale;

/**
 * Dibuja la información fija de la partida, como tiempo, vidas y puntos.
 */
public class UI {
    private BufferedImage imagen;
    private BufferedImage[] vidas = new BufferedImage[4];
    private Font fuente;
    private Player player;

    /**
     * Carga los recursos de la interfaz y la vincula al jugador.
     *
     * @param player jugador cuyo estado se mostrará
     */
    public UI(Player player) {
        try (InputStream archivoFuente = getClass().getResourceAsStream("/UI/PressStart2P-Regular.ttf")) {
            imagen = cargarImagen("/UI/Tiempo.png");
            for (int i = 0; i < vidas.length; i++) {
                vidas[i] = cargarImagen("/Sprites/Items/Vidas/frame_00" + (i + 1) + ".png");
            }
            if (archivoFuente == null) {
                System.err.println("No se encontro la fuente de la interfaz; se usará Arial.");
                fuente = new Font("Arial", Font.PLAIN, 10);
            } else {
                fuente = Font.createFont(Font.TRUETYPE_FONT, archivoFuente).deriveFont(10f);
            }
        } catch (IOException | FontFormatException e) {
            System.err.println("No se pudo cargar la fuente de la interfaz: " + e.getMessage());
            fuente = new Font("Arial", Font.PLAIN, 10);
        }
        this.player = player;
    }

    private BufferedImage cargarImagen(String ruta) throws IOException {
        URL recurso = getClass().getResource(ruta);
        if (recurso == null) {
            System.err.println("No se encontro la imagen de la interfaz: " + ruta);
            return null;
        }
        return ImageIO.read(recurso);
    }

    /**
     * Dibuja el temporizador, las vidas y la puntuación actual.
     *
     * @param g contexto gráfico donde se dibuja
     * @param puntos puntuación actual
     * @param segundos tiempo transcurrido
     */
    public void draw(Graphics g, int puntos, int segundos) {
        g.drawImage(imagen, 15, 800, 218, 95, null);
        g.drawImage(vidas[3 - player.getVidas()], 250, 800, 280, 84, null);
        g.setColor(new Color(255, 230, 166));
        g.setFont(fuente.deriveFont(12f));
        g.drawString(String.format(Locale.ROOT, "%02d:%02d", segundos / 60, segundos % 60),125,850);
        g.setFont(fuente);
        g.drawString("Puntos: " + puntos, 570, 850);
    }
}
