package entity;
import org.junit.Test;

import app.Direction;
import core.GamePanel;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.lang.reflect.Method;

import static org.junit.Assert.*;

/**
 * @author nimarad
 *
 * test class for playerPig.java
 * It was observed that this class does not adhere to singleton standard.
 */
public class PlayerPigUnitTest {
    /**
     * Checks if the player Object has been correctly initialized.
     */
    @Test
    public void PlayerPigInitializeTest() {
        PlayerPig player = new PlayerPig(3, 3, 32);

        assertEquals(3, player.getHearts());
        assertEquals(3, player.getPigsGoal());
        assertEquals(0, player.getScore());
        assertEquals(0, player.getHighScore());
        assertEquals(0, player.getPigsRescued());
        assertEquals(3, player.getX());
        assertEquals(3, player.getY());
        assertFalse(player.isDead());
        assertFalse(player.hasMetRescueGoal());
    }

    /**
     * tests that queuemove correctly stores the next direction
     */
    @Test
    public void queueMoveStoresDirection() {
        PlayerPig player = new PlayerPig(3, 1, 32);

        player.queueMove(Direction.LEFT);

        assertEquals(Direction.LEFT, player.getQueuedMove());
    }

    /**
     * checks score arithmetic
     */
    @Test
    public void addScoreUpdatesScoreAndHighScore() {
        PlayerPig player = new PlayerPig(3, 1, 32);

        player.addScore(20);
        player.addScore(15);

        assertEquals(35, player.getScore());
        assertEquals(35, player.getHighScore());
    }
    /**
     * ensures that zero or negative score updates are ignored.
     */
    @Test
    public void nonPositiveScoreChangesAreIgnored() {
        PlayerPig player = new PlayerPig(3, 1, 32);

        player.addScore(0);
        player.addScore(-5);
        player.deductScore(0);
        player.deductScore(-10);

        assertEquals(0, player.getScore());
        assertEquals(0, player.getHighScore());
    }
    /**
     * check that score deduction never results in negative score.
     */
    @Test
    public void deductScoreNeverDropsBelowZero() {
        PlayerPig player = new PlayerPig(3, 1, 32);
        player.addScore(10);

        player.deductScore(4);
        player.deductScore(50);

        assertEquals(0, player.getScore());
        assertEquals(10, player.getHighScore());
    }

    /**
     * checks that hearts decrease correctly and player is marked dead at zero.
     */
    @Test
    public void heartsDecreaseUntilDeathNOTGoNegative() {
        PlayerPig player = new PlayerPig(2, 1, 32);

        player.loseHeart();
        player.loseHeart();
        player.loseHeart();

        assertEquals(0, player.getHearts());
        assertTrue(player.isDead());
    }

    /**
     * cheks that heart gain and pig rescue add up toward goal.
     */
    @Test
    public void gainHeartAndRescuePigUpdateProgress() {
        PlayerPig player = new PlayerPig(1, 3, 32);

        player.gainHeart();

        player.rescuePig();
        player.rescuePig();
        player.rescuePig();

        assertEquals(2, player.getHearts());
        assertEquals(3, player.getPigsRescued());
        assertTrue(player.hasMetRescueGoal());
    }

    /**
     * Tests that resetting level state clears everything except high score.
     */
    @Test
    public void ResetLevelStateResetProgressOnly() {
        PlayerPig player = new PlayerPig(3, 2, 32);
        player.addScore(50);
        player.rescuePig();
        player.setPosition(8, 9);
        player.queueMove(Direction.UP);

        player.resetLevelState(3);

        assertEquals(0, player.getX());
        assertEquals(0, player.getY());
        assertEquals(3, player.getHearts());
        assertEquals(0, player.getScore());
        assertEquals(0, player.getPigsRescued());
        assertNull(player.getQueuedMove());
        assertEquals(50, player.getHighScore());
    }

