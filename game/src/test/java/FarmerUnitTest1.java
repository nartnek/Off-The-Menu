import org.junit.Test;
import static org.junit.Assert.*;

/**
 * unit tests for the Farmer class.
 *
 *these tests verify:
 *initialization of farmer state
 *position updates and movement
 *direction changes
 *behavior consistency
 */
public class FarmerUnitTest1 {

    /**
     *initializes position and default state.
     */
    @Test
    public void constructorInitializesFields() {
        /**
         * observed that:
         * no getter-setter methods for directionradius
         */
        Farmer farmer = new Farmer(5, 6, 7);

        assertNotNull(farmer);
        assertEquals(5, farmer.getX());
        assertEquals(6, farmer.getY());
        assertEquals(Direction.DOWN,farmer.getFacing()); //err

    }

}