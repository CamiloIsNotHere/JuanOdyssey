package Backend;

import java.awt.Graphics;
import java.awt.Rectangle;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.List;
import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.IOException;

public class Player implements KeyListener {
    private final int x = 100;
    private int y = 280;
    private final List<Integer> carriles = List.of(280, 390, 520, 650);
    private int carrilActual;
    private boolean leftPressed;
    private boolean rightPressed;
    private boolean upPressed;
    private boolean downPressed;
    private int vidas = 3;
    private long escudoHasta;

    public BufferedImage run1, run2, run3, run4, run5, run6, run7, run8;
    private final int width = 195;
    private final int height = 126;
    private int spriteCounter = 0;
    private int spriteNum = 1;

    public Player() {
        GetPlayerSprite();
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
        int destinoY = carriles.get(carrilActual);
        if (y < destinoY) {
            y = Math.min(y + 8, destinoY);
        } else if (y > destinoY) {
            y = Math.max(y - 8, destinoY);
        }

        if (leftPressed || rightPressed) {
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

    public int moverFondo(int aumento) {
        if (rightPressed) return -(5 + aumento);
        if (leftPressed) return 5 + aumento;
        return 0;
    }

    public int getY() {
        return y;
    }

    public int getVidas() {
        return vidas;
    }

    public boolean chocaCon(int x, int y, int ancho, int alto) {
        return new Rectangle(this.x, this.y, width, height)
                .intersects(new Rectangle(x, y, ancho, alto));
    }

    public void perderVida() {
        if (vidas > 0 && !tieneEscudo()) {
            vidas--;
        }
    }

    public void activarEscudo() {
        escudoHasta = System.currentTimeMillis() + 5000;
    }

    public boolean tieneEscudo() {
        return System.currentTimeMillis() < escudoHasta;
    }

    public void ganarVida() {
        if (vidas < 3) {
            vidas++;
        }
    }

    @Override
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_A || e.getKeyCode() == KeyEvent.VK_LEFT) {
            leftPressed = true;
        }
        if (e.getKeyCode() == KeyEvent.VK_D || e.getKeyCode() == KeyEvent.VK_RIGHT) {
            rightPressed = true;
        }
        if ((e.getKeyCode() == KeyEvent.VK_W || e.getKeyCode() == KeyEvent.VK_UP) && !upPressed) {
            carrilActual = Math.max(0, carrilActual - 1);
            upPressed = true;
        }
        if ((e.getKeyCode() == KeyEvent.VK_S || e.getKeyCode() == KeyEvent.VK_DOWN) && !downPressed) {
            carrilActual = Math.min(carriles.size() - 1, carrilActual + 1);
            downPressed = true;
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
        if (e.getKeyCode() == KeyEvent.VK_W || e.getKeyCode() == KeyEvent.VK_UP) {
            upPressed = false;
        }
        if (e.getKeyCode() == KeyEvent.VK_S || e.getKeyCode() == KeyEvent.VK_DOWN) {
            downPressed = false;
        }
    }

    public void draw(Graphics g) {
        if (tieneEscudo()) {
            g.setColor(java.awt.Color.CYAN);
            g.drawOval(x - 5, y - 5, width + 10, height + 10);
        }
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
