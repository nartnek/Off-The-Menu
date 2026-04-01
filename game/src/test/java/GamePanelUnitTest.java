import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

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

    // Note: setWindowScreen() / setFullScreen() are not tested here because they call
    // uiM.resetPlayScreen() which invokes Swing graphics internals, causing HeadlessException
    // even in headless mode. Those methods are verified via manual/integration testing.

    @Test
    public void testLevelNullBeforeStart() {
        GamePanel panel = new GamePanel();
        Assert.assertNull("level should be null before startGame() is called", panel.level);
    }
}
