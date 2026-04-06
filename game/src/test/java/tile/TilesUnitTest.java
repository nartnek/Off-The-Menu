package tile;
import org.junit.Test;


import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;

/**
 * Unit tests for the Tiles enum.
 *
 * @author Joshua Tan
 */
public class TilesUnitTest {

    @Test
    public void fromIntReturnsExpectedTileForKnownIds() {
        assertSame(Tiles.ENVIRONMENT_001, Tiles.fromInt(0));
        assertSame(Tiles.FENCE_000, Tiles.fromInt(22));
        assertSame(Tiles.TRAP_ELECTRIC_FENCE, Tiles.fromInt(42));
        assertSame(Tiles.HOUSE, Tiles.fromInt(45));
    }

    @Test
    public void gettersExposeConfiguredMetadata() {
        assertEquals(0, Tiles.ENVIRONMENT_001.getId());
        assertEquals("tile_environment_001.png", Tiles.ENVIRONMENT_001.getImageName());
        assertFalse(Tiles.ENVIRONMENT_001.hasCollision());

        assertEquals(22, Tiles.FENCE_000.getId());
        assertEquals("tile_fence_000.png", Tiles.FENCE_000.getImageName());
        assertTrue(Tiles.FENCE_000.hasCollision());

        assertEquals(43, Tiles.BARNHOUSE_CLOSED.getId());
        assertEquals("barnhouse.png", Tiles.BARNHOUSE_CLOSED.getImageName());
        assertTrue(Tiles.BARNHOUSE_CLOSED.hasCollision());
    }

    @Test(expected = IllegalArgumentException.class)
    public void fromIntRejectsUnknownNegativeId() {
        Tiles.fromInt(-1);
    }

    @Test(expected = IllegalArgumentException.class)
    public void fromIntRejectsUnknownLargeId() {
        Tiles.fromInt(999);
    }
}
