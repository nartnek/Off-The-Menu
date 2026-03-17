import java.io.IOException;

import javax.imageio.ImageIO;

import java.util.Random;

//import GamePanel;
//import GameState;
//import SoundEffects;

/**
 * Wheat object that player collects to earn points
 * Respawns in a different location after a certain amount of time
 *
 * @author KenTran
 */
public class OBJ_Wheat extends SuperObject {
    SoundEffects sound;
    int remainingTicks;
    Random randGen = new Random();
    double expireTime;

    /**
     * Creates a new wheat object and loads its sprite.
     * Links Sound singleton to this class;
     */
    public OBJ_Wheat() {
        name = "Wheat";
        remainingTicks = 300;
        try {
            image = ImageIO.read(getClass().getResourceAsStream("/objects/wheat.png"));

        }catch(IOException e) {
            e.printStackTrace();
        }
//        collision = true;

        sound = SoundEffects.getInstance();

        expireTime = (double) (30 + randGen.nextInt(60));
    }

    /**
     * Creates a wheat object at a specific world position.
     *
     * @param worldX x position in world coordinates
     * @param worldY y position in world coordinates
     */
    public OBJ_Wheat(int worldX, int worldY) {
        this();
        this.worldX = worldX;
        this.worldY = worldY;
    }

    /**
     * Adds score when collected and plays a sound
     *
     */
    public void update() {
        remainingTicks--;
        sound.play(0); //plays pickup.wav
        //player.score += 100;
        if(remainingTicks <= 0){
            removeWheat();
        }
    }
    public void pickUp(PlayerPig player){
        //pick up wheat
        player.addScore(100);

        //remove the wheat from map
        this.removeWheat();
    }

    public void removeWheat(){
        worldX = -9999;
        worldY = -9999;
        image = null;

    }
    /**
     * Updates expireTime every second.
     * After the timer hits zero, the egg will despawn from the map and play a sound to indicate that.
     *
     * @param gp GamePanel object that is used to the game
     */
    public void updateEggTimer(GamePanel gp) {

    }

    public int getRemainingTicks(){
        return remainingTicks;
    }

}