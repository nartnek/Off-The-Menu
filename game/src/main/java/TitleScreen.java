import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.IOException;
import javax.imageio.ImageIO;

/**
 * Used to draw the title screen.
 *
 * @author Ken Tran
 */
public class TitleScreen extends Interface {

    BufferedImage background;

    /**
     * Calls the UI constructor.
     * Sets the total number of options to three.
     * Loads the background image.
     *
     * @param gp GamePanel object that is used to run the game
     */
    protected TitleScreen(GamePanel gp) {
        super(gp);

        totalOptions = 2;

        try {
            background = ImageIO.read(getClass().getResourceAsStream("/background/mainmenubg.png"));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void draw(Graphics2D g2){

        // draw background scaled to fit without stretching (object-fit: contain)
        if (background != null) {
            int bgWidth = background.getWidth();
            int bgHeight = background.getHeight();

            float scaleX = (float) gp.screenWidth / bgWidth;
            float scaleY = (float) gp.screenHeight / bgHeight;
            float finalScale = Math.min(scaleX, scaleY);

            int drawWidth = (int) (bgWidth * finalScale);
            int drawHeight = (int) (bgHeight * finalScale);

            int drawX = (gp.screenWidth - drawWidth) / 2;
            int drawY = (gp.screenHeight - drawHeight) / 2;

            g2.drawImage(background, drawX, drawY, drawWidth, drawHeight, null);
        }

        // title
        g2.setFont(pressStart.deriveFont(Font.PLAIN, 40 * gp.scale));
        g2.setColor(Color.WHITE);

        String title = "OFF THE MENU";
        g2.drawString(title, getHorizontalCenter(title, g2, gp.screenWidth), gp.tileSize * 3);

        // menu font
        g2.setFont(pressStart.deriveFont(Font.PLAIN, 30 * gp.scale));

        String play = "PLAY";
//        String settings = "SETTINGS";
        String quit = "QUIT";

        int y1 = gp.tileSize * 10;
        int y2 = gp.tileSize * 11;
        int y3 = gp.tileSize * 12;

        // PLAY
        g2.drawString(play, getHorizontalCenter(play, g2, gp.screenWidth), y1);
        if(selectPosition == 0){
            g2.drawString(">", getHorizontalCenter(play, g2, gp.screenWidth) - (gp.tileSize + 10), y1);
        }

//        // SETTINGS
//        g2.drawString(settings, getHorizontalCenter(settings, g2, gp.screenWidth), y2);
//        if(selectPosition == 1){
//            g2.drawString(">", getHorizontalCenter(settings, g2, gp.screenWidth) - gp.tileSize, y2);
//        }

        // QUIT
        g2.drawString(quit, getHorizontalCenter(quit, g2, gp.screenWidth), y3);
        if(selectPosition == 1){
            g2.drawString(">", getHorizontalCenter(quit, g2, gp.screenWidth) - (gp.tileSize + 10), y3);
        }
    }
}