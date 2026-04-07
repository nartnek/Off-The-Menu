package entity;
import org.junit.Test;

import app.Direction;
import core.GameEngine;
import core.GamePanel;
import app.Position;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.lang.reflect.Field;

import static org.junit.Assert.*;

/**
 * Unit tests for the Farmer class.
 *
 * These tests verify:
 *constructor initialization
 *wake-up and movement behavior
 *hazard behavior (collision with playerPig)
 *sprite cycling -- using color test
 *drawing for different facing directions and sprites
 */
public class FarmerUnitTest {

    /**
     * checks constructor default values and initialization
     */
    @Test
    public void constructorInitializesExpectedDefaults() {
        Farmer farmer = new Farmer(5, 6, 3);

        assertEquals(5, farmer.getX());
        assertEquals(6, farmer.getY());
        assertFalse(farmer.isAwake());
        assertEquals(Direction.DOWN, farmer.getFacing());
    }

    /**
     * checks update() returns early when the player is outsid the detection radius,
     * so the farmer stays not awake and does not move.
     */
    @Test
    public void updateKeepsFarmerAsleepWhenPlayerIsOutOfRange() {
        Farmer farmer = new Farmer(10, 10, 2);
        GameEngine engine = new GameEngine();
        engine.setPlayerPosition(30, 30);

        farmer.update(engine);

        assertFalse(farmer.isAwake());
        assertEquals(10, farmer.getX());
        assertEquals(10, farmer.getY());
        assertEquals(Direction.DOWN, farmer.getFacing());
    }

    /**
     * checks that update() wakes the farmer when the player is in close range,
     * but the farmer does not move until the move interval is reached.
     */
    @Test
    public void updateWakesFarmerWithoutMovingBeforeInterval() {
        Farmer farmer = new Farmer(5, 5, 3);
        GameEngine engine = new GameEngine();
        engine.setPlayerPosition(5, 7); // distance = 2, within range

        farmer.update(engine);

        assertTrue(farmer.isAwake());
        assertEquals(5, farmer.getX());
        assertEquals(5, farmer.getY());
        assertEquals(Direction.DOWN, farmer.getFacing());
    }

    /**
     * checks that triggerHazard() safely handles null player.
     */
    @Test
    public void triggerHazardWithNullPlayerDoesNothing() {
        Farmer farmer = new Farmer(1, 1, 2);
        farmer.triggerHazard(null);

        assertEquals(1, farmer.getX());
        assertEquals(1, farmer.getY());
        assertFalse(farmer.isAwake()); // false = asleep
    }

    /**
     * checks triggerHazard() reduces player hearts to zero.
     */
    @Test
    public void triggerHazardKillsPlayer() {
        Farmer farmer = new Farmer(1, 1, 2);
        PlayerPig player = new PlayerPig(3, 1, 32);

        farmer.triggerHazard(player);

        assertEquals(0, player.getHearts());
        assertTrue(player.isDead());
    }

    /**
     * checks that when movement is upward the sprite cycle goes 1 -> 2.
     */
    @Test
    public void updateMovesFarmerUpAndCyclesSpriteToTwo() throws Exception {
        Farmer farmer = new Farmer(5, 5, 10);
        GameEngine engine = new GameEngine();
        engine.setPlayerPosition(5, 4);

        setMoveCounter(farmer, 16);
        setSpriteNum(farmer, 1);

        farmer.update(engine);

        assertTrue(farmer.isAwake());
        assertEquals(5, farmer.getX());
        assertEquals(4, farmer.getY());
        assertEquals(Direction.UP, farmer.getFacing());
        assertEquals(2, getSpriteNum(farmer));
        assertEquals(0, getMoveCounter(farmer));
    }

