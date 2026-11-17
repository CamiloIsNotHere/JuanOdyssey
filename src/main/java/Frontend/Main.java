package Frontend;

import javax.swing.*;

public class Main {
    void main() {
        SwingUtilities.invokeLater(() -> {
            JFrame window = new JFrame("Juan Odyssey");
            window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            window.setResizable(false);
            JuanOdyssey game = new JuanOdyssey();
            window.add(game);
            window.pack();
            window.setLocationRelativeTo(null);
            window.setVisible(true);
            game.requestFocusInWindow();
        });
    }
}

