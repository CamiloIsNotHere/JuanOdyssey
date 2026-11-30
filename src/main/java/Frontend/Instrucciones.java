package Frontend;

import javax.swing.*;
import java.awt.*;

public class Instrucciones extends JPanel {
    public Instrucciones(JFrame ventana) {
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBackground(new Color(70, 40, 25));
        setBorder(BorderFactory.createEmptyBorder(150, 220, 150, 220));

        JLabel titulo = new JLabel("INSTRUCCIONES");
        titulo.setForeground(Color.WHITE);
        titulo.setFont(new Font("Arial", Font.BOLD, 36));
        titulo.setAlignmentX(CENTER_ALIGNMENT);
        add(titulo);
        add(Box.createVerticalStrut(40));

        JTextArea texto = new JTextArea(
                "A/D o flechas izquierda/derecha: mueve el fondo.\n" +
                "W/S o flechas arriba/abajo: cambia de carril.\n\n" +
                "Murciélago: quita una vida al chocar con Juan.\n" +
                "Moneda: suma 100 puntos.\n" +
                "Herradura: protege durante 5 segundos y suma 50 puntos.\n" +
                "Corazón: recupera una vida y suma 25 puntos.\n" +
                "Sobrevive para recibir 10 puntos cada 30 segundos.");
        texto.setEditable(false);
        texto.setLineWrap(true);
        texto.setWrapStyleWord(true);
        texto.setOpaque(false);
        texto.setForeground(Color.WHITE);
        texto.setFont(new Font("Arial", Font.PLAIN, 22));
        texto.setAlignmentX(CENTER_ALIGNMENT);
        add(texto);
        add(Box.createVerticalStrut(35));

        JButton volver = new JButton("Volver al menú");
        volver.setAlignmentX(CENTER_ALIGNMENT);
        volver.addActionListener(e -> {
            ventana.setContentPane(new Menu(ventana));
            ventana.revalidate();
        });
        add(volver);
    }
}