    /**
     * movement downward  sprite cycle 2 -> 3.
     */
    @Test
    public void updateMovesFarmerDownAndCyclesSpriteToThree() throws Exception {
        Farmer farmer = new Farmer(5, 5, 10);
        GameEngine engine = new GameEngine();
        engine.setPlayerPosition(5, 6);

        setMoveCounter(farmer, 16);
        setSpriteNum(farmer, 2);

        farmer.update(engine);

        assertEquals(5, farmer.getX());
        assertEquals(5 + 1, farmer.getY());
        assertEquals(Direction.DOWN, farmer.getFacing());
        assertEquals(3, getSpriteNum(farmer));
    }

    /**
     * movement left and sprite cycle 3 -> 1.
     */
    @Test
    public void updateMovesFarmerLeftAndCyclesSpriteBackToOne() throws Exception {
        Farmer farmer = new Farmer(5, 5, 10);
        GameEngine engine = new GameEngine();
        engine.setPlayerPosition(4, 5);

        setMoveCounter(farmer, 16);
        setSpriteNum(farmer, 3);

        farmer.update(engine);

        assertEquals(4, farmer.getX());
        assertEquals(5, farmer.getY());
        assertEquals(Direction.LEFT, farmer.getFacing());
        assertEquals(1, getSpriteNum(farmer));
    }

    /**
     * Verifies movement right when that is the best valid move.
     */
    @Test
    public void updateMovesFarmerRight() throws Exception {
        Farmer farmer = new Farmer(5, 5, 10);
        GameEngine engine = new GameEngine();
        engine.setPlayerPosition(6, 5);

        setMoveCounter(farmer, 16);
        setSpriteNum(farmer, 1);

        farmer.update(engine);

        assertEquals(6, farmer.getX());
        assertEquals(5, farmer.getY());
        assertEquals(Direction.RIGHT, farmer.getFacing());
        assertEquals(2, getSpriteNum(farmer));
    }

    /**
     * checks that a farmer does not move when every adjacent tile is blocked.
     */
    @Test
    public void updateDoesNotMoveWhenNoAdjacentTileIsWalkable() throws Exception {
        Farmer farmer = new Farmer(5, 5, 10);
        GameEngine engine = new GameEngine() {
            @Override
            public boolean isWalkable(int x, int y) {
                return false;
            }
        };
        engine.setPlayerPosition(5, 4);

        setMoveCounter(farmer, 16);

        farmer.update(engine);

        assertTrue(farmer.isAwake());
        assertEquals(5, farmer.getX());
        assertEquals(5, farmer.getY());
        assertEquals(Direction.DOWN, farmer.getFacing());
    }

    /**
     * checks draw() selects images for all facing directions and sprite numbers.
     */
    @Test
    public void drawCoversAllFacingAndSpriteBranches() throws Exception {
        setStaticImage("up1", solidImage(Color.RED));
        setStaticImage("up2", solidImage(Color.GREEN));
        setStaticImage("up3", solidImage(Color.BLUE));

        setStaticImage("down1", solidImage(Color.CYAN));
        setStaticImage("down2", solidImage(Color.MAGENTA));
        setStaticImage("down3", solidImage(Color.YELLOW));

        setStaticImage("left1", solidImage(new Color(10, 20, 30)));
        setStaticImage("left2", solidImage(new Color(40, 50, 60)));
        setStaticImage("left3", solidImage(new Color(70, 80, 90)));

        setStaticImage("right1", solidImage(new Color(100, 110, 120)));
        setStaticImage("right2", solidImage(new Color(130, 140, 150)));
        setStaticImage("right3", solidImage(new Color(160, 170, 180)));

        GamePanel panel = new GamePanel();

        assertDrawsExpectedColor(new Farmer(0, 0, 1), panel, Direction.UP, 1, Color.RED.getRGB());
        assertDrawsExpectedColor(new Farmer(0, 0, 1), panel, Direction.UP, 2, Color.GREEN.getRGB());
        assertDrawsExpectedColor(new Farmer(0, 0, 1), panel, Direction.UP, 3, Color.BLUE.getRGB());

        assertDrawsExpectedColor(new Farmer(0, 0, 1), panel, Direction.DOWN, 1, Color.CYAN.getRGB());
        assertDrawsExpectedColor(new Farmer(0, 0, 1), panel, Direction.DOWN, 2, Color.MAGENTA.getRGB());
        assertDrawsExpectedColor(new Farmer(0, 0, 1), panel, Direction.DOWN, 3, Color.YELLOW.getRGB());

        assertDrawsExpectedColor(new Farmer(0, 0, 1), panel, Direction.LEFT, 1, new Color(10, 20, 30).getRGB());
        assertDrawsExpectedColor(new Farmer(0, 0, 1), panel, Direction.LEFT, 2, new Color(40, 50, 60).getRGB());
        assertDrawsExpectedColor(new Farmer(0, 0, 1), panel, Direction.LEFT, 3, new Color(70, 80, 90).getRGB());

        assertDrawsExpectedColor(new Farmer(0, 0, 1), panel, Direction.RIGHT, 1, new Color(100, 110, 120).getRGB());
        assertDrawsExpectedColor(new Farmer(0, 0, 1), panel, Direction.RIGHT, 2, new Color(130, 140, 150).getRGB());
        assertDrawsExpectedColor(new Farmer(0, 0, 1), panel, Direction.RIGHT, 3, new Color(160, 170, 180).getRGB());
    }

