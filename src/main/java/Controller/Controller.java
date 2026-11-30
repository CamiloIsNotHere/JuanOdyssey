package Controller;

import Backend.Player;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class Controller implements Runnable, KeyListener {
    private final Player player;
    private final JuanOdyssey view;
    private boolean running;

    public Controller(Player player, JuanOdyssey view) {
        this.player = player;
        this.view = view;
    }

    public void start() {
        if (running) {
            return;
        }
        running = true;
        new Thread(this, "juan-odyssey-loop").start();
    }

    @Override
    public void run() {
        while (running) {
            player.moverJugador();
            view.moverFondo();
            view.moverEnemigos();
            view.moverObjetos();
            if (player.getVidas() == 0) {
                running = false;
                view.mostrarGameOver();
            }
            view.repaint();
            try {
                Thread.sleep(16);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                running = false;
            }
        }
    }

    @Override
    public void keyPressed(KeyEvent e) {
        player.keyPressed(e);
    }

    @Override
    public void keyReleased(KeyEvent e) {
        player.keyReleased(e);
    }

    @Override
    public void keyTyped(KeyEvent e) {
    }
}
