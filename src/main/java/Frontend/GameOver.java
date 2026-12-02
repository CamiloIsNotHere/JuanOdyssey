package Frontend;

import Backend.Ranking;

import javax.swing.*;
import java.awt.*;
import java.util.List;

/**
 * Pantalla de fin de partida con el resultado, el ranking y las opciones de navegación.
 */
public class GameOver extends JPanel {
    /**
     * Construye la pantalla de fin de una partida.
     *
     * @param nombre nombre del jugador
     * @param puntos puntuación obtenida
     * @param segundos duración de la partida
     * @param errorGuardar mensaje del error al guardar, o texto vacío si no hubo error
     * @param menu acción para volver al menú
     * @param reiniciar acción para comenzar otra partida
     */
    public GameOver(String nombre, int puntos, long segundos, String errorGuardar,
                    Runnable menu, Runnable reiniciar) {
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBackground(new Color(45, 28, 22));
        setBorder(BorderFactory.createEmptyBorder(110, 250, 90, 250));

        JLabel titulo = new JLabel("GAME OVER");
        titulo.setForeground(Color.WHITE);
        titulo.setFont(new Font("Arial", Font.BOLD, 54));
        titulo.setAlignmentX(CENTER_ALIGNMENT);
        add(titulo);
        add(Box.createVerticalStrut(20));

        JLabel resultado = new JLabel(nombre + " | " + puntos + " puntos | " + segundos + " segundos");
        resultado.setForeground(Color.WHITE);
        resultado.setFont(new Font("Arial", Font.BOLD, 20));
        resultado.setAlignmentX(CENTER_ALIGNMENT);
        add(resultado);
        add(Box.createVerticalStrut(35));

        if (!errorGuardar.isEmpty()) {
            JLabel error = new JLabel(errorGuardar);
            error.setForeground(Color.PINK);
            error.setAlignmentX(CENTER_ALIGNMENT);
            add(error);
            add(Box.createVerticalStrut(10));
        }

        JLabel top = new JLabel("RANKING TOP 3");
        top.setForeground(Color.ORANGE);
        top.setFont(new Font("Arial", Font.BOLD, 24));
        top.setAlignmentX(CENTER_ALIGNMENT);
        add(top);
        add(Box.createVerticalStrut(15));

        try {
            List<String> mejores = Ranking.mejores();
            if (mejores.isEmpty()) {
                JLabel sinPartidas = new JLabel("Aún no hay partidas registradas.");
                sinPartidas.setForeground(Color.WHITE);
                sinPartidas.setFont(new Font("Arial", Font.PLAIN, 18));
                sinPartidas.setAlignmentX(CENTER_ALIGNMENT);
                add(sinPartidas);
            }
            for (int i = 0; i < mejores.size(); i++) {
                String[] partida = mejores.get(i).split(";");
                JLabel fila = new JLabel((i + 1) + ". " + partida[0] + " - " + partida[1] + " puntos");
                fila.setForeground(Color.WHITE);
                fila.setFont(new Font("Arial", Font.PLAIN, 20));
                fila.setAlignmentX(CENTER_ALIGNMENT);
                add(fila);
            }
        } catch (IllegalStateException e) {
            JLabel error = new JLabel("No se pudo leer el ranking.");
            error.setForeground(Color.PINK);
            error.setAlignmentX(CENTER_ALIGNMENT);
            add(error);
        }

        add(Box.createVerticalStrut(30));
        JButton volver = new JButton("Volver al inicio");
        volver.setAlignmentX(CENTER_ALIGNMENT);
        volver.addActionListener(e -> menu.run());
        add(volver);

        JButton jugarOtraVez = new JButton("Jugar otra vez");
        jugarOtraVez.setAlignmentX(CENTER_ALIGNMENT);
        jugarOtraVez.addActionListener(e -> reiniciar.run());
        add(Box.createVerticalStrut(10));
        add(jugarOtraVez);
    }
}
