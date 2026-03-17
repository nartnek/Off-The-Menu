import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

/**
 * @author nathanomana
 * @author Joshua Tan
 *
 * Holds the tile data for a game level and provides
 * read-only queries for tile types and map dimensions.
 * Added in a separate class to increase modularity for future maps.
 */
public class GameMap {

    // Differentiate the maps by tile types (walls, tiles, spawns)
    private final int[][] mapWalls;
    private final int[][] mapTiles;
    private final int[][] mapSpawns;

    // Priv constructor for factory method that can create specialized map types
    private GameMap(int[][] mapWalls, int[][] mapTiles, int[][] mapSpawns) {
            this.mapWalls = mapWalls;
            this.mapTiles = mapTiles;
            this.mapSpawns = mapSpawns;
    }

    // Enum getters

    public Tiles getTile(int x, int y) {
            return Tiles.fromInt(mapTiles[y][x]);
    }

    public Tiles getWall(int x, int y) {
            return Tiles.fromInt(mapWalls[y][x]);
    }

    public Spawns getSpawn(int x, int y) {
            return Spawns.fromInt(mapSpawns[y][x]);
    }

    // Returns true if (tileX, tileY) is in bounds and not a wall.
    public boolean isWalkable(int tileX, int tileY) {
            return tileX >= 0 && tileX < getWidth()
                            && tileY >= 0 && tileY < getHeight()
                            && mapWalls[tileY][tileX] == 0;
    }

    // Dimension getters (updated for factory method)

    public int getWidth() {
            return mapWalls[0].length;
    }

    public int getHeight() {
            return mapWalls.length;
    }

    // Creates the default level map (100x60) using factory method (updated)
    public static GameMap createDefaultMap() {
        int[][] mapWalls = loadLayer("/maps/mapWalls.txt", 60, 100);
        int[][] mapTiles = loadLayer("/maps/mapTiles.txt", 60, 100);
        int[][] mapSpawns = loadLayer("/maps/mapSpawns.txt", 60, 100);

        return new GameMap(mapWalls, mapTiles, mapSpawns);
    }

    /**
     * Loads a layer of a map from a text file.
     *
     * @param path to the text file holding the map
     * @param height of the map
     * @param width of the map
     * @return
     */
    private static int[][] loadLayer(String path, int height, int width) {
        int[][] map = new int[height][width];

        try (InputStream is = GameMap.class.getResourceAsStream(path)) {
            if (is == null) {
                throw new IllegalArgumentException("Missing resource");
            }

            try (BufferedReader reader = new BufferedReader(new InputStreamReader(is))) {
                for (int y = 0; y < height; y++) {
                    String line = reader.readLine();
                    if (line == null) {
                        throw new IllegalArgumentException("Bad row count");
                    }

                    String[] parts = line.trim().split("\\s+");
                    if (parts.length != width) {
                        throw new IllegalArgumentException("Bad column count");
                    }

                    for (int x = 0; x < width; x++) {
                        map[y][x] = Integer.parseInt(parts[x]);
                    }
                }
            }
        } catch (IOException e) {
            throw new RuntimeException("Failed to load map layer: " + path, e);
        }

        return map;
    }

}
