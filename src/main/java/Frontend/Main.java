package Frontend;

import Backend.Player;
import Controller.Controller;

import javax.swing.*;

public class Main {
    void main() {
        SwingUtilities.invokeLater(() -> {
            int anchoPantalla = 1200;
            int altoPantalla = 900;
            Player player = new Player(anchoPantalla);
            JuanOdyssey game = new JuanOdyssey(player, anchoPantalla, altoPantalla);
            Controller controller = new Controller(player, game);
            game.addKeyListener(controller);

            JFrame window = new JFrame("Juan Odyssey");
            window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            window.setResizable(false);
            window.add(game);
            window.pack();
            window.setLocationRelativeTo(null);
            window.setVisible(true);
            game.requestFocusInWindow();
            controller.start();
        });
    }
}
