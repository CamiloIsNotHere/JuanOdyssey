package Frontend;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.net.URL;

public class Instrucciones extends JPanel {
    private final JFrame ventana;
    private final String[] imagenes = {
            "/Instrucciones/image (1).png",
            "/Instrucciones/image (2).png",
            "/Instrucciones/image.png",
            "/Instrucciones/image (4).png",
            "/Instrucciones/image (5).png",
            "/Instrucciones/image (6).png",
            "/Instrucciones/image (7).png",
            "/Instrucciones/image (8).png",
            "/Instrucciones/image (9).png"
    };
    private final JLabel imagen = new JLabel();
    private final JButton siguiente = new JButton("Siguiente");
    private int indice;

    public Instrucciones(JFrame ventana) {
        this.ventana = ventana;
        setLayout(new BorderLayout(10, 10));
        setBackground(new Color(70, 40, 25));
        setBorder(BorderFactory.createEmptyBorder(15, 25, 15, 25));

        imagen.setHorizontalAlignment(SwingConstants.CENTER);
        add(imagen, BorderLayout.CENTER);

        JPanel botones = new JPanel();
        botones.setOpaque(false);
        siguiente.addActionListener(e -> avanzar());
        botones.add(siguiente);
        add(botones, BorderLayout.SOUTH);

        mostrarImagen();
    }

    private void avanzar() {
        if (indice == imagenes.length - 1) {
            ventana.setContentPane(new Menu(ventana));
            ventana.revalidate();
            return;
        }

        indice++;
        mostrarImagen();
        if (indice == imagenes.length - 1) {
            siguiente.setText("Volver al menú");
        }
    }

    private void mostrarImagen() {
        URL recurso = getClass().getResource(imagenes[indice]);
        if (recurso == null) {
            throw new IllegalStateException("No se encontró la imagen: " + imagenes[indice]);
        }

        try {
            BufferedImage original = ImageIO.read(recurso);
            double escala = Math.min(1100.0 / original.getWidth(), 750.0 / original.getHeight());
            int ancho = (int) (original.getWidth() * escala);
            int alto = (int) (original.getHeight() * escala);
            imagen.setIcon(new ImageIcon(original.getScaledInstance(ancho, alto, Image.SCALE_SMOOTH)));
        } catch (IOException e) {
            throw new IllegalStateException("No se pudo cargar la imagen: " + imagenes[indice], e);
        }
    }
}
