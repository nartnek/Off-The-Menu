package core;

public class PigRescueProgress {
    private int rescued;
    private int goal;

    public PigRescueProgress() {
        this.rescued = 0;
        this.goal = 0;
    }

    public void setGoal(int goal) {
        this.goal = goal;
    }

    public int getGoal() {
        return goal;
    }

    public void rescuePig() {
        rescued++;
    }

    public boolean hasMetGoal() {
        return rescued >= goal;
    }

    public int getRescued() {
        return rescued;
    }
}
