import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;


/**
 * Used to draw the pause screen.
 *
 * @author Ken Tran
 */
public class PauseScreen extends Interface{

    /**
     * Sets the total number of options to 2
     *
     * @param gp GamePanel object that is used to run the game
     */
    protected PauseScreen(GamePanel gp) {
        super(gp);

        totalOptions = 2;
    }

    /**
     * Display pause menu onto the player's screen.
     * Menu contains buttons for resuming the game, returning to main menu, going to settings screen and closing the game.
     * A selector icon is used to show the user what option they currently have selected.
     *
     * @param g2 the main graphics object that is used to draw the UI onto the screen
     */
    public void draw(Graphics2D g2) {
        //Making the screen darker
        g2.setColor(new Color(0,0,0, 100));
        g2.fillRect(0,0, gp.screenWidth, gp.screenHeight);

        g2.setFont(pressStart.deriveFont(Font.PLAIN, 20 * gp.scale));
        g2.setColor(Color.white);

        String text = "PAUSED";
        g2.drawString(text, getHorizontalCenter(text, g2, gp.screenWidth), gp.tileSize * 3);

        // Menu
        g2.setFont(pressStart.deriveFont(Font.PLAIN, 40));

        String resume = "RESUME";
        String menu = "MAIN MENU";
        String quit = "QUIT";

        // resume
        g2.drawString(resume, getHorizontalCenter(resume, g2, gp.screenWidth), gp.tileSize * 6);
        if(selectPosition == 0) {
            g2.drawString(">", getHorizontalCenter(resume, g2, gp.screenWidth) - gp.tileSize, gp.tileSize * 6); // match 6
        }

        // Main Menu
        g2.drawString(menu, getHorizontalCenter(menu, g2, gp.screenWidth), gp.tileSize * 8);
        if(selectPosition == 1) {
            g2.drawString(">", getHorizontalCenter(menu, g2, gp.screenWidth) - gp.tileSize, gp.tileSize * 8); // match 8
        }

        // Quit
        g2.drawString(quit, getHorizontalCenter(quit, g2, gp.screenWidth), gp.tileSize * 10);
        if(selectPosition == 2) {
            g2.drawString(">", getHorizontalCenter(quit, g2, gp.screenWidth) - gp.tileSize, gp.tileSize * 10); // match 10
        }

    }
}