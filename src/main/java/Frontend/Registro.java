package Frontend;

import Backend.Player;
import Controller.Controller;

import javax.swing.*;
import java.awt.*;

/**
 * Pantalla para ingresar el nombre e iniciar una partida.
 */
public class Registro extends JPanel {
    private JFrame ventana;
    private JTextField nombre = new JTextField(20);
    private JLabel error = new JLabel(" ");

    /**
     * Crea el formulario de registro del jugador.
     *
     * @param ventana ventana principal del juego
     */
    public Registro(JFrame ventana) {
        this.ventana = ventana;
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBackground(new Color(70, 40, 25));
        setBorder(BorderFactory.createEmptyBorder(250, 300, 250, 300));

        JLabel titulo = new JLabel("ESCRIBE TU NOMBRE");
        titulo.setForeground(Color.WHITE);
        titulo.setFont(new Font("Arial", Font.BOLD, 32));
        titulo.setAlignmentX(CENTER_ALIGNMENT);
        add(titulo);
        add(Box.createVerticalStrut(25));

        nombre.setMaximumSize(new Dimension(350, 40));
        nombre.setAlignmentX(CENTER_ALIGNMENT);
        add(nombre);
        add(Box.createVerticalStrut(10));

        error.setForeground(Color.PINK);
        error.setAlignmentX(CENTER_ALIGNMENT);
        add(error);
        add(Box.createVerticalStrut(20));

        JButton iniciar = new JButton("Iniciar partida");
        iniciar.setAlignmentX(CENTER_ALIGNMENT);
        iniciar.addActionListener(e -> iniciarJuego());
        add(iniciar);
        add(Box.createVerticalStrut(10));

        JButton volver = new JButton("Volver al menú");
        volver.setAlignmentX(CENTER_ALIGNMENT);
        volver.addActionListener(e -> {
            ventana.setContentPane(new Menu(ventana));
            ventana.revalidate();
        });
        add(volver);
    }

    /**
     * Valida el nombre ingresado y comienza la partida si es válido.
     */
    private void iniciarJuego() {
        String jugadorNombre = nombre.getText().trim();
        if (jugadorNombre.isEmpty()) {
            error.setText("Escribe tu nombre para continuar.");
            return;
        }

        iniciarJuego(jugadorNombre);
    }

    /**
     * Crea los componentes de una partida y comienza su ciclo de actualización.
     *
     * @param jugadorNombre nombre del jugador
     */
    private void iniciarJuego(String jugadorNombre) {
        Player jugador = new Player();
        JuanOdyssey juego = new JuanOdyssey(jugador, 1200, 900, jugadorNombre,
                ventana, () -> iniciarJuego(jugadorNombre));
        Controller control = new Controller(jugador, juego);
        juego.addKeyListener(control);
        ventana.setContentPane(juego);
        ventana.revalidate();
        SwingUtilities.invokeLater(juego::requestFocusInWindow);
        control.start();
    }
}