    /**
     * helper to check if draw() draws the correct color
     * @param farmer
     * @param panel
     * @param facing
     * @param spriteNum
     * @param expectedRgb
     * @throws Exception
     */
    private static void assertDrawsExpectedColor(Farmer farmer, GamePanel panel,
                                                 Direction facing, int spriteNum, int expectedRgb) throws Exception {
        setFacing(farmer, facing);
        setSpriteNum(farmer, spriteNum);

        BufferedImage canvas = new BufferedImage(64, 64, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2 = canvas.createGraphics();
        try {
            farmer.draw(g2, panel, new Position(0, 0));
        } finally {
            g2.dispose();
        }

        assertEquals(expectedRgb, canvas.getRGB(0, 0));
    }
    /**
     * helper to generate a solid color sprite for testing
     */
    private static BufferedImage solidImage(Color color) {
        BufferedImage img = new BufferedImage(1, 1, BufferedImage.TYPE_INT_ARGB);
        img.setRGB(0, 0, color.getRGB());
        return img;
    }

    /**
     *
     * sets the specific farmer-sprite-filed (like up2) to desired color
     * @param fieldName
     * @param image
     * @throws Exception
     */
    private static void setStaticImage(String fieldName, BufferedImage image) throws Exception {
        Field f = Farmer.class.getDeclaredField(fieldName); // sets farmer.ups3 = image(the soloid color)
        f.setAccessible(true);
        f.set(null, image);
    }
    /**
     * helper
     */
    private static void setMoveCounter(Farmer farmer, int value) throws Exception {
        Field f = Farmer.class.getDeclaredField("moveCounter");
        f.setAccessible(true);
        f.setInt(farmer, value);
    }

    /**
     * Hhelper to get farmer.moveCounter
     * @param farmer
     * @return
     * @throws Exception
     */
    private static int getMoveCounter(Farmer farmer) throws Exception {
        Field f = Farmer.class.getDeclaredField("moveCounter");
        f.setAccessible(true);
        return f.getInt(farmer);
    }

    private static void setSpriteNum(Farmer farmer, int value) throws Exception {
        Field f = Farmer.class.getDeclaredField("spriteNum");
        f.setAccessible(true);
        f.setInt(farmer, value);
    }

    private static int getSpriteNum(Farmer farmer) throws Exception {
        Field f = Farmer.class.getDeclaredField("spriteNum");
        f.setAccessible(true);
        return f.getInt(farmer);
    }

    private static void setFacing(Farmer farmer, Direction direction) throws Exception {
        Field f = Farmer.class.getDeclaredField("facing");
        f.setAccessible(true);
        f.set(farmer, direction);
    }
}
