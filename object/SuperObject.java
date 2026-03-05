package object;

import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;

public abstract class SuperObject {
    public BufferedImage image;
	public String name;
	public boolean collision = false;
	public int worldX, worldY;
	public Rectangle hitbox = new Rectangle(0,0,48,48); 
	//set object hitbox
	public int hitboxDefaultX = 0;
	public int hitboxDefaultY = 0;
	public int index;
	
    
}
