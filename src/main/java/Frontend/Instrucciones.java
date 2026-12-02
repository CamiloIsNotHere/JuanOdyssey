package Frontend;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.net.URL;

/**
 * Presenta las instrucciones del juego como una secuencia de imágenes.
 */
public class Instrucciones extends JPanel {
    private JFrame ventana;
    private String[] imagenes = {
            "/Instrucciones/image.png",
            "/Instrucciones/image (1).png",
            "/Instrucciones/image (2).png",
            "/Instrucciones/image (4).png",
            "/Instrucciones/image (5).png",
            "/Instrucciones/image (6).png",
            "/Instrucciones/image (7).png",
            "/Instrucciones/image (8).png",
            "/Instrucciones/image (9).png"
    };
    private JLabel imagen = new JLabel();
    private JButton siguiente = new JButton("Siguiente");
    private JButton anterior = new JButton("Anterior");
    private int indice;

    /**
     * Crea la pantalla de instrucciones y muestra la primera imagen.
     *
     * @param ventana ventana principal del juego
     */
    public Instrucciones(JFrame ventana) {
        this.ventana = ventana;
        setLayout(new BorderLayout(10, 10));
        setBackground(new Color(70, 40, 25));
        setBorder(BorderFactory.createEmptyBorder(15, 25, 15, 25));

        imagen.setHorizontalAlignment(SwingConstants.CENTER);
        add(imagen, BorderLayout.CENTER);

        JPanel botones = new JPanel();
        botones.setOpaque(false);
        anterior.setEnabled(false);
        anterior.addActionListener(e -> retroceder());
        botones.add(anterior);
        siguiente.addActionListener(e -> avanzar());
        botones.add(siguiente);
        add(botones, BorderLayout.SOUTH);

        mostrarImagen();
    }

    /**
     * Muestra la siguiente instrucción o regresa al menú al completar la lista.
     */
    private void avanzar() {
        if (indice == imagenes.length - 1) {
            ventana.setContentPane(new Menu(ventana));
            ventana.revalidate();
            return;
        }

        indice++;
        mostrarImagen();
        anterior.setEnabled(true);
        if (indice == imagenes.length - 1) {
            siguiente.setText("Volver al menú");
        }
    }

    private void retroceder() {
        if (indice > 0) {
            indice--;
            mostrarImagen();
            anterior.setEnabled(indice > 0);
            siguiente.setText("Siguiente");
        }
    }

    /**
     * Carga y ajusta la imagen de instrucción actual al espacio disponible.
     */
    private void mostrarImagen() {
        URL recurso = getClass().getResource(imagenes[indice]);
        if (recurso == null) {
            mostrarErrorImagen();
            return;
        }

        try {
            BufferedImage original = ImageIO.read(recurso);
            if (original == null) {
                mostrarErrorImagen();
                return;
            }
            double escala = Math.min(1100.0 / original.getWidth(), 750.0 / original.getHeight());
            int ancho = (int) (original.getWidth() * escala);
            int alto = (int) (original.getHeight() * escala);
            imagen.setIcon(new ImageIcon(original.getScaledInstance(ancho, alto, Image.SCALE_SMOOTH)));
        } catch (IOException e) {
            System.err.println("No se pudo cargar la instrucción " + imagenes[indice] + ": " + e.getMessage());
            mostrarErrorImagen();
        }
    }

    private void mostrarErrorImagen() {
        imagen.setIcon(null);
        imagen.setForeground(Color.WHITE);
        imagen.setText("No se pudo cargar esta instrucción.");
    }
}
