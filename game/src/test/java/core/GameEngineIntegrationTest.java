package app;
import org.junit.Test;
import core.GameEngine;



import static org.junit.Assert.*;

/**
 * unit test for GameEngine.java class
 * checks if the initialized GameEngine has the correct start values.
 */
public class GameEngineIntegrationTest {
    /**
     * check constructor.
     */
    @Test
    public void constructorInitializesDefaults() {
        GameEngine engine = new GameEngine();

        assertEquals(60, engine.getTicksPerSecond());
        assertEquals(50, engine.getPlayerX());
        assertEquals(30, engine.getPlayerY());
        assertEquals(Direction.IDLE, engine.getQueuedMove());
        assertEquals(0, engine.getElapsedTicks());
        assertEquals(Mode.START, engine.getState().getMode());
    }

    /**
     * handle idle situation when the player is not moving
     */
    @Test
    public void handleInputIgnoredWhenGameNotPlaying() {
        GameEngine engine = new GameEngine();

        engine.handleInput(Direction.LEFT);

        assertEquals(Direction.IDLE, engine.getQueuedMove());
    }

    /**
     *
     */
    @Test
    public void tickDoesNothingWhenGameNotPlaying() {
        GameEngine engine = new GameEngine();

        engine.handleInput(Direction.RIGHT);
        engine.tick();

        assertEquals(50, engine.getPlayerX());
        assertEquals(30, engine.getPlayerY());
        assertEquals(0, engine.getElapsedTicks());
    }

    @Test
    public void tickConsumesQueuedMoveWhilePlaying() {
        GameEngine engine = new GameEngine();
        engine.getState().setMode(Mode.PLAYING);
        int startX = engine.getPlayerX();
        int startY = engine.getPlayerY();

        Direction move = findWalkableMove(engine);
        engine.handleInput(move);
        engine.tick();

        assertEquals(Direction.IDLE, engine.getQueuedMove());
        assertEquals(1, engine.getElapsedTicks());
        assertNotEquals(startX + ":" + startY, engine.getPlayerX() + ":" + engine.getPlayerY());
    }

    @Test
    public void getPlayerPositionReturnsDefensiveCopy() {
        GameEngine engine = new GameEngine();

        Position copy = engine.getPlayerPosition();
        copy.setX(999);
        copy.setY(999);

        assertEquals(50, engine.getPlayerX());
        assertEquals(30, engine.getPlayerY());
    }

    @Test
    public void setPlayerPositionUpdatesCoordinates() {
        GameEngine engine = new GameEngine();

        engine.setPlayerPosition(10, 11);

        assertEquals(10, engine.getPlayerX());
        assertEquals(11, engine.getPlayerY());
    }

    /**
     * helper function
     * @param engine
     * @return a walkable direction
     */
    private Direction findWalkableMove(GameEngine engine) {
        int x = engine.getPlayerX();
        int y = engine.getPlayerY();

        if (engine.isWalkable(x, y - 1)) {
            return Direction.UP;
        }
        if (engine.isWalkable(x, y + 1)) {
            return Direction.DOWN;
        }
        if (engine.isWalkable(x - 1, y)) {
            return Direction.LEFT;
        }
        if (engine.isWalkable(x + 1, y)) {
            return Direction.RIGHT;
        }

        fail("no walkable tile found around the default player spawn.");
        return Direction.IDLE;
    }
}
