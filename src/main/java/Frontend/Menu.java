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
    private final BufferedImage logo = cargar("/Sprites/Universidad Pixelada y Acreditación Institucional.png");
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
        g.drawImage(logo, 45, 30, 330, 90, null);

        g.setFont(fuente.deriveFont(38f));
        g.setColor(Color.WHITE);
        g.drawString("JUAN", 485, 165);
        g.setFont(fuente.deriveFont(22f));
        g.setColor(Color.ORANGE);
        g.drawString("SIMULATOR", 435, 225);

        g.setColor(new Color(70, 38, 22, 190));
        g.fillRoundRect(800, 230, 350, 205, 20, 20);
        g.setFont(fuente.deriveFont(10f));
        g.setColor(Color.WHITE);
        g.drawString("INTEGRANTES", 835, 270);
        g.drawString("Andres Camilo Bravo Henrnadez", 820, 310);
        g.drawString("Maicol Estiben Tamayo", 820, 345);
        g.drawString("Samuel Colorado Ocampo", 820, 380);
        // Cambia esta materia aqui para usar el nombre de otra asignatura.
        g.drawString("Materia: Tecnicas de Programacion", 820, 415);

        g.setColor(new Color(93, 49, 26));
        g.fillRoundRect(890, 600, 250, 170, 20, 20);
        g.setColor(new Color(255, 220, 150));
        g.fillRoundRect(900, 610, 230, 150, 18, 18);
        g.setColor(new Color(55, 35, 22));
        g.setFont(fuente.deriveFont(10f));
        g.drawString("El simulador", 925, 655);
        g.drawString("del caballo", 930, 685);
        g.drawString("mas famoso:", 925, 715);
        g.setFont(fuente.deriveFont(12f));
        g.drawString("¡Juan!", 970, 745);
    }
}
