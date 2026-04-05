import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.image.BufferedImage;

/**
 * @author nathanomana
 *         Handles the rendering operations for the GamePanel.
 *         Decoupled from the main GamePanel class to improve cohesion
 *         and separate the concerns of game loop management from drawing.
 */
public class GameRenderer {
    private final GamePanel panel;

    /**
     * Initializes the GameRenderer with a reference to the main GamePanel.
     *
     * @param panel the GamePanel containing game components and state
     */
    public GameRenderer(GamePanel panel) {
        this.panel = panel;
    }

    /**
     * Calculates the camera offset position to ensure the player remains centered
     * on the screen, bounds checking against the edges of the map.
     *
     * @return a Position object representing the (x, y) translation for the camera
     */
    public Position calculateCameraOffset() {
        Position playerPos = panel.getEngine().getPlayerPosition();

        int cameraX = (playerPos.getX() * GamePanel.TILE_SIZE) - (GamePanel.BASE_WIDTH / 2) + (GamePanel.TILE_SIZE / 2);
        int cameraY = (playerPos.getY() * GamePanel.TILE_SIZE) - (GamePanel.BASE_HEIGHT / 2) + (GamePanel.TILE_SIZE / 2);

        int worldWidth = panel.getEngine().getMapWidth() * GamePanel.TILE_SIZE;
        int worldHeight = panel.getEngine().getMapHeight() * GamePanel.TILE_SIZE;

        cameraX = Math.max(0, Math.min(cameraX, worldWidth - GamePanel.BASE_WIDTH));
        cameraY = Math.max(0, Math.min(cameraY, worldHeight - GamePanel.BASE_HEIGHT));

        return new Position(cameraX, cameraY);
    }

    /**
     * Renders all active entities within the current level.
     * Includes NPCs, traps, bonus rewards, and enemies.
     *
     * @param g2 the Graphics2D context to draw onto
     */
    public void drawEntities(Graphics2D g2) {
        if (panel.level == null) return;

        Position playerPos = panel.getEngine().getPlayerPosition();

        for (OBJ_Pig pig : panel.level.getPigNPCs()) {
            pig.draw(g2, panel);
        }
        for (OBJ_Trap trap : panel.level.getTraps()) {
            trap.draw(g2, panel);
        }
        for (OBJ_Wheat wheat : panel.level.getBonusRewards()) {
            wheat.draw(g2, panel);
        }
        for (Farmer farmer : panel.level.getFarmers()) {
            farmer.draw(g2, panel, playerPos);
        }
    }

    /**
     * Draws the ground and wall tiles that make up the game world map.
     * Optimizes rendering by only drawing tiles visible within the camera's viewport.
     *
     * @param g2  the Graphics2D context to draw onto
     * @param cam the current camera offset position
     */
    public void drawMap(Graphics2D g2, Position cam) {
        GameMap map = panel.getEngine().getMap();

        int renderPadding = 2;
        int startCol = Math.max(0, (cam.getX() / GamePanel.TILE_SIZE) - renderPadding);
        int startRow = Math.max(0, (cam.getY() / GamePanel.TILE_SIZE) - renderPadding);
        int endCol = Math.min(startCol + GamePanel.SCREEN_COLS + 1 + (renderPadding * 2), panel.getEngine().getMapWidth());
        int endRow = Math.min(startRow + GamePanel.SCREEN_ROWS + 1 + (renderPadding * 2), panel.getEngine().getMapHeight());

        for (int row = startRow; row < endRow; row++) {
            for (int col = startCol; col < endCol; col++) {
                int x = col * GamePanel.TILE_SIZE;
                int y = row * GamePanel.TILE_SIZE;

                g2.drawImage(panel.getGrassTile(), x, y, GamePanel.TILE_SIZE, GamePanel.TILE_SIZE, panel);

                Tiles groundTile = map.getTile(col, row);
                if (groundTile != null && groundTile.image != null) {
                    drawMapTile(g2, groundTile, x, y);
                }

                Tiles wallTile = map.getWall(col, row);
                boolean hasVisualWallTile = groundTile != null && groundTile.hasCollision();
                if (wallTile != null && wallTile.getId() != 0 && !hasVisualWallTile) {
                    Image img = Tiles.FENCE_000.image;
                    if (img != null) {
                        g2.drawImage(img, x, y, GamePanel.TILE_SIZE, GamePanel.TILE_SIZE, panel);
                    }
                }
            }
        }
    }

