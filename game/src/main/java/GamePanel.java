
/**
 * @author nathanomana
 * @author Ken Tran
 * The game panel handles rendering and runs the game loop in its own thread.
 * Draws the game world to an off-screen buffer at base resolution,
 * then scales it up to the window size for crisp pixel art.
 */

import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.awt.RenderingHints;
import java.io.IOException;
import javax.imageio.ImageIO;

public class GamePanel extends JPanel implements Runnable {

    // Display Constants

    // Size of each tile in pixels
    public static final int TILE_SIZE = 32;

    // Number of tiles visible on screen
    public static final int SCREEN_COLS = 24;
    public static final int SCREEN_ROWS = 14;

    // Internal render resolution
    public static final int BASE_WIDTH = TILE_SIZE * SCREEN_COLS; // 768
    public static final int BASE_HEIGHT = TILE_SIZE * SCREEN_ROWS; // 448

    // Actual window size on the monitor (scaled up from base)
    public static final int SCREEN_WIDTH = 1280;
    public static final int SCREEN_HEIGHT = 720;

    // Instance Fields
    private final GameEngine engine;
    private final KeyHandler keyH; // will be replaced my InputManager
    private final BufferedImage frameBuffer;
    private Image playerImage;
    public InputManager inputM = new InputManager(this);
    public InterfaceManager uiM = new InterfaceManager(this);
    public StateManager stateM = new StateManager(this);
    public PlayerPig player = new PlayerPig(3, 3);
    public Level level;

    // Map Tiles
    private Image grassTile;
    private Image wallTile;

    // Aliases for Ken's screen classes
    public int screenWidth = SCREEN_WIDTH;
    public int screenHeight = SCREEN_HEIGHT;
    public int tileSize = TILE_SIZE;
    public float scale = 1.0f;
    public int remainingPig = 0;

    private TexturePaint grassTexturePaint;
    private Thread gameThread;
    private boolean running;

    // Constructor
    public GamePanel() {
        this.setPreferredSize(new Dimension(SCREEN_WIDTH, SCREEN_HEIGHT));
        this.setBackground(Color.BLACK);
        this.setDoubleBuffered(true);
        this.setFocusable(true);

        this.keyH = new KeyHandler();
//        this.addKeyListener(keyH);

        // Register Ken's initial input listener (TitleInput)
        this.addKeyListener(inputM.getCurrentInput());

        this.frameBuffer = new BufferedImage(BASE_WIDTH, BASE_HEIGHT, BufferedImage.TYPE_INT_ARGB);

//        //rendering
//        if (grassTile instanceof BufferedImage) {
//            grassTexturePaint = new TexturePaint((BufferedImage) grassTile, new Rectangle(0, 0, TILE_SIZE, TILE_SIZE));
//        }


        for (Tiles tile : Tiles.values()) {
            try {
                String path = "/tiles/" + tile.getImageName();
                tile.image = ImageIO.read(getClass().getResourceAsStream(path));
            } catch (Exception e) {
            }
        }

        this.grassTile = Tiles.ENVIRONMENT_005.image;
        this.wallTile = Tiles.FENCE_000.image;

        // Load player sprite
        try {
            this.playerImage = ImageIO.read(getClass().getResourceAsStream("/pigMC/entity_pig_mc_walk_down_01.png"));
        } catch (IOException | IllegalArgumentException e) {
            e.printStackTrace();
            System.err.println("Could not load player sprite.");
        }

        this.engine = new GameEngine();
    }

    public GameEngine getEngine() {
        return engine;
    }

    // Starts the game loop in a new thread
    public void startGame() {
        this.level = new Level(player);
        this.level.spawnEntities(engine.getMap(), this);
        running = true;
        gameThread = new Thread(this);
        gameThread.start();
    }

    /**
     * Stores the size of the users computer screen and sets the game to fullscreen mode.
     */
    public void setFullScreen() {
        GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
        GraphicsDevice gd = ge.getDefaultScreenDevice();

        // Get the JFrame that contains this panel
        JFrame window = (JFrame) SwingUtilities.getWindowAncestor(this);
        gd.setFullScreenWindow(window);

        screenWidth = window.getWidth();
        screenHeight = window.getHeight();

        scale = 4.0f;
        tileSize = (int)(TILE_SIZE * scale); // multiply from original constant, not current tileSize

        uiM.resetPlayScreen();
//        player.resetLevelState(3);
    }

    public void setWindowScreen() {
        if (!GraphicsEnvironment.isHeadless()) {
            GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
            GraphicsDevice gd = ge.getDefaultScreenDevice();
            gd.setFullScreenWindow(null);
        }

        scale = 1.0f;
        tileSize = TILE_SIZE;
        screenWidth = SCREEN_WIDTH;
        screenHeight = SCREEN_HEIGHT;

        uiM.resetPlayScreen();
//        player.resetLevelState(3);
    }


