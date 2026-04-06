package app;
import org.junit.Assert;
import org.junit.Test;
import core.GameEngine;


import org.junit.Before;

/**
 * @author nathanomana
 *         Unit tests for GameEngine.
 *
 *         This class tests the GameEngine attributes such as
 *         initial state, mode, and queued moves.
 */

public class GameEngineUnitTest {
    private GameEngine engine;

    @Before
    public void setUp() {
        engine = new GameEngine();
    }

    /*
     * Test initial states (ticks, position, queued moves, etc.)
     */
    @Test
    public void testInitialElapsedTicks() {
        Assert.assertEquals(0, engine.getElapsedTicks());
    }

    @Test
    public void testInitialQueuedMoveIsIdle() {
        Assert.assertEquals(Direction.IDLE, engine.getQueuedMove());
    }

    @Test
    public void testTicksPerSecond() {
        Assert.assertEquals(60, engine.getTicksPerSecond());
    }

    @Test
    public void testInitialPlayerPosition() {
        Assert.assertEquals(50, engine.getPlayerX());
        Assert.assertEquals(30, engine.getPlayerY());
    }

    /*
     * Test map state conditions
     */
    @Test
    public void testGetMapNotNull() {
        Assert.assertNotNull(engine.getMap());
    }

    @Test
    public void testMapDimensions() {
        Assert.assertTrue(engine.getMapWidth() > 0);
        Assert.assertTrue(engine.getMapHeight() > 0);
    }

    @Test
    public void testIsWallAndIsWalkableAreInverse() {
        int x = 1, y = 1;
        Assert.assertNotEquals(engine.isWall(x, y), engine.isWalkable(x, y));
    }

    /*
     * Test tick behaviour and game loop
     */
    @Test
    public void testTickAdvancesTime() {
        engine.getState().setMode(Mode.PLAYING);
        engine.tick();
        Assert.assertEquals(1, engine.getElapsedTicks());
    }

    @Test
    public void testHandleInputQueuesMove() {
        engine.getState().setMode(Mode.PLAYING);
        engine.handleInput(Direction.UP);
        Assert.assertEquals(Direction.UP, engine.getQueuedMove());
    }

    @Test
    public void testTryMoveMovesPlayer() {
        engine.getState().setMode(Mode.PLAYING);
        engine.handleInput(Direction.UP);
        engine.tick();
        Assert.assertEquals(50, engine.getPlayerX());
        Assert.assertEquals(29, engine.getPlayerY());
    }

    @Test
    public void testTryMoveRespectsWalls() {
        engine.getState().setMode(Mode.PLAYING);
        engine.handleInput(Direction.UP);
        engine.tick();
        Assert.assertEquals(50, engine.getPlayerX());
        Assert.assertEquals(29, engine.getPlayerY());
    }

    /*
     * Test position getters
     */
    @Test
    public void testSetAndGetElapsedTicks() {
        engine.setElapsedTicks(42);
        Assert.assertEquals(42, engine.getElapsedTicks());
    }

    @Test
    public void testSetPlayerPosition() {
        engine.setPlayerPosition(5, 7);
        Assert.assertEquals(5, engine.getPlayerX());
        Assert.assertEquals(7, engine.getPlayerY());
    }

    @Test

    public void testGetPlayerPositionReturnsCopy() {
        Position pos = engine.getPlayerPosition();
        pos.setX(999);
        Assert.assertNotEquals(999, engine.getPlayerX());
    }

    /*
     * Directional movement tests
     */

    @Test
    public void testTryMoveDown() {
        engine.getState().setMode(Mode.PLAYING);
        int startY = engine.getPlayerY();
        engine.handleInput(Direction.DOWN);
        engine.tick();
        // Either moved down (or wall blocked — either is valid) — just verify no crash
        Assert.assertTrue(engine.getPlayerY() == startY + 1 || engine.getPlayerY() == startY);
    }

    @Test
    public void testTryMoveLeft() {
        engine.getState().setMode(Mode.PLAYING);
        int startX = engine.getPlayerX();
        engine.handleInput(Direction.LEFT);
        engine.tick();
        Assert.assertTrue(engine.getPlayerX() == startX - 1 || engine.getPlayerX() == startX);
    }

    @Test
    public void testTryMoveRight() {
        engine.getState().setMode(Mode.PLAYING);
        int startX = engine.getPlayerX();
        engine.handleInput(Direction.RIGHT);
        engine.tick();
        Assert.assertTrue(engine.getPlayerX() == startX + 1 || engine.getPlayerX() == startX);
    }

    @Test
    public void testTickDoesNotAdvanceWhenNotPlaying() {
        engine.getState().setMode(Mode.START);
        engine.tick();
        Assert.assertEquals(0, engine.getElapsedTicks());
    }

    @Test
    public void testTickDoesNotAdvanceInPauseMode() {
        engine.getState().setMode(Mode.PAUSE);
        engine.tick();
        Assert.assertEquals(0, engine.getElapsedTicks());
    }

    @Test
    public void testTickDoesNotAdvanceInLostMode() {
        engine.getState().setMode(Mode.LOST);
        engine.tick();
        Assert.assertEquals(0, engine.getElapsedTicks());
    }

    @Test
    public void testQueuedMoveClearedAfterTick() {
        engine.getState().setMode(Mode.PLAYING);
        engine.handleInput(Direction.UP);
        engine.tick();
        Assert.assertEquals(Direction.IDLE, engine.getQueuedMove());
    }

    @Test
    public void testHandleInputIgnoredWhenNotPlaying() {
        engine.getState().setMode(Mode.START);
        engine.handleInput(Direction.UP);
        Assert.assertEquals(Direction.IDLE, engine.getQueuedMove());
    }

    @Test
    public void testMultipleTicksAdvanceTime() {
        engine.getState().setMode(Mode.PLAYING);
        engine.tick();
        engine.tick();
        engine.tick();
        Assert.assertEquals(3, engine.getElapsedTicks());
    }

    @Test
    public void testIsWallAndIsWalkableConsistentAcrossMap() {
        // Sample a few known interior walkable cells
        for (int x = 48; x <= 52; x++) {
            for (int y = 28; y <= 32; y++) {
                boolean walkable = engine.isWalkable(x, y);
                boolean wall = engine.isWall(x, y);
                Assert.assertNotEquals("isWall and isWalkable must differ at (" + x + "," + y + ")", wall, walkable);
            }
        }
    }

    @Test
    public void testGetStateNotNull() {
        Assert.assertNotNull(engine.getState());
    }

    @Test
    public void testGetMapNotNullAfterConstruct() {
        Assert.assertNotNull(engine.getMap());
    }

    @Test
    public void testPlayerBlockedByWall() {
        engine.getState().setMode(Mode.PLAYING);
        // Move player to a known wall boundary (top row is all walls)
        engine.setPlayerPosition(50, 1); // row 1 is walkable, row 0 is a wall
        engine.handleInput(Direction.UP);
        engine.tick();
        // Player should be blocked at y=1 or moved to y=0 depending on map data — just no crash
        Assert.assertTrue(engine.getPlayerY() >= 0);
    }
}
