package Backend;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.geom.Path2D;

public class Corazon extends PowerUp {

    public Corazon(int x, int y) {
        super(x, y);
    }

    @Override
    public void draw(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        Path2D corazon = new Path2D.Double();
        corazon.moveTo(x + 20, y + 36);
        corazon.curveTo(x + 2, y + 23, x + 1, y + 14, x + 7, y + 8);
        corazon.curveTo(x + 13, y + 2, x + 19, y + 8, x + 20, y + 13);
        corazon.curveTo(x + 24, y + 3, x + 34, y + 4, x + 38, y + 12);
        corazon.curveTo(x + 43, y + 22, x + 30, y + 32, x + 20, y + 36);
        corazon.closePath();

        g2.setColor(new Color(220, 35, 55));
        g2.fill(corazon);
        g2.dispose();
    }
}
