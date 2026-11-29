package Backend;

import java.awt.Graphics;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.IOException;

public class Player implements KeyListener {
    private int x = 100;
    private final int y = 280;
    private final int velocidad = 5;
    private final int anchoPantalla;
    private boolean leftPressed;
    private boolean rightPressed;

    public BufferedImage run1, run2, run3, run4, run5, run6, run7, run8;
    private final int width = 195;
    private final int height = 126;
    private int spriteCounter = 0;
    private int spriteNum = 1;

    public Player(int anchoPantalla) {
        this.anchoPantalla = anchoPantalla;
        GetPlayerSprite();

        /*
        JoystickController controller = new JoystickController();
        controller.init();
        controller.movimiento(
                () -> leftPressed = true,
                () -> leftPressed = false,
                () -> rightPressed = true,
                () -> rightPressed = false);
        */
    }

    public void GetPlayerSprite(){
        try {
            run1 = ImageIO.read(getClass().getResource("/Sprites/Juan/Corriendo/run1.png"));
            run2 = ImageIO.read(getClass().getResource("/Sprites/Juan/Corriendo/run2.png"));
            run3 = ImageIO.read(getClass().getResource("/Sprites/Juan/Corriendo/run3.png"));
            run4 = ImageIO.read(getClass().getResource("/Sprites/Juan/Corriendo/run4.png"));
            run5 = ImageIO.read(getClass().getResource("/Sprites/Juan/Corriendo/run5.png"));
            run6 = ImageIO.read(getClass().getResource("/Sprites/Juan/Corriendo/run6.png"));
            run7 = ImageIO.read(getClass().getResource("/Sprites/Juan/Corriendo/run7.png"));
            run8 = ImageIO.read(getClass().getResource("/Sprites/Juan/Corriendo/run8.png"));
        }catch (IOException e){
            e.printStackTrace();
        }
    }

    public void moverJugador() {
        if (leftPressed) {
            x -= velocidad;
        }
        if (rightPressed) {
            x += velocidad;
        }

        if (x < 0) {
            x = 0;
        }

        if (x > anchoPantalla - width) {
            x = anchoPantalla - width;
        }

        if (leftPressed != rightPressed) {
            spriteCounter++;
            if (spriteCounter > 8) {
                spriteNum++;
                spriteCounter = 0;
                if (spriteNum > 8) {
                    spriteNum = 1;
                }
            }
        } else {
            spriteNum = 1;
            spriteCounter = 0;
        }
    }

    public int getX() {
        return x;
    }

    @Override
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_A || e.getKeyCode() == KeyEvent.VK_LEFT) {
            leftPressed = true;
        }
        if (e.getKeyCode() == KeyEvent.VK_D || e.getKeyCode() == KeyEvent.VK_RIGHT) {
            rightPressed = true;
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_A || e.getKeyCode() == KeyEvent.VK_LEFT) {
            leftPressed = false;
        }
        if (e.getKeyCode() == KeyEvent.VK_D || e.getKeyCode() == KeyEvent.VK_RIGHT) {
            rightPressed = false;
        }
    }

    public void draw(Graphics g) {
        BufferedImage image = switch (spriteNum) {
            case 2 -> run2;
            case 3 -> run3;
            case 4 -> run4;
            case 5 -> run5;
            case 6 -> run6;
            case 7 -> run7;
            case 8 -> run8;
            default -> run1;
        };
        if (image != null) {
            g.drawImage(image, x, y, width, height, null);
        }
    }

    @Override
    public void keyTyped(KeyEvent e) {
    }
}
