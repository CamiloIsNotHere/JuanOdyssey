package Backend;

import java.awt.image.BufferedImage;

public abstract class Entity {

    public int X;
    public int Y;
    public int velocipede;

    public int hitbox;

    public BufferedImage image1;
    public String direction;

    public Boolean collisionOn=false;
}