    // Game Loop
    @Override
    public void run() {
        double drawInterval = 1_000_000_000.0 / engine.getTicksPerSecond();
        double delta = 0;
        long lastTime = System.nanoTime();

        while (running) {
            long currentTime = System.nanoTime();
            delta += (currentTime - lastTime) / drawInterval;
            lastTime = currentTime;

            if (delta >= 1) {
                pollInput();

                if (stateM.getCurrentState() != StateManager.gameState.PAUSE) {
                    engine.tick();

                    if (engine.getState().getMode() == Mode.PLAYING && level != null) {
                        level.update(engine, engine.getMap());
                    }
                }

                repaint();
                delta--;
            }
        }
    }

    private int ticksSinceLastMove = 0;


    //Perhaps move into own abstract movement class

    // Reads the current state of the KeyHandler and forwards
    // the active direction to the engine as a queued move
    private void pollInput() {
        Mode currentMode = engine.getState().getMode();

        // Ken's InputManager handles the START screen now.
        // We only process movement if we are actually PLAYING.
        if (currentMode != Mode.PLAYING) {
            return;
        }

        ticksSinceLastMove++;
        if (ticksSinceLastMove < 8) {
            return;
        }

        PlayInput playInput = (PlayInput) inputM.getPlayInput();

        if (playInput.up || playInput.down || playInput.left || playInput.right) {
            if (playInput.up) engine.handleInput(Direction.UP);
            else if (playInput.down) engine.handleInput(Direction.DOWN);
            else if (playInput.left) engine.handleInput(Direction.LEFT);
            else if (playInput.right) engine.handleInput(Direction.RIGHT);
            ticksSinceLastMove = 0;
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Mode currentMode = engine.getState().getMode();
        if (currentMode == Mode.START) {
            if (stateM.getCurrentState() != StateManager.gameState.TITLE) {
                stateM.setCurrentState(StateManager.gameState.TITLE);
            }
            uiM.draw((Graphics2D) g);
        } else {
            Graphics2D g2 = (Graphics2D) g;
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_OFF);
            g2.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_NEAREST_NEIGHBOR);

            // Scale to fill the screen
            double scaleX = (double) SCREEN_WIDTH / BASE_WIDTH;
            double scaleY = (double) SCREEN_HEIGHT / BASE_HEIGHT;
            g2.scale(scaleX, scaleY);

            // Calculate camera once, reuse everywhere
            Position cam = calculateCameraOffset();
            g2.translate(-cam.getX(), -cam.getY());

            drawMap(g2, cam);

            if (level != null) {
                drawEntities(g2);
            }

            drawPlayer(g2);

            // Reset translation and scale before drawing UI
            g2.translate(cam.getX(), cam.getY());
            g2.scale(1.0 / scaleX, 1.0 / scaleY);

            uiM.draw(g2);
        }
    }
    private void renderToBuffer() {
        Graphics2D g2 = frameBuffer.createGraphics();

        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_OFF);
        g2.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_NEAREST_NEIGHBOR);

        g2.setColor(new Color(60, 150, 60));
        g2.fillRect(0, 0, BASE_WIDTH, BASE_HEIGHT);

        Position cameraOffset = calculateCameraOffset();
        g2.translate(-cameraOffset.getX(), -cameraOffset.getY());

