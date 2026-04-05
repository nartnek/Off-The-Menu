package app;
import org.junit.Test;


import static org.junit.Assert.assertSame;

/**
 * Unit tests for the Spawns enum.
 *
 * @author Joshua Tan
 */
public class SpawnsUnitTest {

    @Test
    public void fromIntReturnsExpectedSpawnTypeForKnownIds() {
        assertSame(Spawns.NOTHING, Spawns.fromInt(0));
        assertSame(Spawns.PLAYER, Spawns.fromInt(1));
        assertSame(Spawns.PIGNPC, Spawns.fromInt(2));
        assertSame(Spawns.TRAP, Spawns.fromInt(3));
        assertSame(Spawns.FARMER, Spawns.fromInt(4));
    }

    @Test(expected = IllegalArgumentException.class)
    public void fromIntRejectsUnknownNegativeId() {
        Spawns.fromInt(-1);
    }

    @Test(expected = IllegalArgumentException.class)
    public void fromIntRejectsUnknownLargeId() {
        Spawns.fromInt(10);
    }
}
