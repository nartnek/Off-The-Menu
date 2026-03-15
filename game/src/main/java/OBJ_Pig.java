import java.io.IOException;

import javax.imageio.ImageIO;

import GamePanel;
import SoundEffects;

/**
 * Pigs that the main character has to rescue
 *
 * @author Ken Tran
 * @see object.SuperObject
 */
public class OBJ_Pig extends SuperObject {
    SoundEffects sound;

    /**
     * Creates a new key object and loads it sprite.
     * Also links sound singleton to this object.
     */
    public OBJ_Pig() {

        name = "Pig";
        try {
            image = ImageIO.read(getClass().getResourceAsStream("/objects/rescuePig.png"));

        }catch(IOException e) {
            e.printStackTrace();
        }
        collision = true;

        sound = SoundEffects.getInstance();
    }

    public void update(GamePanel gp) {
        gp.player.rescuedPig++;

        sound.play(0); //plays pickup.wav
    }

}