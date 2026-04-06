package core;

import org.junit.Test;

import entity.Farmer;
import input.PlayInput;
import object.OBJ_Pig;
import object.OBJ_Trap;
import object.OBJ_Wheat;

import java.awt.Dimension;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import core.GamePanel;
import core.GameRenderer;
import core.GameEngine;
import app.Mode;
import app.StateManager;
import app.Position;
import app.Direction;
import app.Level;
import static org.junit.Assert.*;

/**
 * Tests for the GamePanel class.
 *
 * focus on:
 * construction and default values
 * rendering in different game modes
 * input polling logic
 * camera offset calculation
 * screen/window reset logic
 */
public class GamePanelIntegrationTest {

    /**
     * tests that the constructor initializes important default fields.
     */
    @Test
    public void constructorInitializesExpectedDefaults() {
        GamePanel panel = new GamePanel();

        assertNotNull(panel.getEngine());
        assertNotNull(panel.inputM);
        assertNotNull(panel.uiM);
        assertNotNull(panel.stateM);
        assertNotNull(panel.player);

        assertEquals(GamePanel.SCREEN_WIDTH, panel.screenWidth);
        assertEquals(GamePanel.SCREEN_HEIGHT, panel.screenHeight);
        assertEquals(GamePanel.TILE_SIZE, panel.tileSize);
        assertEquals(1.0f, panel.scale, 0.0001f);

        Dimension preferred = panel.getPreferredSize();
        assertEquals(GamePanel.SCREEN_WIDTH, preferred.width);
        assertEquals(GamePanel.SCREEN_HEIGHT, preferred.height);

        assertTrue(panel.isFocusable());
    }

