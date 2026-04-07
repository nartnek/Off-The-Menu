package object;
import org.junit.Test;

import entity.PlayerPig;

import static org.junit.Assert.*;

/**
 * @author nimarad
 * Unit tests for the OBJ_Pig class.
 *
 * default initialization
 * world position assignment
 * pickup behavior
 * removal behavior
 */
public class Obj_PigTest {

    /**
     * checks that the default constructor
     */
    @Test
    public void constructorInitializesDefaults() {
        OBJ_Pig pig = new OBJ_Pig();

        assertTrue(pig.collision);
        assertEquals("Pig", pig.name);
        assertNotNull(pig.sound);
    }

    /**
     * tests that the positioned constructor correctly
     */
    @Test
    public void constructorWithCoordinatesSetsPosition() {
        OBJ_Pig pig = new OBJ_Pig(7, 9);

        assertEquals(7, pig.worldX);
        assertEquals(9, pig.worldY);
    }

    /**
     * checks that pickUp() rescues one pig for the player and removes the pig object from the world.
     */
    @Test
    public void pickUpRescuesPigAndRemovesObject() {
        PlayerPig player = new PlayerPig(3, 3, 32);
        OBJ_Pig pig = new OBJ_Pig(4, 5);

        pig.pickUp(player);

        assertEquals(1, player.getPigsRescued());
        assertEquals(-9999, pig.worldX);
        assertEquals(-9999, pig.worldY);
        assertNull(pig.image);
    }

    /**
     * checks that pickUp() does nothing when player is null.
     */
    @Test
    public void pickUpWithNullPlayerDoesNothing() {
        OBJ_Pig pig = new OBJ_Pig(2, 3);

        pig.pickUp(null);

        assertEquals(2, pig.worldX);
        assertEquals(3, pig.worldY);
        assertNotNull(pig.image);
    }

    /**
     * tests that remove() moves the pig off-ma and clears its image.
     */
    @Test
    public void removeClearsPigState() {
        OBJ_Pig pig = new OBJ_Pig(1, 1);

        pig.remove();

        assertEquals(-9999, pig.worldX);
        assertEquals(-9999, pig.worldY);
        assertNull(pig.image);
    }

    /**
     * checks that pickup does not increase rescued count once the player's rescue goal has already been met.
     */
    @Test
    public void pickUpDoesNotIncreaseRescueCountPastGoal() {
        PlayerPig player = new PlayerPig(3, 1, 32);
        OBJ_Pig pig1 = new OBJ_Pig(1, 1);
        OBJ_Pig pig2 = new OBJ_Pig(2, 2);

        pig1.pickUp(player);
        pig2.pickUp(player);

        assertEquals(1, player.getPigsRescued());
        assertTrue(player.hasMetRescueGoal());
        assertEquals(-9999, pig2.worldX);
        assertEquals(-9999, pig2.worldY);
        assertNull(pig2.image);
    }
}