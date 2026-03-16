import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;

/**
 * Used to draw the user interface during gameplay onto the screen.
 * Contains methods to update different elements of the UI.
 *
 * @author Ken Tran
 */
public class PlayScreen extends Interface {
    OBJ_Heart playerHP[] = new OBJ_Heart[3];
    OBJ_PigIcon remainingPigs[] = new OBJ_PigIcon[3];
    double playTime = 0;

    double messageCounter = 0;
    boolean messageOn = false;
    String message = "";

    /**
     * Calls the Interface constructor.
     * Loads heart and pig sprites
     *
     * @param gp GamePanel object that is used to run the game
     */
    protected PlayScreen(GamePanel gp) {
        super(gp);

        playerHP[0] = new OBJ_Heart();
        playerHP[1] = new OBJ_Heart();
        playerHP[2] = new OBJ_Heart();
        remainingPigs[0] = new OBJ_PigIcon();
        remainingPigs[1] = new OBJ_PigIcon();
        remainingPigs[2] = new OBJ_PigIcon();
    }

    /**
     * Displays the player's health points on the screen.
     * Hearts are either empty or full depending on how many health points the
     * player has.
     *
     * @param g2 the main graphics object that is used to draw the hearts onto the
     *           screen
     */
    private void drawHeartAndPig(Graphics2D g2) {

        int startX = gp.tileSize / 2;
        int y = (gp.tileSize / 2) + (21 * gp.tileSize);

        // Hearts
        for (int i = 0; i < 3; i++) {

            if (gp.player.health > i) {
                playerHP[i].fullHeart();
            } else {
                playerHP[i].emptyHeart();
            }

            g2.drawImage(
                    playerHP[i].image,
                    startX + i * gp.tileSize,
                    y,
                    gp.tileSize,
                    gp.tileSize,
                    null);
        }

        // Pigs (drawn after hearts)
        int pigStartX = startX + 3 * gp.tileSize + gp.tileSize / 2;

        for (int i = 0; i < 3; i++) {

            if (gp.remainingPig > i) {
                remainingPigs[i].pig();
            } else {
                remainingPigs[i].emptyPig();
            }

            g2.drawImage(
                    remainingPigs[i].image,
                    pigStartX + i * gp.tileSize,
                    y,
                    gp.tileSize,
                    gp.tileSize,
                    null);
        }
    }

    /**
     * Displays a message on the screen.
     *
     * @param text the message that is to be displayed
     */
    public void showMessage(String text) {
        if (messageOn) {
            messageCounter = 0;
        }
        message = text;
        messageOn = true;
    }

    /**
     * Reset the timer to zero.
     */
    public void resetTimer() {
        playTime = 0;
    }

    /**
     * Turns off messages and deletes the saved messsage.
     */
    public void resetMessage() {
        message = "";
        messageOn = false;
    }

    /**
     * Creates a timer that displays minutes and seconds.
     *
     * @return a string with the players current time
     */
    private String drawTimer() {
        String timer = "";

        int minutes = (int) playTime / 60;
        int seconds = (int) playTime % 60;

        if (minutes < 10) {
            timer += "0" + minutes;
        } else {
            timer += minutes;
        }

        timer += ":";

        if (seconds < 10) {
            timer += "0" + seconds;
        } else {
            timer += seconds;
        }

        return timer;
    }

    /**
     * Draws the game UI while the user is playing the game.
     * Shows current health, level name, score and time.
     * Messages may appear on the screen to indicate to the player what is happening
     * such as when a player interacts with an object or entity.
     *
     * @param g2 the main graphics object that is used to draw the UI onto the
     *           screen
     */
    public void draw(Graphics2D g2) {

        g2.setColor(Color.WHITE);
        g2.setFont(pressStart.deriveFont(Font.PLAIN, 20));

        // Health and pig
        String health = "HP " + gp.player.health;
        g2.drawString(health, getHorizontalCenter(health, g2, gp.screenWidth / 4), 32);
        drawHeartAndPig(g2);

        // SCORE (top middle)
        String score = "SCORE " + gp.player.score;
        g2.drawString(score, gp.screenWidth / 2 - gp.tileSize * 2, 32);

        // TIME (top right)
        String time = "TIME " + drawTimer();

        if (gp.stateM.getCurrentState() == StateManager.gameState.PLAY) {
            playTime += (double) 1 / 60;
        }

        g2.drawString(time, gp.screenWidth - gp.tileSize * 6, 32);

        // Message
        if (messageOn) {

            g2.setFont(g2.getFont().deriveFont(15F));
            g2.drawString(message,
                    getHorizontalCenter(message, g2, (gp.tileSize * 3)) + gp.player.screenX - gp.tileSize,
                    gp.player.screenY - gp.tileSize / 2);

            messageCounter += (double) 1 / 60;

            if (messageCounter > 2) { // message will only exist for 2 seconds
                messageCounter = 0;
                messageOn = false;
            }
        }
    }

    /**
     * @return the player's play time in seconds
     */
    public int getPlayTime() {
        return (int) playTime;
    }
}