import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

/**
 * @author nathanomana
 *         Unit tests for GameMap.
 *
 *         Tests map dimensions, walkability, and tile/wall/spawn queries.
 */
public class GameMapUnitTest {

    private GameMap map;

    @Before
    public void setUp() {
        map = GameMap.createDefaultMap();
    }

    // Default map is 100 wide x 60 tall
    @Test
    public void testMapWidth() {
        Assert.assertEquals("Map width should be 100", 100, map.getWidth());
    }

    @Test
    public void testMapHeight() {
        Assert.assertEquals("Map height should be 60", 60, map.getHeight());
    }

    @Test
    public void testCentreIsWalkable() {
        Assert.assertTrue("Tile (50, 30) should be walkable", map.isWalkable(50, 30));
    }

    @Test
    public void testOutOfBoundsIsNotWalkable() {
        Assert.assertFalse(map.isWalkable(-1, 0));
        Assert.assertFalse(map.isWalkable(0, -1));
        Assert.assertFalse(map.isWalkable(100, 0));
        Assert.assertFalse(map.isWalkable(0, 60));
    }

    @Test
    public void testGetTileReturnsNonNull() {
        Assert.assertNotNull(map.getTile(50, 30));
    }

    @Test
    public void testGetWallReturnsNonNull() {
        Assert.assertNotNull(map.getWall(0, 0));
    }

    @Test
    public void testGetSpawnReturnsNonNull() {
        Assert.assertNotNull(map.getSpawn(0, 0));
    }

    // Factory method should always produce an independent map
    @Test
    public void testCreateDefaultMapNotNull() {
        Assert.assertNotNull(GameMap.createDefaultMap());
    }

    @Test
    public void testTwoDefaultMapsHaveSameDimensions() {
        GameMap map2 = GameMap.createDefaultMap();
        Assert.assertEquals(map.getWidth(), map2.getWidth());
        Assert.assertEquals(map.getHeight(), map2.getHeight());
    }

    /*
     * Additional boundary and query tests
     */

    @Test
    public void testCornerTopLeftIsNotWalkable() {
        // (0,0) is a wall tile in the default map
        Assert.assertFalse(map.isWalkable(0, 0));
    }

    @Test
    public void testCornerBottomRightIsNotWalkable() {
        Assert.assertFalse(map.isWalkable(99, 59));
    }

    @Test
    public void testExactlyOnMaxWidthIsNotWalkable() {
        Assert.assertFalse(map.isWalkable(100, 30));
    }

    @Test
    public void testExactlyOnMaxHeightIsNotWalkable() {
        Assert.assertFalse(map.isWalkable(50, 60));
    }

    @Test
    public void testNegativeXIsNotWalkable() {
        Assert.assertFalse(map.isWalkable(-5, 30));
    }

    @Test
    public void testNegativeYIsNotWalkable() {
        Assert.assertFalse(map.isWalkable(50, -5));
    }

    @Test
    public void testGetTileCanReturnValueForEveryCorner() {
        Assert.assertNotNull(map.getTile(0, 0));
        Assert.assertNotNull(map.getTile(99, 0));
        Assert.assertNotNull(map.getTile(0, 59));
        Assert.assertNotNull(map.getTile(99, 59));
    }

    @Test
    public void testGetWallCanReturnValueForEveryCorner() {
        Assert.assertNotNull(map.getWall(0, 0));
        Assert.assertNotNull(map.getWall(99, 59));
    }

    @Test
    public void testGetSpawnForCentre() {
        Assert.assertNotNull(map.getSpawn(50, 30));
    }

    @Test
    public void testWidthAndHeightArePositive() {
        Assert.assertTrue(map.getWidth() > 0);
        Assert.assertTrue(map.getHeight() > 0);
    }

}
