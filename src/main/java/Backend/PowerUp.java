package Backend;

import java.awt.Graphics;

public abstract class PowerUp {
    protected final int x;
    protected final int y;
    protected boolean collisionOn;

    protected PowerUp(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public void activar() {
        collisionOn = true;
    }

    public abstract void draw(Graphics g);
}
