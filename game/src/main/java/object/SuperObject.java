package object;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;

import core.GamePanel;

/**
 * Abstract class for game objects that contains the objects properties.
 * Data stored in this object are used by other objects.
 *
 * @author Ken Tran
 */
public abstract class SuperObject {

    public BufferedImage image;
    public String name;
    public boolean collision = false;
    public int worldX, worldY;
//    public Rectangle hitbox = new Rectangle(0,0,48,48);
    //set object hitbox
    public int hitboxDefaultX = 0;
    public int hitboxDefaultY = 0;
    public int index;

    /**
     * Determines the location of the object on the map.
     *
     * @param g2 the main graphics object used to draw object sprites onto the screen
     * @param gp GramePanel object that is used to run the game
     */
    public void draw(Graphics2D g2, GamePanel gp)
    {
        int drawX = worldX * GamePanel.TILE_SIZE;
        int drawY = worldY * GamePanel.TILE_SIZE;

        g2.drawImage(image, drawX, drawY, GamePanel.TILE_SIZE, GamePanel.TILE_SIZE, null);
    }

    /**
     * Implemented by different objects for different features.
     *
     * @param gp GamePanel object that is used to run the game
     */
    public void update(GamePanel gp) {
    }
    public int getX(){
        return worldX;
    }
    public int getY(){
        return worldY;
    }
}