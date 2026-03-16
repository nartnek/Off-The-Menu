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
public class PlayerPig extends MovableEntity{

    /** The next movement direction requested by input */
    private Direction queuedMove;

    /** Current score of the player */
    private int points;

    /** Total number of pigs rescued by this player */
    private int pigsRescued;

    protected PlayerPig(Position startPos) {
        super(startPos);
    }

    /**
     * Queues a movement command for the next update cycle.
     *
     * @param d the direction to move
     */
    public void queueMove(Direction d){
        this.queuedMove = d;
    }

    /**
     * Adds points when the player collects food.
     *
     * @param foodValue number of points gained from food
     */
    public void addFoodPoints(int foodValue){
        if(foodValue > 0){
            this.points += foodValue;
        }
    }

    /**
     * Deducts points when the player steps on a trap.
     *
     * @param trapPenalty number of points to deduct
     */
    public void applyTrapPenalty(int trapPenalty){
        if(trapPenalty > 0){
            this.points -= trapPenalty;
        }
    }

    /**
     * Increments the number of pigs rescued.
     */
    public void rescuePig(){
        this.pigsRescued++;
    }

    /**
     * Returns the current player score.
     *
     * @return points
     */
    public int getPoints(){
        return points;
    }

    /**
     * Returns how many pigs have been rescued.
     *
     * @return pigs rescued count
     */
    public int getPigsRescued(){
        return pigsRescued;
    }

    /**
     * Resets the player's score.
     */
    public void resetPoints(){
        this.points = 0;
    }

    /**
     * Resets rescued pigs counter.
     */
    public void resetRescuedPigs(){
        this.pigsRescued = 0;
    }

    /**
     * Main update loop for the player.
     * Handles movement resolution, tile interaction, AI quirks, etc.
     */
    public void update() {

        // update level, check if there is a farmer nearby, if stepped on trap... etc
    }
}