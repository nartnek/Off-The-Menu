import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.IOException;
import javax.imageio.ImageIO;

/**
 * Used to draw the win screen.
 *
 * @author Ken Tran
 */
public class WinScreen extends Interface {

    BufferedImage background;

    /**
     * Calls the UI constructor.
     * Sets the total number of options to two.
     * Loads the background image.
     *
     * @param gpGamePanel object that is used to run the game
     */

    protected WinScreen(GamePanel gp) {
        super(gp);

        totalOptions = 3;

        try {
            background = ImageIO.read(getClass().getResourceAsStream("/background/winbg.png"));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Draws the win game screen for the player with a menu.
     * Menu contains buttons for retrying, returning to main menu and closing the game.
     * A selector icon is used to show the user what they have currently selected.
     * Also displays the player's current score and high score.
     *
     * @param g2 the main graphics object that is used to draw the UI to the screen
     */

    public void draw(Graphics2D g2) {

        // draw background
        g2.drawImage(background, 0, 0, gp.screenWidth, gp.screenHeight, null);

        // title text
        g2.setFont(pressStart.deriveFont(Font.PLAIN, 40 * gp.scale));
        g2.setColor(Color.WHITE);

        String winText = "YOU WIN!";
        g2.drawString(winText, getHorizontalCenter(winText, g2, gp.screenWidth), gp.tileSize * 3);

        // menu font
        g2.setFont(pressStart.deriveFont(Font.PLAIN, 30 * gp.scale));

        String retry = "RETRY";
        String menu = "MAIN MENU";
        String quit = "QUIT";

        int y1 = gp.tileSize * 7;
        int y2 = gp.tileSize * 8;
        int y3 = gp.tileSize * 9;

        // RETRY
        g2.drawString(retry, getHorizontalCenter(retry, g2, gp.screenWidth), y1);
        if(selectPosition == 0){
            g2.drawString(">", getHorizontalCenter(retry, g2, gp.screenWidth) - gp.tileSize, y1);
        }

        // MAIN MENU
        g2.drawString(menu, getHorizontalCenter(menu, g2, gp.screenWidth), y2);
        if(selectPosition == 1){
            g2.drawString(">", getHorizontalCenter(menu, g2, gp.screenWidth) - gp.tileSize, y2);
        }

        // QUIT
        g2.drawString(quit, getHorizontalCenter(quit, g2, gp.screenWidth), y3);
        if(selectPosition == 2){
            g2.drawString(">", getHorizontalCenter(quit, g2, gp.screenWidth) - gp.tileSize, y2);
        }
    }

    public void showNewHighScore(boolean show) {
        // TODO: display high score indicator
    }
}