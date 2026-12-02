package Frontend;

import Backend.Enemigo;
import Backend.Objeto;
import Backend.Player;
import Backend.Ranking;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

/**
 * Panel principal de la partida: dibuja el juego y actualiza sus elementos.
 */
public class JuanOdyssey extends JPanel {
    private static int MAX_ENEMIGOS = 12;

    //Dimesiones Pantalla
    private int anchoPantalla;
    private int altoPantalla;

    //Instanciar al jugador
    private Player player;
    private List<Enemigo> enemigos = new ArrayList<>();
    private List<Objeto> objetos = new ArrayList<>();
    private UI ui;
    private BufferedImage fondo;
    private JFrame ventana;
    private Runnable reiniciarJuego;
    private int ultimoEnemigo;
    private int ultimoObjeto;
    private volatile int tiempoDecimas;
    private Timer temporizador;
    private String nombre;
    private int puntos;
    private boolean guardado;
    private int movimientoFondo;

    /**
     * Crea una partida con el jugador, sus dimensiones y acciones de navegación.
     *
     * @param player jugador de la partida
     * @param anchoPantalla ancho del área de juego
     * @param altoPantalla alto del área de juego
     * @param nombre nombre del jugador
     * @param ventana ventana principal
     * @param reiniciarJuego acción para iniciar otra partida
     */
    public JuanOdyssey(Player player, int anchoPantalla, int altoPantalla, String nombre,
                       JFrame ventana, Runnable reiniciarJuego) {
        this.player = player;
        this.nombre = nombre;
        this.ventana = ventana;
        this.reiniciarJuego = reiniciarJuego;
        this.anchoPantalla = anchoPantalla;
        this.altoPantalla = altoPantalla;
        setPreferredSize(new Dimension(anchoPantalla, altoPantalla));
        setBackground(Color.black);
        setFocusable(true);
        AudioManager.reproducirMusica(AudioManager.MUSICA_JUEGO);
        cargarFondo();
        ui = new UI(player);
        temporizador = new Timer(100, e -> {
            tiempoDecimas++;
            player.actualizarTemporizador();
            repaint();
        });
        temporizador.start();
    }

    /**
     * Actualiza la posición del fondo según el movimiento del jugador.
     */
    public void moverFondo() {
        movimientoFondo = Math.floorMod(
                movimientoFondo + player.moverFondo(getAumentoVelocidad()), anchoPantalla);
    }

    /**
     * Genera y mueve enemigos, eliminando los que ya no están activos.
     */
    public void moverEnemigos() {
        int nivel = getAumentoVelocidad();
        int intervaloEnemigos = Math.max(12, 20 - nivel * 8 / 5);
        if (tiempoDecimas - ultimoEnemigo >= intervaloEnemigos) {
            int cantidadEnemigos = Math.min(1 + nivel, 4);
            for (int i = 0; i < cantidadEnemigos && enemigos.size() < MAX_ENEMIGOS; i++) {
                int carril = (int) (Math.random() * Player.getCantidadCarriles());
                int y = Player.getCentroCarril(carril) - 45;
                enemigos.add(new Enemigo(anchoPantalla, y, 5));
            }
            ultimoEnemigo = tiempoDecimas;
        }
        for (int i = enemigos.size() - 1; i >= 0; i--) {
            int vidasAntes = player.getVidas();
            boolean activo = enemigos.get(i).mover(player, nivel);
            if (player.getVidas() < vidasAntes) {
                AudioManager.reproducirEfecto(AudioManager.EFECTO_COLISION);
            }
            if (!activo) {
                enemigos.remove(i);
            }
        }
    }

    /**
     * Genera y mueve objetos, aplicando puntos al recogerlos.
     */
    public void moverObjetos() {
        int nivel = getAumentoVelocidad();
        if (tiempoDecimas - ultimoObjeto >= 250) {
            int carril = (int) (Math.random() * Player.getCantidadCarriles());
            int y = Player.getCentroCarril(carril) - 20;
            int tipo = (int) (Math.random() * 3);
            objetos.add(new Objeto(anchoPantalla, y, tipo));
            ultimoObjeto = tiempoDecimas;
        }

        for (int i = objetos.size() - 1; i >= 0; i--) {
            int resultado = objetos.get(i).mover(player, nivel);
            if (resultado != 0) {
                if (resultado == 1) puntos += 100;
                if (resultado == 2) puntos += 50;
                if (resultado == 3) puntos += 25;
                objetos.remove(i);
            }
        }
    }

    /**
     * Calcula el aumento de velocidad según el tiempo transcurrido.
     *
     * @return nivel de velocidad actual, limitado a cinco incrementos
     */
    private int getAumentoVelocidad() {
        return Math.min(tiempoDecimas / 200, 5);
    }

    /**
     * Guarda el resultado y cambia a la pantalla de fin de partida.
     */
    public void mostrarGameOver() {
        if (!guardado) {
            temporizador.stop();
            long segundos = tiempoDecimas / 10;
            puntos += (int) (segundos / 30) * 10;
            guardado = true;
            AudioManager.detenerMusica();
            AudioManager.reproducirEfecto(AudioManager.EFECTO_GAME_OVER);
            SwingUtilities.invokeLater(() -> {
                String error = "";
                try {
                    Ranking.guardar(nombre, puntos, segundos);
                } catch (IllegalStateException e) {
                    error = e.getMessage();
                }
                ventana.setContentPane(new GameOver(nombre, puntos, segundos, error,
                        () -> {
                            ventana.setContentPane(new Menu(ventana));
                            ventana.revalidate();
                        },
                        reiniciarJuego));
                ventana.revalidate();
            });
        }
    }

    /**
     * Carga la imagen de fondo de la partida.
     */
    private void cargarFondo() {
        URL recurso = getClass().getResource("/Sprites/Fondo.png");
        if (recurso == null) {
            System.err.println("No se encontro el fondo de la partida.");
            return;
        }
        try {
            fondo = ImageIO.read(recurso);
        } catch (IOException e) {
            System.err.println("No se pudo cargar el fondo de la partida: " + e.getMessage());
        }
    }

    /**
     * Dibuja el fondo, la interfaz, los objetos y el jugador.
     *
     * @param g contexto gráfico proporcionado por Swing
     */
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        //Fondo
        int desplazamientoFondo = movimientoFondo;
        g.drawImage(fondo, desplazamientoFondo - anchoPantalla, 0, anchoPantalla, altoPantalla, null);
        g.drawImage(fondo, desplazamientoFondo, 0, anchoPantalla, altoPantalla, null);

        //Interfaz fija en pantalla
        ui.draw(g, puntos, tiempoDecimas / 10);


        for (Enemigo enemigo : enemigos) {
            enemigo.draw(g);
        }
        for (Objeto objeto : objetos) {
            objeto.draw(g);
        }
        //Jugador
        player.draw(g);

    }
}
