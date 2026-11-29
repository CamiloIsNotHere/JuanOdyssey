package Frontend;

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
    private final Font fuente;
    private final long inicio = System.nanoTime();

    public UI() {
        try (InputStream archivoFuente = getClass().getResourceAsStream("/UI/PressStart2P-Regular.ttf")) {
            imagen = ImageIO.read(getClass().getResource("/UI/Tiempo.png"));
            fuente = Font.createFont(Font.TRUETYPE_FONT, archivoFuente).deriveFont(10f);
        } catch (IOException | FontFormatException e) {
            throw new IllegalStateException("No se pudo cargar el reloj", e);
        }
    }

    public void draw(Graphics g) {
        long segundos = (System.nanoTime() - inicio) / 1_000_000_000;
        g.drawImage(imagen, 15, 10, 218, 95, null);
        g.setFont(fuente);
        g.setColor(new Color(255, 230, 166));
        g.drawString(
                String.format(Locale.ROOT, "%02d:%02d", segundos / 60, segundos % 60),
                90, 60);
    }
}