    /**
     * Verifies that update() applies the queued movement.
     */
    @Test
    public void updateChangesFacingDirectionWhenMoveQueued() {
        PlayerPig player = new PlayerPig(3, 1, 32);

        player.queueMove(Direction.RIGHT);
        player.update();

        assertEquals("right", player.direction);
    }
    //--------------------------------------------------------------------
    /**
     * check that all branches of updatePlayerSprite():
     * counter increments without changing sprite before threshold
     * sprite cycles 1 -> 2 -> 3 -> 1 (choosing the right sprite for the current movement)
     * - spriteCounter resets to 0 after a sprite change
     */
    @Test
    public void updatePlayerSpriteCoversThresholdAndAllSpriteTransitions() throws Exception {
        PlayerPig player = new PlayerPig(3, 2, 32);

        Method updateSpriteMethod = PlayerPig.class.getDeclaredMethod("updatePlayerSprite");
        updateSpriteMethod.setAccessible(true);

        // Before threshold: sprite should not change
        player.spriteNum = 1;
        player.spriteCounter = 0;
        updateSpriteMethod.invoke(player);
        assertEquals(1, player.spriteNum);
        assertEquals(1, player.spriteCounter);

        // Threshold case: 1 -> 2
        player.spriteNum = 1;
        player.spriteCounter = 12;
        updateSpriteMethod.invoke(player);
        assertEquals(2, player.spriteNum);
        assertEquals(0, player.spriteCounter);

        // Threshold case: 2 -> 3
        player.spriteNum = 2;
        player.spriteCounter = 12;
        updateSpriteMethod.invoke(player);
        assertEquals(3, player.spriteNum);
        assertEquals(0, player.spriteCounter);

        // Threshold case: 3 -> 1
        player.spriteNum = 3;
        player.spriteCounter = 12;
        updateSpriteMethod.invoke(player);
        assertEquals(1, player.spriteNum);
        assertEquals(0, player.spriteCounter);
    }

    /**
     * checks that draw() handles every direction and sprite number combination
     * by selecting the correct image for:
     * up/down/left/right and spriteNum 1/2/3.
     * for simplicity, we're using colors instead of sprites
     */
    @Test
    public void drawCoversAllDirectionsAndSpriteNumbers() {
        PlayerPig player = new PlayerPig(3, 2, 32);

        GamePanel panel = new GamePanel();
        panel.tileSize = 1;
//        player.gamePanel = panel;
        player.screenX = 0;
        player.screenY = 0;

        // Assign unique 1x1 colored images to each sprite field
        player.up1 = solidImage(Color.RED);
        player.up2 = solidImage(Color.GREEN);
        player.up3 = solidImage(Color.BLUE);

        player.down1 = solidImage(Color.CYAN);
        player.down2 = solidImage(Color.MAGENTA);
        player.down3 = solidImage(Color.YELLOW);

        player.left1 = solidImage(new Color(10, 20, 30));
        player.left2 = solidImage(new Color(40, 50, 60));
        player.left3 = solidImage(new Color(70, 80, 90));

        player.right1 = solidImage(new Color(100, 110, 120));
        player.right2 = solidImage(new Color(130, 140, 150));
        player.right3 = solidImage(new Color(160, 170, 180));

        assertDrawsExpectedColor(player, "up", 1, Color.RED.getRGB());
        assertDrawsExpectedColor(player, "up", 2, Color.GREEN.getRGB());
        assertDrawsExpectedColor(player, "up", 3, Color.BLUE.getRGB());

        assertDrawsExpectedColor(player, "down", 1, Color.CYAN.getRGB());
        assertDrawsExpectedColor(player, "down", 2, Color.MAGENTA.getRGB());
        assertDrawsExpectedColor(player, "down", 3, Color.YELLOW.getRGB());

        assertDrawsExpectedColor(player, "left", 1, new Color(10, 20, 30).getRGB());
        assertDrawsExpectedColor(player, "left", 2, new Color(40, 50, 60).getRGB());
        assertDrawsExpectedColor(player, "left", 3, new Color(70, 80, 90).getRGB());

        assertDrawsExpectedColor(player, "right", 1, new Color(100, 110, 120).getRGB());
        assertDrawsExpectedColor(player, "right", 2, new Color(130, 140, 150).getRGB());
        assertDrawsExpectedColor(player, "right", 3, new Color(160, 170, 180).getRGB());
    }

    /**
     * helper to create solid color
     * @param color
     * @return a BufferedImage
     */
    private static BufferedImage solidImage(Color color) {
        BufferedImage img = new BufferedImage(1, 1, BufferedImage.TYPE_INT_ARGB);
        img.setRGB(0, 0, color.getRGB());
        return img;
    }
    /**
    helper to check individual sprite color
     */
    private static void assertDrawsExpectedColor(PlayerPig player, String direction, int spriteNum, int expectedRgb) {
        player.direction = direction;
        player.spriteNum = spriteNum;

        BufferedImage canvas = new BufferedImage(2, 2, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2 = canvas.createGraphics();
        try {
            player.draw(g2);
        } finally {
            g2.dispose();
        }

        assertEquals(expectedRgb, canvas.getRGB(0, 0));
    }
}

