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
import java.util.Locale;

public class UI {
    private final BufferedImage imagen;
    private final BufferedImage[] vidas = new BufferedImage[4];
    private final Font fuente;
    private final long inicio = System.nanoTime();
    private final Player player;

    public UI(Player player) {
        try (InputStream archivoFuente = getClass().getResourceAsStream("/UI/PressStart2P-Regular.ttf")) {
            imagen = ImageIO.read(getClass().getResource("/UI/Tiempo.png"));
            for (int i = 0; i < vidas.length; i++) {
                vidas[i] = ImageIO.read(getClass().getResource(
                        "/Sprites/Items/Vidas/frame_00" + (i + 1) + ".png"));
            }
            fuente = Font.createFont(Font.TRUETYPE_FONT, archivoFuente).deriveFont(10f);
        } catch (IOException | FontFormatException e) {
            throw new IllegalStateException("No se pudo cargar la interfaz", e);
        }
        this.player = player;
    }

    public void draw(Graphics g, int puntos) {
        long segundos = (System.nanoTime() - inicio) / 1_000_000_000;
        g.drawImage(imagen, 15, 800, 218, 95, null);
        g.drawImage(vidas[3 - player.getVidas()], 250, 800, 280, 84, null);
        g.setFont(fuente);
        g.setColor(new Color(255, 230, 166));
        g.drawString(String.format(Locale.ROOT, "%02d:%02d", segundos / 60, segundos % 60),90,850);
        g.drawString("Puntos: " + puntos, 570, 850);
    }
}
