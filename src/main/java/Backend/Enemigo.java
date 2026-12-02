package Backend;

import javax.imageio.ImageIO;
import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.io.IOException;

/**
 * Enemigo animado que avanza hacia el jugador y puede quitarle una vida.
 */
public class Enemigo {
    private static BufferedImage[] FRAMES = cargarSprites();
    private int x;
    private int y;
    private int velocidad;
    private int spriteCounter;
    private int spriteNum = 1;

    /**
     * Crea un enemigo en la posición indicada.
     *
     * @param x posición horizontal inicial
     * @param y posición vertical
     * @param velocidad cantidad de píxeles que avanza por actualización
     */
    public Enemigo(int x, int y, int velocidad) {
        this.x = x;
        this.y = y;
        this.velocidad = velocidad;
    }

    private static BufferedImage[] cargarSprites() {
        BufferedImage[] frames = new BufferedImage[8];
        for (int i = 0; i < frames.length; i++) {
            String ruta = "/Sprites/Enemigos/Murcielago/frame_00" + (i + 1) + ".png";
            try {
                var recurso = Enemigo.class.getResource(ruta);
                if (recurso == null) {
                    System.err.println("No se encontro el sprite: " + ruta);
                    continue;
                }
                frames[i] = ImageIO.read(recurso);
            } catch (IOException e) {
                System.err.println("No se pudo cargar el sprite " + ruta + ": " + e.getMessage());
            }
        }
        return frames;
    }

    /**
     * Avanza el enemigo, actualiza su animación y comprueba colisiones.
     *
     * @param jugador jugador con el que se comprueba la colisión
     * @param aumentoVelocidad incremento de velocidad de la partida
     * @return {@code true} si el enemigo sigue en pantalla
     */
    public boolean mover(Player jugador, int aumentoVelocidad) {
        x -= velocidad + aumentoVelocidad;
        spriteCounter++;
        if (spriteCounter > 8) {
            spriteCounter = 0;
            spriteNum = spriteNum % FRAMES.length + 1;
        }

        if (jugador.chocaCon(x, y, 90, 90)) {
            jugador.perderVida();
            return false;
        }
        return x + 90 >= 0;
    }

    /**
     * Dibuja el fotograma actual del enemigo.
     *
     * @param g contexto gráfico donde se dibuja
     */
    public void draw(Graphics g) {
        BufferedImage image = FRAMES[spriteNum - 1];
        if (image != null) {
            g.drawImage(image, x, y, 90, 90, null);
        }
    }
}
