package Frontend;

import Backend.Ranking;

import javax.swing.*;
import java.awt.*;
import java.util.List;

/**
 * Muestra las tres mejores puntuaciones guardadas y un botón para volver.
 */
public class RankingVista extends JPanel {
    /**
     * Construye la pantalla de ranking.
     *
     * @param ventana ventana principal del juego
     */
    public RankingVista(JFrame ventana) {
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBackground(new Color(70, 40, 25));
        setBorder(BorderFactory.createEmptyBorder(200, 300, 200, 300));

        JLabel titulo = new JLabel("RANKING TOP 3");
        titulo.setForeground(Color.WHITE);
        titulo.setFont(new Font("Arial", Font.BOLD, 36));
        titulo.setAlignmentX(CENTER_ALIGNMENT);
        add(titulo);
        add(Box.createVerticalStrut(25));

        try {
            List<String> mejores = Ranking.mejores();
            if (mejores.isEmpty()) {
                JLabel sinPartidas = new JLabel("Aún no hay partidas. ¡Juega una para aparecer aquí!");
                sinPartidas.setForeground(Color.WHITE);
                sinPartidas.setFont(new Font("Arial", Font.PLAIN, 18));
                sinPartidas.setAlignmentX(CENTER_ALIGNMENT);
                add(sinPartidas);
            }
            int lugar = 1;
            for (String linea : mejores) {
                String[] partida = linea.split(";");
                JLabel fila = new JLabel(lugar++ + ". " + partida[0] + " - " + partida[1] + " puntos");
                fila.setForeground(Color.WHITE);
                fila.setFont(new Font("Arial", Font.PLAIN, 22));
                fila.setAlignmentX(CENTER_ALIGNMENT);
                add(fila);
            }
        } catch (IllegalStateException e) {
            JLabel error = new JLabel("No se pudo leer el ranking.");
            error.setForeground(Color.PINK);
            error.setAlignmentX(CENTER_ALIGNMENT);
            add(error);
        }

        add(Box.createVerticalStrut(25));
        JButton volver = new JButton("Volver al menú");
        volver.setAlignmentX(CENTER_ALIGNMENT);
        volver.addActionListener(e -> {
            ventana.setContentPane(new Menu(ventana));
            ventana.revalidate();
        });
        add(volver);
    }
}