    /**
     * paintComponent handles START mode and syncs the UI state to TITLE.
     */
    @Test
    public void paintComponentInStartModeSetsTitleState() {
        GamePanel panel = new GamePanel();
        panel.getEngine().getState().setMode(Mode.START);

        BufferedImage image = new BufferedImage(
                GamePanel.SCREEN_WIDTH,
                GamePanel.SCREEN_HEIGHT,
                BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2 = image.createGraphics();

        try {
            panel.paintComponent(g2);
        } finally {
            g2.dispose();
        }

        assertEquals(StateManager.gameState.TITLE, panel.stateM.getCurrentState());
    }

    /**
     * Verifies that paintComponent runs in PLAYING mode without throwing
     * exceptions.
     * covers render-to-buffer and render-to-screen path.
     */
    @Test
    public void paintComponentInPlayingModeRendersGameView() {
        GamePanel panel = new GamePanel();
        panel.getEngine().getState().setMode(Mode.PLAYING);

        BufferedImage image = new BufferedImage(
                GamePanel.SCREEN_WIDTH,
                GamePanel.SCREEN_HEIGHT,
                BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2 = image.createGraphics();

        try {
            panel.paintComponent(g2);
        } finally {
            g2.dispose();
        }

        assertEquals(Mode.PLAYING, panel.getEngine().getState().getMode());
    }

    /**
     * test: that setWindowScreen resets screen values back to windowed defaults.
     */
    @Test
    public void setWindowScreenRestoresDefaultWindowValues() {
        GamePanel panel = new GamePanel();

        panel.scale = 4.0f;
        panel.tileSize = 128;
        panel.screenWidth = 1920;
        panel.screenHeight = 1080;

        panel.setWindowScreen();

        assertEquals(1.0f, panel.scale, 0.0001f);
        assertEquals(GamePanel.TILE_SIZE, panel.tileSize);
        assertEquals(GamePanel.SCREEN_WIDTH, panel.screenWidth);
        assertEquals(GamePanel.SCREEN_HEIGHT, panel.screenHeight);
    }

    /**
     * test: that camera offset is clamped to non-negative values near the origin.
     */
    @Test
    public void calculateCameraOffsetClampsNearOrigin() throws Exception {
        GamePanel panel = new GamePanel();
        panel.getEngine().setPlayerPosition(0, 0);

        Field rendererField = GamePanel.class.getDeclaredField("renderer");
        rendererField.setAccessible(true);
        GameRenderer renderer = (GameRenderer) rendererField.get(panel);

        Position offset = renderer.calculateCameraOffset();

        assertEquals(0, offset.getX());
        assertEquals(0, offset.getY());
    }

    /**
     * check that camera offset is clamped to the world bounds near the far edge.
     */
    @Test
    public void calculateCameraOffsetClampsNearWorldEdge() throws Exception {
        GamePanel panel = new GamePanel();

        int maxX = panel.getEngine().getMapWidth() - 1;
        int maxY = panel.getEngine().getMapHeight() - 1;
        panel.getEngine().setPlayerPosition(maxX, maxY);

        Field rendererField = GamePanel.class.getDeclaredField("renderer");
        rendererField.setAccessible(true);
        GameRenderer renderer = (GameRenderer) rendererField.get(panel);

        Position offset = renderer.calculateCameraOffset();

        int worldWidth = panel.getEngine().getMapWidth() * GamePanel.TILE_SIZE;
        int worldHeight = panel.getEngine().getMapHeight() * GamePanel.TILE_SIZE;

        int maxCameraX = worldWidth - GamePanel.BASE_WIDTH;
        int maxCameraY = worldHeight - GamePanel.BASE_HEIGHT;

        assertTrue(offset.getX() >= 0);
        assertTrue(offset.getY() >= 0);
        assertTrue(offset.getX() <= maxCameraX);
        assertTrue(offset.getY() <= maxCameraY);
    }

    /**
     * in idle, pollInput does nothing when the game is not in PLAYING mode.
     */
    @Test
    public void pollInputDoesNothingOutsidePlayingMode() throws Exception {
        GamePanel panel = new GamePanel();
        panel.getEngine().getState().setMode(Mode.START);

        Method method = GamePanel.class.getDeclaredMethod("pollInput");
        method.setAccessible(true);
        method.invoke(panel);

        assertEquals(Direction.IDLE, panel.getEngine().getQueuedMove());
    }

    /**
     * checks if pollInput respects the movement delay and only queues input after
     * enough ticks have passed.
     */
    @Test
    public void pollInputQueuesDirectionAfterMoveDelay() throws Exception {
        GamePanel panel = new GamePanel();
        panel.getEngine().getState().setMode(Mode.PLAYING);

        PlayInput playInput = (PlayInput) panel.inputM.getPlayInput();
        playInput.right = true;

        Method pollInput = GamePanel.class.getDeclaredMethod("pollInput");
        pollInput.setAccessible(true);

        // First 7 calls should not queue movement yet (threshold is ticksSinceLastMove
        // < 8)
        for (int i = 0; i < 7; i++) {
            pollInput.invoke(panel);
            assertEquals(Direction.IDLE, panel.getEngine().getQueuedMove());
        }

        // 8th call should queue movement
        pollInput.invoke(panel);
        assertEquals(Direction.RIGHT, panel.getEngine().getQueuedMove());
    }

    /**
     * check that pollInput resets the internal move counter after a movement input.
     */
    @Test
    public void pollInputResetsTickCounterAfterMovement() throws Exception {
        GamePanel panel = new GamePanel();
        panel.getEngine().getState().setMode(Mode.PLAYING);

        PlayInput playInput = (PlayInput) panel.inputM.getPlayInput();
        playInput.up = true;

        Method pollInput = GamePanel.class.getDeclaredMethod("pollInput");
        pollInput.setAccessible(true);

        for (int i = 0; i < 8; i++) {
            pollInput.invoke(panel);
        }

        Field ticksField = GamePanel.class.getDeclaredField("ticksSinceLastMove");
        ticksField.setAccessible(true);
        int ticks = ticksField.getInt(panel);

        assertEquals(Direction.UP, panel.getEngine().getQueuedMove());
        assertEquals(0, ticks);
    }

    /**
     * test that renderToBuffer runs without throwing exceptions.
     */
    @Test
    public void renderToBufferExecutesSuccessfully() throws Exception {
        GamePanel panel = new GamePanel();

        Method method = GamePanel.class.getDeclaredMethod("renderToBuffer");
        method.setAccessible(true);
        method.invoke(panel);

        Field frameBufferField = GamePanel.class.getDeclaredField("frameBuffer");
        frameBufferField.setAccessible(true);
        BufferedImage frameBuffer = (BufferedImage) frameBufferField.get(panel);

        assertNotNull(frameBuffer);
        assertEquals(GamePanel.BASE_WIDTH, frameBuffer.getWidth());
        assertEquals(GamePanel.BASE_HEIGHT, frameBuffer.getHeight());
    }

    /**
     * check that renderToScreen draws the frame buffer onto a graphics context.
     */
    @Test
    public void renderToScreenExecutesSuccessfully() throws Exception {
        GamePanel panel = new GamePanel();

        BufferedImage image = new BufferedImage(
                GamePanel.SCREEN_WIDTH,
                GamePanel.SCREEN_HEIGHT,
                BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2 = image.createGraphics();

        try {
            Method method = GamePanel.class.getDeclaredMethod("renderToScreen", java.awt.Graphics.class);
            method.setAccessible(true);
            method.invoke(panel, g2);
        } finally {
            g2.dispose();
        }

        assertTrue(true); // fails if rendertoSCREEN FAILS
    }

    /**
     * can drawPlayer update the player's facing direction when movement input
     * exists?
     */
    @Test
    public void drawPlayerUpdatesFacingDirectionFromInput() throws Exception {
        GamePanel panel = new GamePanel();
        panel.getEngine().setPlayerPosition(10, 10);

        PlayInput playInput = (PlayInput) panel.inputM.getPlayInput();
        playInput.left = true;

        Field ticksField = GamePanel.class.getDeclaredField("ticksSinceLastMove");
        ticksField.setAccessible(true);
        ticksField.setInt(panel, 0);

        Field rendererField = GamePanel.class.getDeclaredField("renderer");
        rendererField.setAccessible(true);
        GameRenderer renderer = (GameRenderer) rendererField.get(panel);

        BufferedImage image = new BufferedImage(
                GamePanel.BASE_WIDTH,
                GamePanel.BASE_HEIGHT,
                BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2 = image.createGraphics();

        try {
            renderer.drawPlayer(g2, 0);
        } finally {
            g2.dispose();
        }

        Field directionField = panel.player.getClass().getDeclaredField("direction");
        directionField.setAccessible(true);
        assertEquals("left", directionField.get(panel.player));
    }

    /**
     * checks that drawPlayer cycles sprite number (sprite file-no)when a move has
     * just happened.
     */
    @Test
    public void drawPlayerCyclesSpriteWhenMoveJustOccurred() throws Exception {
        GamePanel panel = new GamePanel();

        Field spriteField = panel.player.getClass().getDeclaredField("spriteNum");
        spriteField.setAccessible(true);
        spriteField.setInt(panel.player, 1);

        PlayInput playInput = (PlayInput) panel.inputM.getPlayInput();
        playInput.right = true;

        Field ticksField = GamePanel.class.getDeclaredField("ticksSinceLastMove");
        ticksField.setAccessible(true);
        ticksField.setInt(panel, 0);

        Field rendererField = GamePanel.class.getDeclaredField("renderer");
        rendererField.setAccessible(true);
        GameRenderer renderer = (GameRenderer) rendererField.get(panel);

        BufferedImage image = new BufferedImage(
                GamePanel.BASE_WIDTH,
                GamePanel.BASE_HEIGHT,
                BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2 = image.createGraphics();

        try {
            renderer.drawPlayer(g2, 0);
        } finally {
            g2.dispose();
        }

        assertEquals(2, spriteField.getInt(panel.player));

        Field directionField = panel.player.getClass().getDeclaredField("direction");
        directionField.setAccessible(true);
        assertEquals("right", directionField.get(panel.player));
    }

    /**
     * run() can start in a separate thread and execut without crashing for a short
     * period of time.
     */

    @Test
    public void runExecutesInThreadWithoutThrowing() throws Exception {
        GamePanel panel = new GamePanel();

        final Throwable[] failure = new Throwable[1];

        Thread gameThread = new Thread(() -> {
            try {
                panel.run(); // run the thread
            } catch (Throwable t) {
                failure[0] = t; // if not fail = null
            }
        });

        gameThread.start();

        // Let the loop run briefly
        Thread.sleep(100);

        // Stop the thread so the test does not hang forever

        gameThread.join(500); // terminate thread

        assertNull(failure[0]);
    }

    /**
     * checks that drawEntities() executes without throwing and is able to render
     * entities.
     */
    @Test
    public void drawEntitiesExecutesSuccessfully() throws Exception {
        GamePanel panel = new GamePanel();

        Field rendererField = GamePanel.class.getDeclaredField("renderer");
        rendererField.setAccessible(true);
        GameRenderer renderer = (GameRenderer) rendererField.get(panel);

        BufferedImage image = new BufferedImage(
                GamePanel.BASE_WIDTH,
                GamePanel.BASE_HEIGHT,
                BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2 = image.createGraphics();

        try {
            // panel.startGame();
            renderer.drawEntities(g2);
        } finally {
            g2.dispose();
        }

        assertTrue(true);
    }

    /**
     * this tests checks whether drawEntities() method works as it should
     * and if it adds the entities to the level
     * 
     * @throws Exception
     */
    @Test
    public void drawEntitiesWithSpawnedEntitiesExecutesSuccessfully() throws Exception {
        GamePanel panel = new GamePanel();

        // Create a real level using the panel's player
        Level level = new Level(panel.player);

        // Add entities to every level list
        level.getFarmers().add(new Farmer(4, 4, 2));
        level.getFarmers().add(new Farmer(6, 5, 3));

        level.getTraps().add(new OBJ_Trap(2, 2));
        level.getTraps().add(new OBJ_Trap(3, 3));

        level.getPigNPCs().add(new OBJ_Pig(7, 7));
        level.getPigNPCs().add(new OBJ_Pig(8, 6));

        level.getBonusRewards().add(new OBJ_Wheat(5, 5));
        level.getBonusRewards().add(new OBJ_Wheat(9, 4));

        // Attach the populated level to the panel
        panel.level = level;

        Field rendererField = GamePanel.class.getDeclaredField("renderer");
        rendererField.setAccessible(true);
        GameRenderer renderer = (GameRenderer) rendererField.get(panel);

        BufferedImage image = new BufferedImage(
                GamePanel.BASE_WIDTH,
                GamePanel.BASE_HEIGHT,
                BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2 = image.createGraphics();

        try {
            renderer.drawEntities(g2);
        } finally {
            g2.dispose();
        }

        // Confirm setup was populated as expected
        assertEquals(2, level.getFarmers().size());
        assertEquals(2, level.getTraps().size());
        assertEquals(2, level.getPigNPCs().size());
        assertEquals(2, level.getBonusRewards().size());
    }

    /**
     * test2 for run --> (actually starts the main loop)
     * tests run() enters the game loop and executes at least one tick.
     */
    @Test
    public void runExecutesGameLoopAndAdvancesTicks() throws Exception {
        GamePanel panel = new GamePanel();
        GameEngine engine = panel.getEngine();

        // Set mode to PLAYING so tick() actually runs
        engine.getState().setMode(Mode.PLAYING);

        // Set running = true using reflection
        Field runningField = GamePanel.class.getDeclaredField("running");
        runningField.setAccessible(true);
        runningField.set(panel, true);

        Thread t = new Thread(panel);
        t.start();

        // Let the loop run for a short time
        Thread.sleep(150);

        // Stop the loop
        runningField.set(panel, false);

        t.join(1000);

        // If loop ran, ticks should increase
        assertTrue(engine.getElapsedTicks() > 0);
        assertFalse(t.isAlive());
    }
}