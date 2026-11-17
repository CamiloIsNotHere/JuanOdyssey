package Backend;

import Frontend.JuanOdyssey;
import de.gurkenlabs.input4j.InputDevice;
import de.gurkenlabs.input4j.components.DualShock4;
import de.gurkenlabs.input4j.components.XInput;
import de.gurkenlabs.input4j.components.Button;

import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;



public class Player implements KeyListener {
    private final JuanOdyssey juanOdyssey;

    private int X = 100;
    private int Y = 100;
    private int velocidad = 5;
    private int hitbox = 60;
    private boolean leftPressed;
    private boolean rightPressed;


    private InputDevice device;

    public Player(JuanOdyssey juanOdyssey) {
        this.juanOdyssey = juanOdyssey;
    }

    @Override
    public void keyTyped(KeyEvent e) {
    }

    public void moverJugador() {

        if (leftPressed) {
            X -= velocidad;
        }
        if (rightPressed) {
            X += velocidad;
        }

        if (X < 0) {
            X = 0;
        }

        if (X > juanOdyssey.anchoPantalla - hitbox) {
            X = juanOdyssey.anchoPantalla - hitbox;
        }
    }

    @Override
    public void keyPressed(KeyEvent e) {
        //Movimiento por joystick
        device.onButtonPressed(XInput.A, () -> {
            System.out.println("Se presiono A");
        });
        device.onButtonPressed(DualShock4.CIRCLE, () -> {
            System.out.println("Se presiono A");
        });
        device.onButtonPressed(Button.BUTTON_0, () -> {
            System.out.println("Se presiono A");
        });

        if (e.getKeyCode() == KeyEvent.VK_A || e.getKeyCode() == KeyEvent.VK_LEFT) {
            leftPressed = true;
        }
        if (e.getKeyCode() == KeyEvent.VK_D || e.getKeyCode() == KeyEvent.VK_RIGHT) {
            rightPressed = true;
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_A || e.getKeyCode() == KeyEvent.VK_LEFT) {
            leftPressed = false;
        }
        if (e.getKeyCode() == KeyEvent.VK_D || e.getKeyCode() == KeyEvent.VK_RIGHT) {
            rightPressed = false;
        }
    }

    public void draw(Graphics g) {
        g.setColor(Color.WHITE);
        g.fillRect(X, Y, hitbox, hitbox);
    }

}
