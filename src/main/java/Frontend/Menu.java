package Frontend;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;

/**
 * Menú principal del juego y pantalla de acceso a sus opciones.
 */
public class Menu extends JPanel {
    private BufferedImage fondo = cargar("/Sprites/Fondo.png");
    private BufferedImage caballo = cargar("/Sprites/Juan/Corriendo/run1.png");
    private BufferedImage logoUniversidad = cargar("/Sprites/Universidad Pixelada y Acreditación Institucional.png");
    private BufferedImage logoJuego = cargar("/Logo.png");
    private BufferedImage integrantes = cargar("/IntegrantesTDP.png");
    private BufferedImage cartelMenu = cargar("/CartelMenu.png");
    private Font fuente;

    /**
     * Crea el menú principal y sus botones de navegación.
     *
     * @param ventana ventana principal del juego
     */
    public Menu(JFrame ventana) {
        AudioManager.reproducirMusica(AudioManager.MUSICA_MENU);
        fuente = cargarFuente();
        setLayout(null);
        setPreferredSize(new Dimension(1200, 900));

        add(crearBoton("INICIAR", 330,
                () -> mostrar(ventana, new Registro(ventana))));
        add(crearBoton("INSTRUCCIONES", 400,
                () -> mostrar(ventana, new Instrucciones(ventana))));
        add(crearBoton("RANKING", 470,
                () -> mostrar(ventana, new RankingVista(ventana))));
        add(crearBoton("SALIR", 540, () -> {
            AudioManager.detenerMusica();
            SwingUtilities.getWindowAncestor(this).dispose();
        }));
    }

    /**
     * Reemplaza el contenido de la ventana por otra pantalla.
     *
     * @param ventana ventana que se actualizará
     * @param pantalla panel que se mostrará
     */
    private void mostrar(JFrame ventana, JPanel pantalla) {
        ventana.setContentPane(pantalla);
        ventana.revalidate();
    }

    /**
     * Crea un botón del menú con su posición y acción.
     *
     * @param texto texto que se mostrará en el botón
     * @param y posición vertical del botón
     * @param accion tarea que se ejecutará al pulsarlo
     * @return botón configurado
     */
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

    /**
     * Carga la fuente usada por los botones del menú.
     *
     * @return fuente del menú
     * @throws IllegalStateException si la fuente no se encuentra o no puede leerse
     */
    private Font cargarFuente() {
        try (InputStream archivo = getClass().getResourceAsStream("/UI/PressStart2P-Regular.ttf")) {
            if (archivo == null) {
                System.err.println("No se encontro la fuente del menú; se usará Arial.");
                return new Font("Arial", Font.PLAIN, 13);
            }
            return Font.createFont(Font.TRUETYPE_FONT, archivo);
        } catch (IOException | FontFormatException e) {
            System.err.println("No se pudo cargar la fuente del menú: " + e.getMessage());
            return new Font("Arial", Font.PLAIN, 13);
        }
    }

    /**
     * Carga una imagen de los recursos del juego.
     *
     * @param ruta ruta de la imagen dentro del classpath
     * @return imagen cargada
     * @throws IllegalStateException si la imagen no se encuentra o no puede leerse
     */
    private BufferedImage cargar(String ruta) {
        URL imagen = getClass().getResource(ruta);
        if (imagen == null) {
            System.err.println("No se encontro la imagen del menú: " + ruta);
            return null;
        }
        try {
            return ImageIO.read(imagen);
        } catch (IOException e) {
            System.err.println("No se pudo cargar la imagen " + ruta + ": " + e.getMessage());
            return null;
        }
    }

    /**
     * Dibuja el fondo, los logotipos y las imágenes del menú.
     *
     * @param g contexto gráfico proporcionado por Swing
     */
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
