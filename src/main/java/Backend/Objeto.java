package Backend;

import javax.imageio.ImageIO;
import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.io.IOException;

public class Objeto {
    private static final BufferedImage moneda = cargar("/Sprites/Items/Moneda/sprite-frame-31.png");
    private static final BufferedImage herradura = cargar("/Sprites/Items/Herradura/sprite-frame-2.png");
    private static final BufferedImage corazon = cargar("/Sprites/Items/Corazon/sprite-frame-1.png");
    private int x;
    private final int y;
    private final int tipo;
    private static final int VELOCIDAD = 4;

    private static BufferedImage cargar(String ruta) {
        try {
            return ImageIO.read(Objeto.class.getResource(ruta));
        } catch (IOException e) {
            throw new IllegalStateException("No se pudo cargar: " + ruta, e);
        }
    }

    public Objeto(int x, int y, int tipo) {
        this.x = x;
        this.y = y;
        this.tipo = tipo;
    }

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

    public void draw(Graphics g) {
        BufferedImage imagen = switch (tipo) {
            case 0 -> moneda;
            case 1 -> herradura;
            default -> corazon;
        };
        g.drawImage(imagen, x, y, 40, 40, null);
    }
}
