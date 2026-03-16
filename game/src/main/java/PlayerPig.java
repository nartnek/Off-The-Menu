import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;
/**
 * @author nimarad
 * Represents the controllable Pig player in the game.
 *
 * Responsibilities:
 * - Queue and process movement.
 * - Track gameplay statistics such as score (points).
 * - Track number of pigs rescued.
 * - Apply rewards and penalties from interacting with tiles such as food or traps.
 */
public class PlayerPig {

    SoundEffects sound;
    GamePanel gamePanel;
    InputHandler input;

    /** Next movement direction requested by the player */
    private Direction queuedMove;

    /** Remaining lives of the player */
    private int hearts;

    /** Current score in the level or run */
    public int score;

    /** Highest score achieved across runs */
    private int highScore;

    /** Number of pigs rescued so far */
    private int pigsRescued;

    /** Number of pigs required to win / finish the level */
    private int pigsGoal;

    /**
     * Creates a PlayerPig with initial gameplay values.
     *
     * @param hearts initial number of hearts
     * @param pigsGoal number of pigs required to complete level
     */
    public PlayerPig(int hearts, int pigsGoal) {
        this.hearts = hearts;
        this.pigsGoal = pigsGoal;
        this.score = 0;
        this.highScore = 0;
        this.pigsRescued = 0;
    }

    private void getPlayerImage() {
        try {
            up1 = ImageIO.read(getClass().getResourceAsStream("/pigMC/entity_pig_player_walk_up_01.png"));
            up2 = ImageIO.read(getClass().getResourceAsStream("/pigMC/entity_pig_player_walk_up_02.png"));
            up3 = ImageIO.read(getClass().getResourceAsStream("/pigMC/entity_pig_player_walk_up_03.png"));
            down1 = ImageIO.read(getClass().getResourceAsStream("/pigMC/entity_pig_player_walk_down_01.png"));
            down2 = ImageIO.read(getClass().getResourceAsStream("/pigMC/entity_pig_player_walk_down_02.png"));
            down3 = ImageIO.read(getClass().getResourceAsStream("/pigMC/entity_pig_player_walk_down_03.png"));
            left1 = ImageIO.read(getClass().getResourceAsStream("/pigMC/entity_pig_player_walk_left_01.png"));
            left2 = ImageIO.read(getClass().getResourceAsStream("/pigMC/entity_pig_player_walk_left_02.png"));
            left3 = ImageIO.read(getClass().getResourceAsStream("/pigMC/entity_pig_player_walk_left_03.png"));
            right1 = ImageIO.read(getClass().getResourceAsStream("/pigMC/entity_pig_player_walk_right_01.png"));
            right2 = ImageIO.read(getClass().getResourceAsStream("/pigMC/entity_pig_player_walk_right_02"));
            right3 = ImageIO.read(getClass().getResourceAsStream("/pigMC/entity_pig_player_walk_right_03"));
        } catch(IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Queues a movement command.
     *
     * @param d direction to move
     */
    public void queueMove(Direction d) {
        this.queuedMove = d;
    }

    /**
     * Returns queued movement direction.
     *
     * @return queued direction
     */
    public Direction getQueuedMove() {
        return queuedMove;
    }

    /**
     * Adds score (ex: collecting food / reward).
     *
     * Also updates high score if necessary.
     *
     * @param amount score to add
     */
    public void addScore(int amount) {
        if (amount <= 0) return;

        score += amount;

        if (score > highScore) {
            highScore = score;
        }
    }

    /**
     * Deducts score (ex: stepping on trap).
     *
     * @param amount score to deduct
     */
    public void deductScore(int amount) {
        if (amount <= 0) return;

        score -= amount;

        if (score < 0) {
            score = 0;
        }
    }

    /**
     * Player loses one heart (ex: hit by farmer / hazard).
     */
    public void loseHeart() {
        if (hearts > 0) {
            hearts--;
        }
    }

    /**
     * Player gains one heart.
     */
    public void gainHeart() {
        hearts++;
    }

    /**
     * Registers that a pig has been rescued.
     */
    public void rescuePig() {
        pigsRescued++;
    }

    /**
     * Returns true if rescue goal has been reached.
     *
     * @return goal completion status
     */
    public boolean hasMetRescueGoal() {
        return pigsRescued >= pigsGoal;
    }

    /**
     * Returns true if player has no hearts remaining.
     *
     * @return game over status
     */
    public boolean isDead() {
        return hearts <= 0;
    }

    /* ======================
       Getters
       ====================== */

    public int getHearts() {
        return hearts;
    }

    public int getScore() {
        return score;
    }

    public int getHighScore() {
        return highScore;
    }

    public int getPigsRescued() {
        return pigsRescued;
    }

    public int getPigsGoal() {
        return pigsGoal;
    }

    /* ======================
       Reset helpers
       ====================== */

    /**
     * Resets level progress but keeps high score.
     */
    public void resetLevelState(int hearts) {
        this.hearts = hearts;
        this.score = 0;
        this.pigsRescued = 0;
        this.queuedMove = null;
    }
    public void update() {
        // TODO: process queued move through game engine
    }

    public void setDefaultValues() {
        resetLevelState(3);
    }

    public int health = 3;
    public int screenX = 0;
    public int screenY = 0;
}