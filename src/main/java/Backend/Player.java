package Backend;

import javax.imageio.ImageIO;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Rectangle;
import java.awt.event.KeyEvent;
import java.awt.image.BufferedImage;
import java.io.IOException;

/**
 * Mantiene el estado del jugador, sus controles, movimiento y apariencia.
 */
public class Player {
    private int x = 100;
    private static int[] CENTROS_CARRILES = {355, 434, 521, 610, 703};
    private static int CENTRO_CABALLO = 53;
    private int y = CENTROS_CARRILES[0] - CENTRO_CABALLO;
    private int carrilActual;
    private boolean leftPressed;
    private boolean rightPressed;
    private boolean upPressed;
    private boolean downPressed;
    private int vidas = 3;
    private int escudoRestante;

    private BufferedImage[] frames = new BufferedImage[8];
    private int width = 195;
    private int height = 126;
    private int spriteCounter = 0;
    private int spriteNum = 1;

    /**
     * Crea al jugador con sus valores iniciales y carga su animación.
     */
    public Player() {
        cargarSprites();
    }

    /**
     * Carga los fotogramas de la animación de carrera.
     */
    private void cargarSprites() {
        for (int i = 0; i < frames.length; i++) {
            String ruta = "/Sprites/Juan/Corriendo/run" + (i + 1) + ".png";
            try {
                var recurso = getClass().getResource(ruta);
                if (recurso == null) {
                    System.err.println("No se encontro el sprite: " + ruta);
                    continue;
                }
                frames[i] = ImageIO.read(recurso);
            } catch (IOException e) {
                System.err.println("No se pudo cargar el sprite " + ruta + ": " + e.getMessage());
            }
        }
    }

    /**
     * Actualiza el carril, la posición vertical y la animación del jugador.
     */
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

    /**
     * Calcula el desplazamiento del fondo según la dirección horizontal.
     *
     * @param aumento incremento de velocidad actual
     * @return desplazamiento horizontal del fondo
     */
    public int moverFondo(int aumento) {
        if (rightPressed) {
            return -(5 + aumento);
        }
        if (leftPressed) {
            return 5 + aumento;
        }
        return 0;
    }

    /**
     * Obtiene la cantidad de carriles disponibles.
     *
     * @return número de carriles
     */
    public static int getCantidadCarriles() {
        return CENTROS_CARRILES.length;
    }

    /**
     * Obtiene la coordenada vertical central de un carril.
     *
     * @param carril índice del carril
     * @return coordenada vertical central del carril
     */
    public static int getCentroCarril(int carril) {
        return CENTROS_CARRILES[carril];
    }

    /**
     * Obtiene las vidas restantes del jugador.
     *
     * @return cantidad de vidas
     */
    public int getVidas() {
        return vidas;
    }

    /**
     * Comprueba si la hitbox del jugador intersecta un rectángulo.
     *
     * @param x posición horizontal del rectángulo
     * @param y posición vertical del rectángulo
     * @param ancho ancho del rectángulo
     * @param alto alto del rectángulo
     * @return {@code true} si las áreas se intersectan
     */
    public boolean chocaCon(int x, int y, int ancho, int alto) {
        int hitboxAncho = width / 3;
        int hitboxAlto = height / 3;
        return new Rectangle(this.x + hitboxAncho, this.y + hitboxAlto,
                hitboxAncho, hitboxAlto)
                .intersects(new Rectangle(x, y, ancho, alto));
    }

    /**
     * Quita una vida, salvo que no queden vidas o el escudo esté activo.
     */
    public void perderVida() {
        if (vidas > 0 && !tieneEscudo()) {
            vidas--;
        }
    }

    /**
     * Activa el escudo durante cinco segundos.
     */
    public void activarEscudo() {
        escudoRestante = 50;
    }

    /** Reduce el tiempo restante del escudo en una décima de segundo. */
    public void actualizarTemporizador() {
        if (escudoRestante > 0) {
            escudoRestante--;
        }
    }

    /**
     * Indica si el escudo continúa activo.
     *
     * @return {@code true} mientras el escudo proteja al jugador
     */
    public boolean tieneEscudo() {
        return escudoRestante > 0;
    }

    /**
     * Añade una vida sin superar el máximo de tres.
     */
    public void ganarVida() {
        if (vidas < 3) {
            vidas++;
        }
    }

    /**
     * Actualiza el estado de movimiento al presionar una tecla.
     *
     * @param e evento de teclado recibido
     */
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

    /**
     * Actualiza el estado de movimiento al soltar una tecla.
     *
     * @param e evento de teclado recibido
     */
    public void keyReleased(KeyEvent e) {
        switch (e.getKeyCode()) {
            case KeyEvent.VK_A, KeyEvent.VK_LEFT -> leftPressed = false;
            case KeyEvent.VK_D, KeyEvent.VK_RIGHT -> rightPressed = false;
            case KeyEvent.VK_W, KeyEvent.VK_UP -> upPressed = false;
            case KeyEvent.VK_S, KeyEvent.VK_DOWN -> downPressed = false;
        }
    }

    /**
     * Dibuja al jugador y, cuando corresponda, el escudo.
     *
     * @param g contexto gráfico donde se dibuja
     */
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
