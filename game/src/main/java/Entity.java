import java.awt.image.BufferedImage;
import java.awt.Rectangle;
/**
 *  Represents the base type for all objects that exist on the map and have a position.
 *  @author Joshua Tan
 *  @version 1.0
 */

public abstract class Entity {
    protected Position pos;
    public BufferedImage up1, up2, u3, down1, down2, down3, left1, left2, left3, right1, right2, right3;
    public String direction;

    protected int spriteCounter = 0;
    protected int spriteNum = 1;

    public Rectangle hitbox;
    public int hitboxDefaultX, hitboxDefaultY;
    public boolean collisionOn;

    protected Entity(Position startPos) {
        if (startPos == null) {
            throw new IllegalArgumentException("startPos cannot be null");
        }
        this.pos = startPos;
    }

    public Position getPos() {
        return pos;
    }

    protected void setPos(Position newPos) {
        if (newPos == null) {
            throw new IllegalArgumentException("newPos cannot be null");
        }
        this.pos = newPos;
    }
}