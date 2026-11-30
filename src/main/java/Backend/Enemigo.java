package Backend;

import javax.imageio.ImageIO;
import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.io.IOException;

public class Enemigo {
    public BufferedImage frame1, frame2, frame3, frame4, frame5, frame6, frame7, frame8;
    private int x;
    private final int y;
    private final int velocidad;
    private int spriteCounter;
    private int spriteNum = 1;

    public Enemigo(int x, int y, int velocidad) {
        this.x = x;
        this.y = y;
        this.velocidad = velocidad;
        GetEnemySprite();
    }

    public void GetEnemySprite() {
        try {
            frame1 = ImageIO.read(getClass().getResource("/Sprites/Enemigos/Murcielago/frame_001.png"));
            frame2 = ImageIO.read(getClass().getResource("/Sprites/Enemigos/Murcielago/frame_002.png"));
            frame3 = ImageIO.read(getClass().getResource("/Sprites/Enemigos/Murcielago/frame_003.png"));
            frame4 = ImageIO.read(getClass().getResource("/Sprites/Enemigos/Murcielago/frame_004.png"));
            frame5 = ImageIO.read(getClass().getResource("/Sprites/Enemigos/Murcielago/frame_005.png"));
            frame6 = ImageIO.read(getClass().getResource("/Sprites/Enemigos/Murcielago/frame_006.png"));
            frame7 = ImageIO.read(getClass().getResource("/Sprites/Enemigos/Murcielago/frame_007.png"));
            frame8 = ImageIO.read(getClass().getResource("/Sprites/Enemigos/Murcielago/frame_008.png"));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public boolean mover(Player jugador, int aumentoVelocidad) {
        x -= velocidad + aumentoVelocidad;
        spriteCounter++;
        if (spriteCounter > 8) {
            spriteNum++;
            spriteCounter = 0;
            if (spriteNum > 8) {
                spriteNum = 1;
            }
        }

        if (jugador.chocaCon(x, y, 90, 90)) {
            jugador.perderVida();
            return false;
        }
        return x + 90 >= 0;
    }

    public void draw(Graphics g) {
        BufferedImage image = switch (spriteNum) {
            case 2 -> frame2;
            case 3 -> frame3;
            case 4 -> frame4;
            case 5 -> frame5;
            case 6 -> frame6;
            case 7 -> frame7;
            case 8 -> frame8;
            default -> frame1;
        };
        if (image != null) {
            g.drawImage(image, x, y, 90, 90, null);
        }
    }
}
