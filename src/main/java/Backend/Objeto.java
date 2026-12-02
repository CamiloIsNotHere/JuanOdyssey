package Backend;

import javax.imageio.ImageIO;
import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.io.IOException;

/**
 * Objeto coleccionable que se desplaza hacia el jugador.
 */
public class Objeto {
    private static BufferedImage moneda = cargar("/Sprites/Items/Moneda/sprite-frame-31.png");
    private static BufferedImage herradura = cargar("/Sprites/Items/Herradura/sprite-frame-2.png");
    private static BufferedImage corazon = cargar("/Sprites/Items/Corazon/sprite-frame-1.png");
    private int x;
    private int y;
    private int tipo;
    private static int VELOCIDAD = 4;

    /**
     * Carga una imagen de objeto desde los recursos del juego.
     *
     * @param ruta ruta del recurso dentro del classpath
     * @return imagen cargada
     */
    private static BufferedImage cargar(String ruta) {
        var recurso = Objeto.class.getResource(ruta);
        if (recurso == null) {
            System.err.println("No se encontro la imagen: " + ruta);
            return null;
        }
        try {
            return ImageIO.read(recurso);
        } catch (IOException e) {
            System.err.println("No se pudo cargar la imagen " + ruta + ": " + e.getMessage());
            return null;
        }
    }

    /**
     * Crea un objeto en la posición indicada.
     *
     * @param x posición horizontal inicial
     * @param y posición vertical
     * @param tipo tipo de objeto: moneda, herradura o corazón
     */
    public Objeto(int x, int y, int tipo) {
        this.x = x;
        this.y = y;
        this.tipo = tipo;
    }

    /**
     * Mueve el objeto y aplica su efecto si el jugador lo recoge.
     *
     * @param jugador jugador que puede recoger el objeto
     * @param aumentoVelocidad incremento de velocidad de la partida
     * @return cero si sigue activo, un valor positivo si fue recogido o
     *         {@code -1} si salió de la pantalla
     */
    public int mover(Player jugador, int aumentoVelocidad) {
        x -= VELOCIDAD + aumentoVelocidad;
        if (jugador.chocaCon(x, y, 40, 40)) {
            if (tipo == 1) {
                jugador.activarEscudo();
            } else if (tipo == 2) {
                jugador.ganarVida();
            }
            return tipo + 1;
        }
        return x + 40 < 0 ? -1 : 0;
    }

    /**
     * Dibuja el objeto según su tipo.
     *
     * @param g contexto gráfico donde se dibuja
     */
    public void draw(Graphics g) {
        BufferedImage imagen = switch (tipo) {
            case 0 -> moneda;
            case 1 -> herradura;
            default -> corazon;
        };
        g.drawImage(imagen, x, y, 40, 40, null);
    }
}
