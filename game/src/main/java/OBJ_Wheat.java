import java.io.IOException;

import javax.imageio.ImageIO;

import java.util.Random;

import app.GamePanel;
import app.StateManager.gameState;
import audio.SoundEffects;

/**
 * Wheat object that player collects to earn points
 * Respawns in a different location after a certain amount of time
 *
 * @author KenTran
 * @see object.SuperObject
 */
public class OBJ_Wheat extends SuperObject {
    SoundEffects sound;

    Random randGen = new Random();
    double expireTime;

    /**
     * Creates a new wheat object and loads its sprite.
     * Links Sound singleton to this class;
     */
    public OBJ_Wheat() {
        name = "Wheat";
        try {
            image = ImageIO.read(getClass().getResourceAsStream("/objects/wheat.png"));

        }catch(IOException e) {
            e.printStackTrace();
        }
        collision = true;

        sound = SoundEffects.getInstance();

        expireTime = (double) (30 + randGen.nextInt(60));
    }

    /**
     * Adds score when collected and plays a sound
     *
     * @param gp GamePanel object that is used to run the game
     */
    public void update(GamePanel gp) {
        sound.play(0); //plays pickup.wav
        gp.player.score += 100;
        gp.uiM.showMessage("+100 POINTS");
    }

    /**
     * Updates expireTime every second.
     * After the timer hits zero, the egg will despawn from the map and play a sound to indicate that.
     *
     * @param gp GamePanel object that is used to the game
     */
    public void updateEggTimer(GamePanel gp) {

        }
    }

}