import org.junit.Assert;
import org.junit.Test;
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
        Assert.assertEquals(25, engine.getTicksPerSecond());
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

}
