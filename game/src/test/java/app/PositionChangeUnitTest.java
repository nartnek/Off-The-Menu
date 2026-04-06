package app;
import org.junit.Test;


import static org.junit.Assert.*;

/**
 * Unit tests for the Position class.
 *
 * these tests verify:
 * initialization of coordinates
 *  setter behavior
 */
public class PositionChangeUnitTest {

    /**
     * correctly initializes x and y values.
     */
    @Test
    public void constructorInitializesCoordinates() {
        Position pos = new Position(5, 7);

        assertEquals(5, pos.getX());
        assertEquals(7, pos.getY());
    }

    /**
     *correctly updates the x coordinate.
     */
    @Test
    public void setXUpdatesValue() {
        Position pos = new Position(0, 0);

        pos.setX(10);

        assertEquals(10, pos.getX());
    }

    /**
     *correctly updates the y coordinate.
     */
    @Test
    public void setYUpdatesValue() {
        Position pos = new Position(0, 0);

        pos.setY(15);

        assertEquals(15, pos.getY());
    }

    /**
     * Verifies that setPosition updates both x and y coordinates together.
     */
    @Test
    public void setPositionBothCoordinates() {
        Position pos = new Position(1, 1);

        pos.setX(8);
        pos.setY(9);

        assertEquals(8, pos.getX());
        assertEquals(9, pos.getY());
    }

    /**
     * Ensures that updating one coordinate does not affect the other.
     */
    @Test
    public void updatingOneCoordinate() {
        Position pos = new Position(3, 4);

        pos.setX(20);

        assertEquals(20, pos.getX());
        assertEquals(4, pos.getY());
    }
}