package entity;
import org.junit.Test;
import static org.junit.Assert.*;
import org.mockito.Mockito;

import app.Direction;
import app.Position;
import tile.TileMap;

/**
 * @author nathanomana
 *         Unit tests for MovableEntity.
 *
 *         Tests coordinates handling and simulated tile movement directions.
 */
public class MovableEntityUnitTest {

    // Concrete implementation for testing
    private class TestMovable extends MovableEntity {
        public TestMovable(Position startPos) {
            super(startPos);
        }
        
        public Position getNextPosPublic(Direction d) {
            return nextPos(d);
        }
    }

    @Test
    public void testNextPos() {
        TestMovable entity = new TestMovable(new Position(5, 5));
        
        Position up = entity.getNextPosPublic(Direction.UP);
        assertEquals(5, up.getX());
        assertEquals(4, up.getY());

        Position down = entity.getNextPosPublic(Direction.DOWN);
        assertEquals(5, down.getX());
        assertEquals(6, down.getY());

        Position left = entity.getNextPosPublic(Direction.LEFT);
        assertEquals(4, left.getX());
        assertEquals(5, left.getY());

        Position right = entity.getNextPosPublic(Direction.RIGHT);
        assertEquals(6, right.getX());
        assertEquals(5, right.getY());

        Position idle = entity.getNextPosPublic(Direction.IDLE);
        assertEquals(5, idle.getX());
        assertEquals(5, idle.getY());
    }

    @Test(expected = IllegalArgumentException.class)
    public void testTryMove_NullDirection() {
        TestMovable entity = new TestMovable(new Position(5, 5));
        TileMap map = Mockito.mock(TileMap.class);
        entity.tryMove(null, map);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testTryMove_NullTileMap() {
        TestMovable entity = new TestMovable(new Position(5, 5));
        entity.tryMove(Direction.UP, null);
    }

    @Test
    public void testTryMove_Idle() {
        TestMovable entity = new TestMovable(new Position(5, 5));
        TileMap map = Mockito.mock(TileMap.class);
        assertFalse(entity.tryMove(Direction.IDLE, map));
    }

    @Test
    public void testTryMove_ValidMove() {
        TestMovable entity = new TestMovable(new Position(5, 5));
        TileMap map = Mockito.mock(TileMap.class);
        
        Mockito.when(map.isInBounds(Mockito.any())).thenReturn(true);
        Mockito.when(map.isWall(Mockito.any())).thenReturn(false);

        assertTrue(entity.tryMove(Direction.UP, map));
        assertEquals(4, entity.getPos().getY());
    }

    @Test
    public void testTryMove_OutOfBounds() {
        TestMovable entity = new TestMovable(new Position(5, 5));
        TileMap map = Mockito.mock(TileMap.class);
        
        Mockito.when(map.isInBounds(Mockito.any())).thenReturn(false);

        assertFalse(entity.tryMove(Direction.UP, map));
        assertEquals(5, entity.getPos().getY()); // Position should not change
    }

    @Test
    public void testTryMove_Wall() {
        TestMovable entity = new TestMovable(new Position(5, 5));
        TileMap map = Mockito.mock(TileMap.class);
        
        Mockito.when(map.isInBounds(Mockito.any())).thenReturn(true);
        Mockito.when(map.isWall(Mockito.any())).thenReturn(true);

        assertFalse(entity.tryMove(Direction.UP, map));
        assertEquals(5, entity.getPos().getY()); // Position should not change
    }
}
