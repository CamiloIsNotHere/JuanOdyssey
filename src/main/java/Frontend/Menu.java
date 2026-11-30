package Frontend;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;

public class Menu extends JPanel {
    private final BufferedImage fondo = cargar("/Sprites/Fondo.png");
    private final BufferedImage caballo = cargar("/Sprites/Juan/Corriendo/run1.png");
    private final BufferedImage logoUniversidad = cargar("/Sprites/Universidad Pixelada y Acreditación Institucional.png");
    private final BufferedImage logoJuego = cargar("/Logo.png");
    private final BufferedImage integrantes = cargar("/IntegrantesTDP.png");
    private final BufferedImage cartelMenu = cargar("/CartelMenu.png");
    private final Font fuente;

    public Menu(JFrame ventana) {
        fuente = cargarFuente();
        setLayout(null);
        setPreferredSize(new Dimension(1200, 900));

        add(crearBoton("INICIAR", 330,
                () -> mostrar(ventana, new Registro(ventana))));
        add(crearBoton("INSTRUCCIONES", 400,
                () -> mostrar(ventana, new Instrucciones(ventana))));
        add(crearBoton("RANKING", 470,
                () -> mostrar(ventana, new RankingVista(ventana))));
        add(crearBoton("SALIR", 540, () ->
                SwingUtilities.getWindowAncestor(this).dispose()));
    }

    private void mostrar(JFrame ventana, JPanel pantalla) {
        ventana.setContentPane(pantalla);
        ventana.revalidate();
    }

    private JButton crearBoton(String texto, int y, Runnable accion) {
        JButton boton = new JButton(texto);
        boton.setBounds(420, y, 360, 58);
        boton.setFont(fuente.deriveFont(13f));
        boton.setForeground(new Color(255, 246, 224));
        boton.setBackground(new Color(105, 50, 25));
        boton.setFocusPainted(false);
        boton.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(255, 205, 120), 3),
                BorderFactory.createEmptyBorder(8, 15, 8, 15)));
        boton.addActionListener(evento -> accion.run());
        return boton;
    }

    private Font cargarFuente() {
        try (InputStream archivo = getClass().getResourceAsStream("/UI/PressStart2P-Regular.ttf")) {
            if (archivo == null) {
                throw new IllegalStateException("No se encontro la fuente.");
            }
            return Font.createFont(Font.TRUETYPE_FONT, archivo);
        } catch (IOException | FontFormatException e) {
            throw new IllegalStateException("No se pudo cargar la fuente.", e);
        }
    }

    private BufferedImage cargar(String ruta) {
        URL imagen = getClass().getResource(ruta);
        if (imagen == null) {
            throw new IllegalStateException("No se encontro: " + ruta);
        }
        try {
            return ImageIO.read(imagen);
        } catch (IOException e) {
            throw new IllegalStateException("No se pudo cargar: " + ruta, e);
        }
    }

    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.drawImage(fondo, 0, 0, getWidth(), getHeight(), null);
        g.drawImage(caballo, 25, 455, 400, 280, null);
        g.drawImage(logoUniversidad, 45, 30, 330, 100, null);
        g.drawImage(logoJuego, 420, 25, 360, 201, null);

        g.drawImage(integrantes, 800, 230, 350, 205, null);
        g.drawImage(cartelMenu, 890, 600, 250, 170, null);
    }
}
