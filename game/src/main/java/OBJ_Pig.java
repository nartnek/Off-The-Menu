import java.io.IOException;

import javax.imageio.ImageIO;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;

//import GamePanel;
//import SoundEffects;

/**
 * Pigs that the main character has to rescue
 * @author nimarad
 * @author Ken Tran
 */
public class OBJ_Pig extends SuperObject {
    private static java.awt.image.BufferedImage pigImage;
    private static boolean imageLoaded = false;

    SoundEffects sound;
    private int score;
    private boolean active;

    /**
     * Creates a new key object and loads it sprite.
     * Also links sound singleton to this object.
     */
    public OBJ_Pig() {
        collision = true;   // player should be able to step on it
        score = 50;
        active = true;

        name = "Pig";
        if (!imageLoaded) {
            try {
                pigImage = ImageIO.read(getClass().getResourceAsStream("/object/object_pig_rescue.png"));
            } catch (IOException e) {
                e.printStackTrace();
            }
            imageLoaded = true;
        }
        image = pigImage;


        sound = SoundEffects.getInstance();
    }

    /**
     * Creates a pigNPC at a specific world position.
     *
     * @param worldX x position in world coordinates
     * @param worldY y position in world coordinates
     */
    public OBJ_Pig(int worldX, int worldY) {
        this();
        this.worldX = worldX;
        this.worldY = worldY;
    }
    public void pickUp(PlayerPig player){
        //pick up a pig please

        // if reached goal don't pick it up
        if(!player.hasMetRescueGoal()){
            player.rescuePig();
        }
        player.addScore(50);

        //remove the pig from map
        this.remove();
    }
    public void update(GamePanel gp) {
        gp.player.addScore(score);
        sound.play(0); //plays pickup.wav
        remove();
    }
    public void remove(){
        worldX = -9999;
        worldY = -9999;
        image = null;
    }

    @Override
    public void draw(Graphics2D g2, GamePanel gp) {
        int drawX = worldX * GamePanel.TILE_SIZE;
        int drawY = worldY * GamePanel.TILE_SIZE;
        g2.drawImage(image, drawX, drawY, GamePanel.TILE_SIZE * 2, GamePanel.TILE_SIZE * 2, null);
    }}