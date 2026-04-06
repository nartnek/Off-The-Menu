package app;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import core.GamePanel;


/**
 * @author nathanomana
 *         Unit tests for GamePanel.
 *
 *         Only testing constants and non-rendering fields here.
 */
public class GamePanelUnitTest {

    @Before
    public void enableHeadless() {
        // Set before to ensure swing can run without a display
        System.setProperty("java.awt.headless", "true");
    }

    @Test
    public void testTileSize() {
        Assert.assertEquals("TILE_SIZE should be 32", 32, GamePanel.TILE_SIZE);
    }

    @Test
    public void testScreenCols() {
        Assert.assertEquals("SCREEN_COLS should be 24", 24, GamePanel.SCREEN_COLS);
    }

    @Test
    public void testScreenRows() {
        Assert.assertEquals("SCREEN_ROWS should be 14", 14, GamePanel.SCREEN_ROWS);
    }

    @Test
    public void testBaseWidth() {
        Assert.assertEquals("BASE_WIDTH should be 768", 768, GamePanel.BASE_WIDTH);
    }

    @Test
    public void testBaseHeight() {
        Assert.assertEquals("BASE_HEIGHT should be 448", 448, GamePanel.BASE_HEIGHT);
    }

    @Test
    public void testScreenWidth() {
        Assert.assertEquals("SCREEN_WIDTH should be 1280", 1280, GamePanel.SCREEN_WIDTH);
    }

    @Test
    public void testScreenHeight() {
        Assert.assertEquals("SCREEN_HEIGHT should be 720", 720, GamePanel.SCREEN_HEIGHT);
    }

    @Test
    public void testEngineNotNull() {
        GamePanel panel = new GamePanel();
        Assert.assertNotNull("GameEngine should be initialized", panel.getEngine());
    }

    @Test
    public void testInitialRemainingPig() {
        GamePanel panel = new GamePanel();
        Assert.assertEquals("remainingPig should start at 0", 0, panel.remainingPig);
    }

    @Test
    public void testInitialScale() {
        GamePanel panel = new GamePanel();
        Assert.assertEquals("scale should default to 1.0", 1.0f, panel.scale, 0.0001f);
    }

    @Test
    public void testInitialTileSize() {
        GamePanel panel = new GamePanel();
        Assert.assertEquals("tileSize should default to TILE_SIZE (32)", GamePanel.TILE_SIZE, panel.tileSize);
    }

    @Test
    public void testInitialScreenDimensions() {
        GamePanel panel = new GamePanel();
        Assert.assertEquals("screenWidth should default to SCREEN_WIDTH", GamePanel.SCREEN_WIDTH, panel.screenWidth);
        Assert.assertEquals("screenHeight should default to SCREEN_HEIGHT", GamePanel.SCREEN_HEIGHT,
                panel.screenHeight);
    }

    @Test
    public void testLevelNullBeforeStart() {
        GamePanel panel = new GamePanel();
        Assert.assertNull("level should be null before startGame() is called", panel.level);
    }

    /*
     * Additional GamePanel tests for engine accessor
     */

    @Test
    public void testEngineInitialModeIsStart() {
        GamePanel panel = new GamePanel();
        Assert.assertEquals(Mode.START, panel.getEngine().getState().getMode());
    }

    @Test
    public void testEngineTicksPerSecond() {
        GamePanel panel = new GamePanel();
        Assert.assertEquals(60, panel.getEngine().getTicksPerSecond());
    }

    @Test
    public void testEngineElapsedTicksStartsAtZero() {
        GamePanel panel = new GamePanel();
        Assert.assertEquals(0, panel.getEngine().getElapsedTicks());
    }

    @Test
    public void testEngineQueuedMoveIsIdleOnStart() {
        GamePanel panel = new GamePanel();
        Assert.assertEquals(Direction.IDLE, panel.getEngine().getQueuedMove());
    }

    @Test
    public void testEngineMapWidthPositive() {
        GamePanel panel = new GamePanel();
        Assert.assertTrue(panel.getEngine().getMapWidth() > 0);
    }

    @Test
    public void testEngineMapHeightPositive() {
        GamePanel panel = new GamePanel();
        Assert.assertTrue(panel.getEngine().getMapHeight() > 0);
    }

    @Test
    public void testPlayerNotNull() {
        GamePanel panel = new GamePanel();
        Assert.assertNotNull(panel.player);
    }

