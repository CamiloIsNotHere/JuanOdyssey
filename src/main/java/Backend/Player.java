package Backend;

import javax.imageio.ImageIO;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Rectangle;
import java.awt.event.KeyEvent;
import java.awt.image.BufferedImage;
import java.io.IOException;

public class Player {
    private final int x = 100;
    private static final int[] CENTROS_CARRILES = {355, 434, 521, 610, 703};
    private static final int CENTRO_CABALLO = 53;
    private int y = CENTROS_CARRILES[0] - CENTRO_CABALLO;
    private int carrilActual;
    private boolean leftPressed;
    private boolean rightPressed;
    private boolean upPressed;
    private boolean downPressed;
    private int vidas = 3;
    private long escudoHasta;

    private final BufferedImage[] frames = new BufferedImage[8];
    private final int width = 195;
    private final int height = 126;
    private int spriteCounter = 0;
    private int spriteNum = 1;

    public Player() {
        cargarSprites();
    }

    private void cargarSprites() {
        try {
            for (int i = 0; i < frames.length; i++) {
                String ruta = "/Sprites/Juan/Corriendo/run" + (i + 1) + ".png";
                frames[i] = ImageIO.read(getClass().getResource(ruta));
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void moverJugador() {
        int destinoY = CENTROS_CARRILES[carrilActual] - CENTRO_CABALLO;
        if (y < destinoY) {
            y = Math.min(y + 8, destinoY);
        } else if (y > destinoY) {
            y = Math.max(y - 8, destinoY);
        }

        if (leftPressed || rightPressed) {
            spriteCounter++;
            if (spriteCounter > 8) {
                spriteCounter = 0;
                spriteNum = spriteNum % frames.length + 1;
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

    public static int getCantidadCarriles() {
        return CENTROS_CARRILES.length;
    }

    public static int getCentroCarril(int carril) {
        return CENTROS_CARRILES[carril];
    }

    public int getVidas() {
        return vidas;
    }

    public boolean chocaCon(int x, int y, int ancho, int alto) {
        return new Rectangle(this.x, this.y, 100, 100)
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

    public void keyPressed(KeyEvent e) {
        switch (e.getKeyCode()) {
            case KeyEvent.VK_A, KeyEvent.VK_LEFT -> leftPressed = true;
            case KeyEvent.VK_D, KeyEvent.VK_RIGHT -> rightPressed = true;
            case KeyEvent.VK_W, KeyEvent.VK_UP -> {
                if (!upPressed) {
                    carrilActual = Math.max(0, carrilActual - 1);
                    upPressed = true;
                }
            }
            case KeyEvent.VK_S, KeyEvent.VK_DOWN -> {
                if (!downPressed) {
                    carrilActual = Math.min(CENTROS_CARRILES.length - 1, carrilActual + 1);
                    downPressed = true;
                }
            }
        }
    }

    public void keyReleased(KeyEvent e) {
        switch (e.getKeyCode()) {
            case KeyEvent.VK_A, KeyEvent.VK_LEFT -> leftPressed = false;
            case KeyEvent.VK_D, KeyEvent.VK_RIGHT -> rightPressed = false;
            case KeyEvent.VK_W, KeyEvent.VK_UP -> upPressed = false;
            case KeyEvent.VK_S, KeyEvent.VK_DOWN -> downPressed = false;
        }
    }

    public void draw(Graphics g) {
        if (tieneEscudo()) {
            g.setColor(Color.CYAN);
            g.drawOval(x - 5, y - 5, width + 10, height + 10);
        }
        BufferedImage image = frames[spriteNum - 1];
        if (image != null) {
            g.drawImage(image, x, y, width, height, null);
        }
    }
}
