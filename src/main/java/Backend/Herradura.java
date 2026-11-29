package Backend;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.geom.Path2D;

public class Herradura extends PowerUp {

    public Herradura(int x, int y) {
        super(x, y);
    }

    @Override
    public void draw(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        Path2D herradura = new Path2D.Double();
        herradura.moveTo(x + 5, y + 5);
        herradura.curveTo(x + 5, y + 25, x + 12, y + 35, x + 20, y + 35);
        herradura.curveTo(x + 28, y + 35, x + 35, y + 25, x + 35, y + 5);

        g2.setColor(new Color(190, 130, 30));
        g2.setStroke(new BasicStroke(8, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        g2.draw(herradura);
        g2.setColor(new Color(255, 215, 90));
        g2.fillOval(x + 1, y + 1, 8, 8);
        g2.fillOval(x + 31, y + 1, 8, 8);
        g2.dispose();
    }
}
