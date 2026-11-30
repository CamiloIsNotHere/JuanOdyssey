package Frontend;

import Backend.Player;
import Backend.Enemigo;
import Backend.Objeto;
import Backend.Ranking;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class JuanOdyssey extends JPanel {
    //Dimesiones Pantalla
    public int anchoPantalla = 1200;
    public int altoPantalla = 900;

    //Instanciar al jugador
    private final Player player;
    private final List<Enemigo> enemigos = new ArrayList<>();
    private final List<Objeto> objetos = new ArrayList<>();
    private UI ui;
    private BufferedImage fondo;
    private final JFrame ventana;
    private final Runnable reiniciarJuego;
    private long ultimoEnemigo = System.currentTimeMillis();
    private long ultimoObjeto = System.currentTimeMillis();
    private final long inicio = System.currentTimeMillis();
    private final String nombre;
    private int puntos;
    private boolean guardado;
    private int movimientoFondo;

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
        GetBackground();
        ui = new UI(player);
    }

    public void moverFondo() {
        movimientoFondo = Math.floorMod(
                movimientoFondo + player.moverFondo(getAumentoVelocidad()), anchoPantalla);
    }

    public void moverEnemigos() {
        if (System.currentTimeMillis() - ultimoEnemigo > 2000) {
            int[] carriles = {280, 390, 520, 650};
            int y = carriles[(int) (Math.random() * carriles.length)];
            enemigos.add(new Enemigo(anchoPantalla, y, 5));
            ultimoEnemigo = System.currentTimeMillis();
        }
        enemigos.removeIf(enemigo -> !enemigo.mover(player, getAumentoVelocidad()));
    }

    public void moverObjetos() {
        if (System.currentTimeMillis() - ultimoObjeto > 2500) {
            int[] carriles = {player.getY(), 390, 520, 650};
            int y = carriles[(int) (Math.random() * carriles.length)];
            int tipo = (int) (Math.random() * 3);
            objetos.add(new Objeto(anchoPantalla, y, tipo));
            ultimoObjeto = System.currentTimeMillis();
        }

        for (int i = objetos.size() - 1; i >= 0; i--) {
            int resultado = objetos.get(i).mover(player, getAumentoVelocidad());
            if (resultado != 0) {
                if (resultado == 1) puntos += 100;
                if (resultado == 2) puntos += 50;
                if (resultado == 3) puntos += 25;
                objetos.remove(i);
            }
        }
    }

    private int getAumentoVelocidad() {
        long segundos = (System.currentTimeMillis() - inicio) / 1000;
        return (int) (segundos / 25) * 7;
    }

    public void mostrarGameOver() {
        if (!guardado) {
            long segundos = (System.currentTimeMillis() - inicio) / 1000;
            puntos += calcularBono(segundos / 30);
            guardado = true;
            long tiempo = segundos;
            SwingUtilities.invokeLater(() -> {
                String error = "";
                try {
                    Ranking.guardar(nombre, puntos, tiempo);
                } catch (IllegalStateException e) {
                    error = e.getMessage();
                }
                ventana.setContentPane(new GameOver(nombre, puntos, tiempo, error,
                        () -> {
                            ventana.setContentPane(new Menu(ventana));
                            ventana.revalidate();
                        },
                        reiniciarJuego));
                ventana.revalidate();
            });
        }
    }

    private int calcularBono(long intervalos) {
        if (intervalos == 0) return 0;
        return 10 + calcularBono(intervalos - 1);
    }

    public void GetBackground(){
        try {
            fondo = ImageIO.read(getClass().getResource("/Sprites/Fondo.png"));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        //Fondo
        int desplazamientoFondo = movimientoFondo;
        g.drawImage(fondo, desplazamientoFondo - anchoPantalla, 0, anchoPantalla, altoPantalla, null);
        g.drawImage(fondo, desplazamientoFondo, 0, anchoPantalla, altoPantalla, null);

        //Interfaz fija en pantalla
        ui.draw(g, puntos);


        g.setColor(Color.white);
        g.setFont(new Font("Arial", Font.BOLD, 20));
        g.drawString("Puntos: ", 190, 30);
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
