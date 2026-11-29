package Frontend;

import Backend.Player;
import Backend.Herradura;
import Backend.Corazon;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;

public class JuanOdyssey extends JPanel {
    //Dimesiones Pantalla
    public int anchoPantalla = 1200;
    public int altoPantalla = 900;

    //Instanciar al jugador
    private final Player player;
    private final Herradura herradura;
    private final Corazon corazon;
    private UI ui;
    private BufferedImage fondo;
    private final int posicionInicialJugador;


    public JuanOdyssey(Player player, int anchoPantalla, int altoPantalla) {
        this.player = player;
        this.anchoPantalla = anchoPantalla;
        this.altoPantalla = altoPantalla;
        posicionInicialJugador = player.getX();
        herradura = new Herradura(200, 300);
        corazon = new Corazon(anchoPantalla / 2 + 100, altoPantalla - 100);
        setPreferredSize(new Dimension(anchoPantalla, altoPantalla));
        setBackground(Color.black);
        setFocusable(true);
        GetBackground();
        ui = new UI();
    }

    public void GetBackground(){
        try {
            fondo = ImageIO.read(getClass().getResource("/Sprites/Fondo.png"));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        //Fondo
        int desplazamientoFondo = Math.floorMod(posicionInicialJugador - player.getX(), anchoPantalla);
        g.drawImage(fondo, desplazamientoFondo - anchoPantalla, 0, anchoPantalla, altoPantalla, null);
        g.drawImage(fondo, desplazamientoFondo, 0, anchoPantalla, altoPantalla, null);

        //Interfaz fija en pantalla
        ui.draw(g);


        g.setColor(Color.white);
        g.setFont(new Font("Arial", Font.BOLD, 20));
        g.drawString("Puntos: ", 190, 30);
        g.drawString("Vidas: ",380,30);
        herradura.draw(g);
        corazon.draw(g);
        //Jugador
        player.draw(g);
    }
}