    @Test
    public void testInputManagerNotNull() {
        GamePanel panel = new GamePanel();
        Assert.assertNotNull(panel.inputM);
    }

    @Test
    public void testStateManagerNotNull() {
        GamePanel panel = new GamePanel();
        Assert.assertNotNull(panel.stateM);
    }

    @Test
    public void testTileSizeMatchesConstant() {
        GamePanel panel = new GamePanel();
        Assert.assertEquals(GamePanel.TILE_SIZE, panel.tileSize);
    }

    @Test
    public void testBaseWidthMatchesCalculation() {
        Assert.assertEquals(GamePanel.TILE_SIZE * GamePanel.SCREEN_COLS, GamePanel.BASE_WIDTH);
    }

    @Test
    public void testBaseHeightMatchesCalculation() {
        Assert.assertEquals(GamePanel.TILE_SIZE * GamePanel.SCREEN_ROWS, GamePanel.BASE_HEIGHT);
    }

    // --- setWindowScreen() coverage (headless-safe branch) ---

    @Test
    public void testSetWindowScreenResetsScale() {
        GamePanel panel = new GamePanel();
        panel.scale = 4.0f; // simulate fullscreen state
        panel.setWindowScreen();
        Assert.assertEquals("scale should be reset to 1.0 by setWindowScreen", 1.0f, panel.scale, 0.0001f);
    }

    @Test
    public void testSetWindowScreenResetsTileSize() {
        GamePanel panel = new GamePanel();
        panel.tileSize = 128; // simulate scaled state
        panel.setWindowScreen();
        Assert.assertEquals("tileSize should be reset to TILE_SIZE", GamePanel.TILE_SIZE, panel.tileSize);
    }

    @Test
    public void testSetWindowScreenResetsScreenWidth() {
        GamePanel panel = new GamePanel();
        panel.screenWidth = 9999;
        panel.setWindowScreen();
        Assert.assertEquals("screenWidth should be reset to SCREEN_WIDTH", GamePanel.SCREEN_WIDTH, panel.screenWidth);
    }

    @Test
    public void testSetWindowScreenResetsScreenHeight() {
        GamePanel panel = new GamePanel();
        panel.screenHeight = 9999;
        panel.setWindowScreen();
        Assert.assertEquals("screenHeight should be reset to SCREEN_HEIGHT", GamePanel.SCREEN_HEIGHT, panel.screenHeight);
    }

    @Test
    public void testSetWindowScreenIsIdempotent() {
        GamePanel panel = new GamePanel();
        panel.setWindowScreen();
        panel.setWindowScreen(); // calling twice should still be stable
        Assert.assertEquals(1.0f, panel.scale, 0.0001f);
        Assert.assertEquals(GamePanel.TILE_SIZE, panel.tileSize);
    }

    // --- Engine / player state ---

    @Test
    public void testEngineMapWidthMatchesConstant() {
        GamePanel panel = new GamePanel();
        // Map is 100 wide — engine should expose that
        Assert.assertEquals(100, panel.getEngine().getMapWidth());
    }

    @Test
    public void testEngineMapHeightMatchesConstant() {
        GamePanel panel = new GamePanel();
        Assert.assertEquals(60, panel.getEngine().getMapHeight());
    }

    @Test
    public void testPlayerStartsAtExpectedPosition() {
        GamePanel panel = new GamePanel();
        // PlayerPig is constructed at (3, 3)
        Assert.assertEquals(3, panel.player.getX());
        Assert.assertEquals(3, panel.player.getY());
    }

    @Test
    public void testEnginePlayerPositionIsValid() {
        GamePanel panel = new GamePanel();
        Position pos = panel.getEngine().getPlayerPosition();
        Assert.assertNotNull(pos);
        Assert.assertTrue("Player X should be >= 0", pos.getX() >= 0);
        Assert.assertTrue("Player Y should be >= 0", pos.getY() >= 0);
    }

    @Test
    public void testGetEngineReturnsSameInstance() {
        GamePanel panel = new GamePanel();
        Assert.assertSame("getEngine() should always return the same instance",
                panel.getEngine(), panel.getEngine());
    }

    @Test
    public void testUiManagerNotNull() {
        GamePanel panel = new GamePanel();
        Assert.assertNotNull(panel.uiM);
    }
}
