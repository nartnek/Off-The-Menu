import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.IOException;
import javax.imageio.ImageIO;


public class LoseScreen extends Interface {

    BufferedImage background;

    protected WinScreen(GamePanel gp) {
        super(gp);

        totalOptions = 2;

        try {
            background = ImageIO.read(getClass().getResourceAsStream("/background/losebg.png"));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void draw(Graphics2D g2) {

        // draw background
        g2.drawImage(background, 0, 0, gp.screenWidth, gp.screenHeight, null);

        // title text
        g2.setFont(pressStart2P.deriveFont(Font.PLAIN, 40 * gp.scale));
        g2.setColor(Color.WHITE);

        String winText = "YOU LOSE!";
        g2.drawString(winText, getHorizontalCenter(winText, g2, gp.screenWidth), gp.tileSize * 3);

        // menu font
        g2.setFont(pressStart2P.deriveFont(Font.PLAIN, 30 * gp.scale));

        String retry = "RETRY";
        String menu = "MAIN MENU";

        int y1 = gp.tileSize * 7;
        int y2 = gp.tileSize * 8;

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
    }
}