package Backend;

import javax.imageio.ImageIO;
import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.io.IOException;

public class Enemigo {
    private final BufferedImage[] frames = new BufferedImage[8];
    private int x;
    private final int y;
    private final int velocidad;
    private int spriteCounter;
    private int spriteNum = 1;

    public Enemigo(int x, int y, int velocidad) {
        this.x = x;
        this.y = y;
        this.velocidad = velocidad;
        cargarSprites();
    }

    private void cargarSprites() {
        try {
            for (int i = 0; i < frames.length; i++) {
                String ruta = "/Sprites/Enemigos/Murcielago/frame_00" + (i + 1) + ".png";
                frames[i] = ImageIO.read(getClass().getResource(ruta));
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public boolean mover(Player jugador, int aumentoVelocidad) {
        x -= velocidad + aumentoVelocidad;
        spriteCounter++;
        if (spriteCounter > 8) {
            spriteCounter = 0;
            spriteNum = spriteNum % frames.length + 1;
        }

        if (jugador.chocaCon(x, y, 90, 90)) {
            jugador.perderVida();
            return false;
        }
        return x + 90 >= 0;
    }

    public void draw(Graphics g) {
        BufferedImage image = frames[spriteNum - 1];
        if (image != null) {
            g.drawImage(image, x, y, 90, 90, null);
        }
    }
}
