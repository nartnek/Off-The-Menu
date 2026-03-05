package main;
/**
 * @author nathanomana
 * The game state class that tracks score, hearts, mode
 * and supplementary xp/quantitative values.
 *
 */

public class GameState {
    private Mode mode;
    private int hearts;
    private int score;
    private int highScore;
    private int pigsRescued;
    private int pigsGoal;

    public GameState() {
        this.mode = Mode.START;
        this.hearts = 3;
        this.score = 0;
        this.highScore = 0;
        this.pigsRescued = 0;
        this.pigsGoal = 0;
    }

    // Switch between game modes (START, PLAYING, PAUSE)
    public void setMode(Mode m) {
        this.mode = m;
    }

    // Checks if the player has rescued enough pigs to unlock the exit
    public boolean hasMetPigGoal() {
        return pigsRescued >= pigsGoal;
    }

    // Checks if the game is over (lost all hearts)
    public boolean isGameOver() {
        return hearts <= 0;
    }

    // Getters
    public Mode getMode() {
        return mode;
    }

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
}
