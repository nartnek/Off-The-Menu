package entity;
import org.junit.Test;

import app.Position;

import static org.junit.Assert.*;

/**
 * @author nathanomana
 *         Unit tests for Entity.
 *
 *         Tests base positional attributes and getters/setters.
 */
public class EntityUnitTest {

    // Concrete implementation for testing
    private class TestEntity extends Entity {
        public TestEntity(Position startPos) {
            super(startPos);
        }
        
        public void testSetPos(Position pos) {
            setPos(pos);
        }
    }

    @Test
    public void testConstructor_ValidPosition() {
        Position pos = new Position(5, 10);
        TestEntity entity = new TestEntity(pos);
        assertEquals(pos, entity.getPos());
    }

    @Test(expected = IllegalArgumentException.class)
    public void testConstructor_NullPosition() {
        new TestEntity(null);
    }

    @Test
    public void testSetPos_ValidPosition() {
        TestEntity entity = new TestEntity(new Position(0, 0));
        Position newPos = new Position(3, 4);
        entity.testSetPos(newPos);
        assertEquals(newPos, entity.getPos());
    }

    @Test(expected = IllegalArgumentException.class)
    public void testSetPos_NullPosition() {
        TestEntity entity = new TestEntity(new Position(0, 0));
        entity.testSetPos(null);
    }
}