    /**
     * Handles updating player sprite cycling and rendering the player character's appropriate directional sprite.
     *
     * @param g2                 the Graphics2D context to draw onto
     * @param ticksSinceLastMove ticks passed since the player last triggered movement
     */
    public void drawPlayer(Graphics2D g2, int ticksSinceLastMove) {
        Position pos = panel.getEngine().getPlayerPosition();
        int x = pos.getX() * GamePanel.TILE_SIZE;
        int y = pos.getY() * GamePanel.TILE_SIZE;

        PlayInput playInput = (PlayInput) panel.inputM.getPlayInput();
        if (playInput.up || playInput.down || playInput.left || playInput.right) {
            if (playInput.up) panel.player.direction = "up";
            else if (playInput.down) panel.player.direction = "down";
            else if (playInput.left) panel.player.direction = "left";
            else if (playInput.right) panel.player.direction = "right";

            if (ticksSinceLastMove == 0) {
                if (panel.player.spriteNum == 1) panel.player.spriteNum = 2;
                else if (panel.player.spriteNum == 2) panel.player.spriteNum = 3;
                else panel.player.spriteNum = 1;
            }
        }

        BufferedImage image = null;
        switch (panel.player.direction) {
            case "up":
                image = (panel.player.spriteNum == 1) ? panel.player.up1 : (panel.player.spriteNum == 2) ? panel.player.up2 : panel.player.up3;
                break;
            case "down":
                image = (panel.player.spriteNum == 1) ? panel.player.down1 : (panel.player.spriteNum == 2) ? panel.player.down2 : panel.player.down3;
                break;
            case "left":
                image = (panel.player.spriteNum == 1) ? panel.player.left1 : (panel.player.spriteNum == 2) ? panel.player.left2 : panel.player.left3;
                break;
            case "right":
                image = (panel.player.spriteNum == 1) ? panel.player.right1 : (panel.player.spriteNum == 2) ? panel.player.right2 : panel.player.right3;
                break;
        }

        if (image != null) {
            g2.drawImage(image, x, y, GamePanel.TILE_SIZE, GamePanel.TILE_SIZE, null);
        } else {
            g2.setColor(Color.WHITE);
            g2.fillRect(x, y, GamePanel.TILE_SIZE, GamePanel.TILE_SIZE);
        }
    }

    /**
     * Draws an individual map tile. If the structure is larger than a standard 1x1 tile,
     * it correctly offsets the drawing position so it anchors from the bottom-right.
     *
     * @param g2   the Graphics2D context
     * @param tile the Tile enum value representing the tile visual
     * @param x    the x-coordinate to draw at
     * @param y    the y-coordinate to draw at
     */
    private void drawMapTile(Graphics2D g2, Tiles tile, int x, int y) {
        if (isLargeStructureTile(tile)) {
            int drawX = x - (tile.image.getWidth() - GamePanel.TILE_SIZE);
            int drawY = y - (tile.image.getHeight() - GamePanel.TILE_SIZE);
            g2.drawImage(tile.image, drawX, drawY, panel);
            return;
        }

        g2.drawImage(tile.image, x, y, GamePanel.TILE_SIZE, GamePanel.TILE_SIZE, panel);
    }

    /**
     * Checks if a tile is considered a large multi-tile structure.
     *
     * @param tile the Tile to evaluate
     * @return true if the tile is a large structure (e.g., Barnhouse), false otherwise
     */
    private boolean isLargeStructureTile(Tiles tile) {
        return tile == Tiles.BARNHOUSE_CLOSED
                || tile == Tiles.BARNHOUSE_OPEN
                || tile == Tiles.HOUSE;
    }
}
