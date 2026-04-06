package core;

public class Score {
    private int currentScore;
    private int highScore;

    public Score() {
        this.currentScore = 0;
        this.highScore = 0;
    }

    public void addScore(int points) {
        this.currentScore += points;
        if (this.currentScore > this.highScore) {
            this.highScore = this.currentScore;
        }
    }

    public int getCurrentScore() {
        return currentScore;
    }

    public int getHighScore() {
        return highScore;
    }
}
