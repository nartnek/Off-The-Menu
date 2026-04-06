package app;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import core.GameMap;

import tile.Tiles;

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

    @Test
    public void testWallCellIsNotWalkable() {
        // Border cells (row 0 or col 0) are always walls in the default map
        Assert.assertFalse("Top-left corner should be a wall", map.isWalkable(0, 0));
    }

    @Test
    public void testWallAtTopRow() {
        // The top row should have at least some walls (border cells)
        int wallCount = 0;
        for (int col = 0; col < map.getWidth(); col++) {
            if (!map.isWalkable(col, 0)) wallCount++;
        }
        Assert.assertTrue("Top row should have at least one wall cell", wallCount > 0);
    }

    @Test
    public void testWallAtBottomRow() {
        int lastRow = map.getHeight() - 1;
        int wallCount = 0;
        for (int col = 0; col < map.getWidth(); col++) {
            if (!map.isWalkable(col, lastRow)) wallCount++;
        }
        Assert.assertTrue("Bottom row should have at least one wall cell", wallCount > 0);
    }

    @Test
    public void testWallAtLeftColumn() {
        for (int row = 0; row < map.getHeight(); row++) {
            Assert.assertFalse("Left col row " + row + " should be a wall", map.isWalkable(0, row));
        }
    }

    @Test
    public void testWallAtRightColumn() {
        int lastCol = map.getWidth() - 1;
        for (int row = 0; row < map.getHeight(); row++) {
            Assert.assertFalse("Right col row " + row + " should be a wall", map.isWalkable(lastCol, row));
        }
    }

    @Test
    public void testGetSpawnReturnsKnownType() {
        // We can read every cell and confirm a valid Spawns value is returned
        for (int row = 0; row < map.getHeight(); row++) {
            for (int col = 0; col < map.getWidth(); col++) {
                Spawns s = map.getSpawn(col, row);
                Assert.assertNotNull("Spawn at (" + col + "," + row + ") should not be null", s);
            }
        }
    }

    @Test
    public void testPlayerSpawnExistsOnMap() {
        boolean found = false;
        outer: for (int row = 0; row < map.getHeight(); row++) {
            for (int col = 0; col < map.getWidth(); col++) {
                if (map.getSpawn(col, row) == Spawns.PLAYER) {
                    found = true;
                    break outer;
                }
            }
        }
        Assert.assertTrue("Map should have at least one PLAYER spawn", found);
    }

    @Test
    public void testPigNPCSpawnExistsOnMap() {
        boolean found = false;
        outer: for (int row = 0; row < map.getHeight(); row++) {
            for (int col = 0; col < map.getWidth(); col++) {
                if (map.getSpawn(col, row) == Spawns.PIGNPC) {
                    found = true;
                    break outer;
                }
            }
        }
        Assert.assertTrue("Map should have at least one PIGNPC spawn", found);
    }

    @Test
    public void testGetTileForEveryCell() {
        // Exercises getTile for all cells — ensures the path through Tiles.fromInt is
        // fully hit
        for (int row = 0; row < map.getHeight(); row++) {
            for (int col = 0; col < map.getWidth(); col++) {
                Tiles t = map.getTile(col, row);
                Assert.assertNotNull(t);
            }
        }
    }

    @Test
    public void testGetWallForEveryCell() {
        for (int row = 0; row < map.getHeight(); row++) {
            for (int col = 0; col < map.getWidth(); col++) {
                Tiles w = map.getWall(col, row);
                Assert.assertNotNull(w);
            }
        }
    }

    @Test
    public void testMultipleWalkableCellsInCentre() {
        // Check a 5x5 block around the centre — at least some should be walkable
        int walkable = 0;
        for (int row = 28; row <= 32; row++) {
            for (int col = 48; col <= 52; col++) {
                if (map.isWalkable(col, row))
                    walkable++;
            }
        }
        Assert.assertTrue("Some cells in the map centre should be walkable", walkable > 0);
    }

}
