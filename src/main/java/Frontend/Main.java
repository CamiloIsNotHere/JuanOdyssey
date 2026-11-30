package Frontend;

import javax.swing.*;

public class Main {
    void main() {
        SwingUtilities.invokeLater(() -> {
            JFrame ventana = new JFrame("Juan Odyssey");
            ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            ventana.setResizable(false);

            ventana.setContentPane(new Menu(ventana));
            ventana.pack();
            ventana.setLocationRelativeTo(null);
            ventana.setVisible(true);
        });
    }
}
