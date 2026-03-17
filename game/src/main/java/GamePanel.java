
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
import java.awt.AlphaComposite;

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

        // Load player sprite
        try {
            this.playerImage = ImageIO.read(getClass().getResourceAsStream("/pigMC/entity_pig_mc_walk_down_01.png"));
            this.grassTile = ImageIO.read(getClass().getResourceAsStream("/tiles/tile_environment_005.png")); // Grass tile
            this.wallTile = ImageIO.read(getClass().getResourceAsStream("/tiles/tile_fence_000.png")); // Fence tile
        } catch (IOException | IllegalArgumentException e) {
            e.printStackTrace();
            System.err.println("Could not load sprites.");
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
        player.resetLevelState(3);
    }

    public void setWindowScreen() {
        GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
        GraphicsDevice gd = ge.getDefaultScreenDevice();
        gd.setFullScreenWindow(null);

        scale = 1.0f;
        tileSize = TILE_SIZE;
        screenWidth = SCREEN_WIDTH;
        screenHeight = SCREEN_HEIGHT;

        uiM.resetPlayScreen();
        player.resetLevelState(3);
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
                engine.tick();
                
                if (engine.getState().getMode() == Mode.PLAYING && level != null) {
                    level.update(engine, engine.getMap());
                }

                repaint();
                delta--;
            }

            try {
                Thread.sleep(1);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    private int ticksSinceLastMove = 0;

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
        if (ticksSinceLastMove < 2) { // 25 TPS / 2 = 12.5 tiles moved per second max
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
            renderToBuffer();
            renderToScreen(g);

            // Draw UI on a fresh unscaled graphics context
            Graphics2D uiG = (Graphics2D) g.create();
            uiG.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
            uiM.draw(uiG);
            uiG.dispose();
        }
    }

    private void renderToBuffer() {
        Graphics2D g2 = frameBuffer.createGraphics();

        // Clear the buffer
        g2.setComposite(AlphaComposite.Clear);
        g2.fillRect(0, 0, BASE_WIDTH, BASE_HEIGHT);
        g2.setComposite(AlphaComposite.SrcOver);

        // Apply camera transform so the world scrolls around the player
        Position cameraOffset = calculateCameraOffset();
        g2.translate(-cameraOffset.getX(), -cameraOffset.getY());

        // Draw game elements
        drawMap(g2);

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

    // Camera

    // Calculates the camera offset to center the player on screen.
    // Clamps at map edges so the void beyond the map is not visible.
    private Position calculateCameraOffset() {
        Position playerPos = engine.getPlayerPosition();

        // Center the camera on the player's tile center
        int cameraX = (playerPos.getX() * TILE_SIZE) - (BASE_WIDTH / 2) + (TILE_SIZE / 2);
        int cameraY = (playerPos.getY() * TILE_SIZE) - (BASE_HEIGHT / 2) + (TILE_SIZE / 2);

        // Clamp to map edges
        int worldWidth = engine.getMapWidth() * TILE_SIZE;
        int worldHeight = engine.getMapHeight() * TILE_SIZE;

        cameraX = Math.max(0, Math.min(cameraX, worldWidth - BASE_WIDTH));
        cameraY = Math.max(0, Math.min(cameraY, worldHeight - BASE_HEIGHT));

        return new Position(cameraX, cameraY);
    }

    // Drawing Helpers

    // Draws all tiles in the map.
    private void drawMap(Graphics2D g2) {
        for (int row = 0; row < engine.getMapHeight(); row++) {
            for (int col = 0; col < engine.getMapWidth(); col++) {
                int x = col * TILE_SIZE;
                int y = row * TILE_SIZE;

                // Always draw grass first
                if (grassTile != null) {
                    g2.drawImage(grassTile, x, y, TILE_SIZE, TILE_SIZE, this);
                } else {
                    g2.setColor(Color.GREEN);
                    g2.fillRect(x, y, TILE_SIZE, TILE_SIZE);
                }

                // Then draw fence on top if it's a wall
                if (engine.isWall(col, row)) {
                    if (wallTile != null) {
                        g2.drawImage(wallTile, x, y, TILE_SIZE, TILE_SIZE, this);
                    } else {
                        g2.setColor(Color.RED);
                        g2.fillRect(x, y, TILE_SIZE, TILE_SIZE);
                    }
                }
            }
        }
    }

    // Draws the player sprite at the player's position.
    private void drawPlayer(Graphics2D g2) {
        Position pos = engine.getPlayerPosition();
        int x = pos.getX() * TILE_SIZE;
        int y = pos.getY() * TILE_SIZE;

        if (playerImage != null) {
            g2.drawImage(playerImage, x, y, TILE_SIZE, TILE_SIZE, this);
        } else {
            g2.setColor(Color.WHITE);
            g2.fillRect(x, y, TILE_SIZE, TILE_SIZE);
        }
    }

}
