package tile;
import org.junit.Test;


import static org.junit.Assert.*;
import java.awt.image.BufferedImage;

/**
 * @author nathanomana
 *         Unit tests for TileManager.
 *
 *         Tests singleton properties and fetching valid tile/collision info.
 */
public class TileManagerUnitTest {
    @Test
    public void testGetInstance() {
        TileManager instance1 = TileManager.getInstance();
        TileManager instance2 = TileManager.getInstance();
        assertNotNull(instance1);
        assertSame("GetInstance should return the same singleton instance", instance1, instance2);
    }

    @Test
    public void testTileProperties() {
        TileManager tm = TileManager.getInstance();
        
        BufferedImage img = tm.getTileImage(0);
        assertNotNull("Image for tile 0 should not be null", img);
        
        Boolean col = tm.checkTileCollision(0);
        assertNotNull("Collision for tile 0 should not be null", col);
    }
}
