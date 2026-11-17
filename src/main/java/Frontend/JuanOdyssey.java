package Frontend;

import Backend.Player;

import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class JuanOdyssey extends JPanel implements Runnable, KeyListener {
    //Dimesiones Pantalla
    public int anchoPantalla = 1000;
    public int altoPantalla = 700;

    //Instanciar al jugador
    private Player player;


    public JuanOdyssey() {
        setPreferredSize(new Dimension(anchoPantalla, altoPantalla));
        setBackground(Color.black);
        setFocusable(true);
        addKeyListener(this);
        player = new Player(this);
        new Thread(this, "juan-odyssey-loop").start();
    }

    @Override
    public void run() {
        while (true) {
            player.moverJugador();
            repaint();
            try {
                Thread.sleep(16);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        player.draw(g);
    }

    @Override
    public void keyTyped(KeyEvent e) {
    }

    @Override
    public void keyPressed(KeyEvent e) {
        player.keyPressed(e);
    }

    @Override
    public void keyReleased(KeyEvent e) {
        player.keyReleased(e);
    }
}
