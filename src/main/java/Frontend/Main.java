package Frontend;

import javax.swing.*;

/**
 * Punto de entrada de la aplicación Juan Odyssey.
 */
public class Main {
    /**
     * Crea y muestra la ventana principal del juego.
     *
     * @param args argumentos de línea de comandos
     */
    public static void main(String[] args) {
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
