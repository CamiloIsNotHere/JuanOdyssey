package Controller;

import Backend.Player;
import Frontend.JuanOdyssey;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

/**
 * Controla las entradas de teclado y el ciclo de actualización de la partida.
 */
public class Controller extends KeyAdapter implements Runnable {
    private Player player;
    private JuanOdyssey view;
    private boolean running;

    /**
     * Crea el controlador asociado al jugador y a la vista de juego.
     *
     * @param player jugador que recibirá los controles
     * @param view panel que se actualizará durante la partida
     */
    public Controller(Player player, JuanOdyssey view) {
        this.player = player;
        this.view = view;
    }

    /**
     * Inicia el ciclo de juego en un hilo independiente.
     */
    public void start() {
        if (running) {
            return;
        }
        running = true;
        new Thread(this, "juan-odyssey-loop").start();
    }

    /**
     * Actualiza el estado del juego hasta que la partida termina.
     */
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

    /**
     * Entrega al jugador las teclas que se presionan.
     *
     * @param e evento de teclado recibido
     */
    @Override
    public void keyPressed(KeyEvent e) {
        player.keyPressed(e);
    }

    /**
     * Entrega al jugador las teclas que se sueltan.
     *
     * @param e evento de teclado recibido
     */
    @Override
    public void keyReleased(KeyEvent e) {
        player.keyReleased(e);
    }
}