//        drawMap(g2, cam);

        if (level != null) {
            drawEntities(g2);
        }

        drawPlayer(g2);

        g2.dispose();
    }

    /**
     * Renders all entities managed by the current level.
     *
     * @param g2 the graphics context
     */

    //GamePanel Make it shorter Start
    private void drawEntities(Graphics2D g2) {
        if (level == null) return;

        Position playerPos = engine.getPlayerPosition();

        for (OBJ_Pig pig : level.getPigNPCs()) {
            pig.draw(g2, this);
        }
        for (OBJ_Trap trap : level.getTraps()) {
            trap.draw(g2, this);
        }
        for (OBJ_Wheat wheat : level.getBonusRewards()) {
            wheat.draw(g2, this);
        }
        for (Farmer farmer : level.getFarmers()) {
            farmer.draw(g2, this, playerPos);
        }
    }


    // Scaling the game to the screen
    private void renderToScreen(Graphics g) {
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(
                RenderingHints.KEY_INTERPOLATION,
                RenderingHints.VALUE_INTERPOLATION_NEAREST_NEIGHBOR);
        g2.drawImage(frameBuffer, 0, 0, screenWidth, screenHeight, null);
    }

    private Position calculateCameraOffset() {
        Position playerPos = engine.getPlayerPosition();

        int cameraX = (playerPos.getX() * TILE_SIZE) - (BASE_WIDTH / 2) + (TILE_SIZE / 2);
        int cameraY = (playerPos.getY() * TILE_SIZE) - (BASE_HEIGHT / 2) + (TILE_SIZE / 2);

        int worldWidth = engine.getMapWidth() * TILE_SIZE;
        int worldHeight = engine.getMapHeight() * TILE_SIZE;

        cameraX = Math.max(0, Math.min(cameraX, worldWidth - BASE_WIDTH));
        cameraY = Math.max(0, Math.min(cameraY, worldHeight - BASE_HEIGHT));

        return new Position(cameraX, cameraY);
    }

    private void drawMap(Graphics2D g2, Position cam) {
        GameMap map = engine.getMap();

        int renderPadding = 2; // reduced from 8
        int startCol = Math.max(0, (cam.getX() / TILE_SIZE) - renderPadding);
        int startRow = Math.max(0, (cam.getY() / TILE_SIZE) - renderPadding);
        int endCol = Math.min(startCol + SCREEN_COLS + 1 + (renderPadding * 2), engine.getMapWidth());
        int endRow = Math.min(startRow + SCREEN_ROWS + 1 + (renderPadding * 2), engine.getMapHeight());

        for (int row = startRow; row < endRow; row++) {
            for (int col = startCol; col < endCol; col++) {
                int x = col * TILE_SIZE;
                int y = row * TILE_SIZE;

                g2.drawImage(grassTile, x, y, TILE_SIZE, TILE_SIZE, this);

                Tiles groundTile = map.getTile(col, row);
                if (groundTile != null && groundTile.image != null) {
                    drawMapTile(g2, groundTile, x, y);
                }

                Tiles wallTile = map.getWall(col, row);
                boolean hasVisualWallTile = groundTile != null && groundTile.hasCollision();
                if (wallTile != null && wallTile.getId() != 0 && !hasVisualWallTile) {
                    Image img = Tiles.FENCE_000.image;
                    if (img != null) {
                        g2.drawImage(img, x, y, TILE_SIZE, TILE_SIZE, this);
                    }
                }
            }
        }
    }

    private void drawPlayer(Graphics2D g2) {
        Position pos = engine.getPlayerPosition();
        int x = pos.getX() * TILE_SIZE;
        int y = pos.getY() * TILE_SIZE;

        // update direction and sprite when moving
        PlayInput playInput = (PlayInput) inputM.getPlayInput();
        if (playInput.up || playInput.down || playInput.left || playInput.right) {
            if (playInput.up) player.direction = "up";
            else if (playInput.down) player.direction = "down";
            else if (playInput.left) player.direction = "left";
            else if (playInput.right) player.direction = "right";

            // only cycle sprite when player actually moves (ticksSinceLastMove resets to 0)
            if (ticksSinceLastMove == 0) {
                if (player.spriteNum == 1) player.spriteNum = 2;
                else if (player.spriteNum == 2) player.spriteNum = 3;
                else player.spriteNum = 1;
            }
        }

        // get the right sprite from PlayerPig
        BufferedImage image = null;
        switch (player.direction) {
            case "up":
                if (player.spriteNum == 1) image = player.up1;
                else if (player.spriteNum == 2) image = player.up2;
                else image = player.up3;
                break;
            case "down":
                if (player.spriteNum == 1) image = player.down1;
                else if (player.spriteNum == 2) image = player.down2;
                else image = player.down3;
                break;
            case "left":
                if (player.spriteNum == 1) image = player.left1;
                else if (player.spriteNum == 2) image = player.left2;
                else image = player.left3;
                break;
            case "right":
                if (player.spriteNum == 1) image = player.right1;
                else if (player.spriteNum == 2) image = player.right2;
                else image = player.right3;
                break;
        }

        if (image != null) {
            g2.drawImage(image, x, y, TILE_SIZE, TILE_SIZE, null);
        } else {
            g2.setColor(Color.WHITE);
            g2.fillRect(x, y, TILE_SIZE, TILE_SIZE);
        }
    }
    //GamePanel Make it shorter end

    /**
     * Draw normal map tiles at 1x1 tile size, but keep large structure art at native size.
     * Large tiles use the map cell as their bottom-right anchor so they can extend upward
     * without being overdrawn by later tiles in the same row.
     */
    private void drawMapTile(Graphics2D g2, Tiles tile, int x, int y) {
        if (isLargeStructureTile(tile)) {
            int drawX = x - (tile.image.getWidth() - TILE_SIZE);
            int drawY = y - (tile.image.getHeight() - TILE_SIZE);
            g2.drawImage(tile.image, drawX, drawY, this);
            return;
        }

        g2.drawImage(tile.image, x, y, TILE_SIZE, TILE_SIZE, this);
    }

    private boolean isLargeStructureTile(Tiles tile) {
        return tile == Tiles.BARNHOUSE_CLOSED
                || tile == Tiles.BARNHOUSE_OPEN
                || tile == Tiles.HOUSE;
    }

}
