import javax.imageio.ImageIO;
import java.io.IOException;

/**
 * @author nimarad
 * Electric trap object.
 * Damages or punishes the player when touched.
 * removed afrer activation
 */
public class ElectricTrap extends SuperObject {

    private int scorePenalty;
    private boolean active;

    /**
     * Creates an electric trap object.
     */
    public ElectricTrap() {
        name = "ElectricTrap";
        collision = false;   // player should be able to step on it
        scorePenalty = 50;
        active = true;

        try {
            image = ImageIO.read(getClass().getResourceAsStream("/tiles/trap_electric_fence.png"));
        } catch (IOException | IllegalArgumentException e) {
            e.printStackTrace();
        }
    }

    /**
     * Creates an electric trap at a specific world position.
     *
     * @param worldX x position in world coordinates
     * @param worldY y position in world coordinates
     */
    public ElectricTrap(int worldX, int worldY) {
        this();
        this.worldX = worldX;
        this.worldY = worldY;
    }

    /**
     * Returns the trap's score penalty.
     *
     * @return score deducted when triggered
     */
    public int getScorePenalty() {
        return scorePenalty;
    }

    /**
     * Sets the trap's score penalty.
     *
     * @param scorePenalty new penalty amount
     */
    public void setScorePenalty(int scorePenalty) {
        this.scorePenalty = scorePenalty;
    }

    /**
     * Returns whether this trap is still active.
     *
     * @return true if active
     */
    public boolean isActive() {
        return active;
    }

    /**
     * Deactivates the trap. deletes after stepped on
     */
    public void deactivate() {
        active = false;
    }

    /**
     * Activates the trap.
     */
    public void activate() {
        active = true;
    }

    /**
     * Called every frame if needed.
     * You can leave this empty for static traps.
     *
     * @param gp GamePanel object that is used to run the game
     */
    @Override
    public void update(GamePanel gp) {
        // Static trap for now, so no special per-frame logic needed.
    }

    /**
     * Removes the trap from the game.
     * This hides it and moves it off the map.
     */
    public void removeTrap() {
        active = false;
        worldX = -9999;
        worldY = -9999;
        image = null;
    }

    /**
     * Applies the trap effect to the player.
     *
     * @param player object
     */
    public void triggerHazard(PlayerPig player) {
        if (!active) {
            return;
        }
        player.deductScore(15);
        player.loseHeart();
//        gp.pla
        // Example:
        // gp.player.addScore(-scorePenalty);
        // gp.player.loseHeart(1);

        deactivate();
    }
}