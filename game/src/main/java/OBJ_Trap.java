import java.io.IOException;

import javax.imageio.ImageIO;

//import GamePanel;
//import SoundEffects;
//import Farmer

/**
 * Trap object that causes players to lose a heart and score
 * Disappears after use.
 *
 * @author Ken Tran
 */
public class OBJ_Trap extends SuperObject {
    SoundEffects sound;

    /**
     * Creates a new trap object and loads its sprite.
     */
    public OBJ_Trap() {

        name = "Trap";
        try {
            image = ImageIO.read(getClass().getResourceAsStream("/traps/trap_electric_fence.png"));

        }catch(IOException e) {
            e.printStackTrace();
        }
        collision = true;

        sound = SoundEffects.getInstance();
    }

    /**
     * Lowers the player's health upon collision.
     * Resets player and farmer positions on the map.
     * Plays sound to confirm
     *
     * @param gp GamePanel object that is used to the game
     */
    public void update(GamePanel gp) {
        // Lower player health and set player and farmer positions
        //player.health--;

        //TODO: repawns farmers and player

        sound.play(1); //pigdeath
        sound.play(2); //zap

    }

}