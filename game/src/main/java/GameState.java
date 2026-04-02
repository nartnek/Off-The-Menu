/**
 * @author nathanomana
 *         Tracks the current state of the game: mode, score, hearts, and pig
 *         rescue progress.
 *         All state changes happen through dedicated methods to keep game logic
 *         cohesive.
 */
public class GameState {

    // Fields
    private Mode mode;
    private int hearts;
    private int score;
    private int highScore;
    private int pigsRescued;
    private int pigsGoal;

    // Constructor

    public GameState() {
        this.mode = Mode.START;
        this.hearts = 3;
        this.score = 0;
        this.highScore = 0;
        this.pigsRescued = 0;
        this.pigsGoal = 0;
    }

    // Mode Management

    // Switch between game modes (START, PLAYING, PAUSE, WON, LOST)
    public void setMode(Mode m) {
        this.mode = m;
    }

    public Mode getMode() {
        return mode;
    }

    // Hearts

    // Removes one heart. Call when the player takes damage.
    public void loseHeart() {
        if (hearts > 0) {
            hearts--;
        }
    }

    // Checks if the game is over (lost all hearts).
    public boolean isGameOver() {
        return hearts <= 0;
    }

    public int getHearts() {
        return hearts;
    }

    // Score

    // Adds points to the current score. Updates high score if exceeded.
    public void addScore(int points) {
        this.score += points;
        if (this.score > this.highScore) {
            this.highScore = this.score;
        }
    }

    public int getScore() {
        return score;
    }

    public int getHighScore() {
        return highScore;
    }

    // Pig Rescue Progress

    // Sets the number of pigs the player must rescue to complete the level.
    public void setPigsGoal(int goal) {
        this.pigsGoal = goal;
    }

    // Increments the rescued pig count by one.
    public void rescuePig() {
        pigsRescued++;
    }

    // Checks if the player has rescued enough pigs to unlock the exit.
    public boolean hasMetPigGoal() {
        return pigsRescued >= pigsGoal;
    }

    public int getPigsRescued() {
        return pigsRescued;
    }

    public int getPigsGoal() {
        return pigsGoal;
    }
}
