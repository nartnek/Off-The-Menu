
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

public class GamePanel extends JPanel implements Runnable {

    // Display Constants

    // Size of each tile in pixels (tiles are square)
    public static final int TILE_SIZE = 32;

    // Number of tiles visible on screen (viewport dimensions)
    public static final int SCREEN_COLS = 24;
    public static final int SCREEN_ROWS = 14;

    // Internal render resolution (what the game "thinks" the screen is)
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
    public PlayerPig player;

    private Thread gameThread;
    private boolean running;

    // Constructor
    public GamePanel() {
        this.setPreferredSize(new Dimension(SCREEN_WIDTH, SCREEN_HEIGHT));
        this.setBackground(Color.BLACK);
        this.setDoubleBuffered(true);
        this.setFocusable(true);

        this.keyH = new KeyHandler();
        this.addKeyListener(keyH);
        this.addKeyListener(inputM.getCurrentInput());

        this.frameBuffer = new BufferedImage(BASE_WIDTH, BASE_HEIGHT, BufferedImage.TYPE_INT_ARGB);

        // Load player sprite
        String imagePath = "src/main/assets/object/rescuePig.png";
        this.playerImage = new ImageIcon(imagePath).getImage();

        this.engine = new GameEngine();
    }

    // Starts the game loop in a new thread
    public void startGame() {
        engine.getState().setMode(Mode.PLAYING);
        running = true;
        gameThread = new Thread(this);
        gameThread.start();
    }

    /**
     * Stores the size of the users computer screen and sets the game to fullscreen mode.
     */
    public void setFullScreen() {
        // Get Local Screen Device
        GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
        GraphicsDevice gd = ge.getDefaultScreenDevice();
        gd.setFullScreenWindow(App.window);

        // Get Full Screen width & height
        screenWidth = App.window.getWidth();
        screenHeight = App.window.getHeight();

        scale = 4;
        tileSize = scale * originalTileSize;

        uiM.resetPlayScreen();
        mapM.resetMap();
        player.setDefaultValues();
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

    // Reads the current state of the KeyHandler and forwards
    // the active direction to the engine as a queued move
    private void pollInput() {
        if (keyH.upPressed) {
            engine.handleInput(Direction.UP);
        } else if (keyH.downPressed) {
            engine.handleInput(Direction.DOWN);
        } else if (keyH.leftPressed) {
            engine.handleInput(Direction.LEFT);
        } else if (keyH.rightPressed) {
            engine.handleInput(Direction.RIGHT);
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        renderToBuffer();
        renderToScreen(g);
    }

    // Draws the entire game world to the off-screen buffer.
    // Applies camera offset so the world scrolls to keep the player centered.
    private void renderToBuffer() {
        Graphics2D g2 = frameBuffer.createGraphics();

        // Clear the buffer
        g2.setColor(Color.BLACK);
        g2.fillRect(0, 0, BASE_WIDTH, BASE_HEIGHT);

        // Apply camera transform so the world scrolls around the player
        Position cameraOffset = calculateCameraOffset();
        g2.translate(-cameraOffset.getX(), -cameraOffset.getY());

        // Draw game elements
        drawMap(g2);
        drawPlayer(g2);

        g2.dispose();
    }

    // Scaling the game to the screen
    private void renderToScreen(Graphics g) {
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(
                RenderingHints.KEY_INTERPOLATION,
                RenderingHints.VALUE_INTERPOLATION_NEAREST_NEIGHBOR);
        g2.drawImage(frameBuffer, 0, 0, SCREEN_WIDTH, SCREEN_HEIGHT, null);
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

    // Draws all wall tiles in the map.
    private void drawMap(Graphics2D g2) {
        for (int row = 0; row < engine.getMapHeight(); row++) {
            for (int col = 0; col < engine.getMapWidth(); col++) {
                if (engine.isWall(row, col)) {
                    int x = col * TILE_SIZE;
                    int y = row * TILE_SIZE;
                    g2.setColor(Color.RED);
                    g2.fillRect(x, y, TILE_SIZE, TILE_SIZE);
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
