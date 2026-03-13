
/**
 * @author nathanomana
 * The game panel class, handles the game rendering and the
 * keyboard inputs.
 * Runs the game loop in individual thread and re-renders every frame.
 */

import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class GamePanel extends JPanel implements Runnable, KeyListener {

    private Image playerImage;

//    // Tile and screen settings (for now)
//    public static final int TILE_SIZE = 32;
//    public static final int SCREEN_COLS = 24;
//    public static final int SCREEN_ROWS = 14;
//    public static final int SCREEN_WIDTH = TILE_SIZE * SCREEN_COLS; // 768
//    public static final int SCREEN_HEIGHT = TILE_SIZE * SCREEN_ROWS; // 448
// I made the screen a lil bigger 1024*768
    public static final int TILE_SIZE = 32;
    public static final int SCREEN_COLS = 32;
    public static final int SCREEN_ROWS = 24;
    public static final int SCREEN_WIDTH = TILE_SIZE * SCREEN_COLS; // 1024
    public static final int SCREEN_HEIGHT = TILE_SIZE * SCREEN_ROWS; // 768

    private GameEngine engine;
    private Thread gameThread;
    private boolean running;

    public GamePanel() {
        this.setPreferredSize(new Dimension(SCREEN_WIDTH, SCREEN_HEIGHT));
        this.setBackground(Color.BLACK);
        this.setDoubleBuffered(true);
        this.setFocusable(true);
        this.addKeyListener(this);

        //Player image constructor
        String imagePath = "src/main/assets/object/rescuePig.png";
        playerImage = new ImageIcon(imagePath).getImage();

        engine = new GameEngine();
    }

    // Start the game loop thread
    public void startGame() {
        engine.getState().setMode(Mode.PLAYING);
        running = true;
        gameThread = new Thread(this);
        gameThread.start();
    }

    @Override
    public void run() {

        double drawInterval = 1000000000.0 / engine.getTicksPerSecond();
        double delta = 0;
        long lastTime = System.nanoTime();

        while (running) {
            long currentTime = System.nanoTime();
            delta += (currentTime - lastTime) / drawInterval;
            lastTime = currentTime;

            if (delta >= 1) {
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

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        drawMap(g2);
        drawPlayer(g2);

    }

    private void drawMap(Graphics2D g2) {
        int[][] map = engine.getMap();

        for (int row = 0; row < engine.getMapHeight(); row++) {
            for (int col = 0; col < engine.getMapWidth(); col++) {
                int x = col * TILE_SIZE;
                int y = row * TILE_SIZE;

                if (map[row][col] == 1) {

                    g2.setColor(Color.RED);
                    g2.fillRect(x, y, TILE_SIZE, TILE_SIZE);
                }

            }
        }
    }

    private void drawPlayer(Graphics2D g2) {
        int x = engine.getPlayerX() * TILE_SIZE;
        int y = engine.getPlayerY() * TILE_SIZE;

        if(playerImage != null) {
            g2.drawImage(playerImage, x, y, TILE_SIZE, TILE_SIZE, this);
        }
        else{
            g2.setColor(Color.WHITE);
            g2.fillRect(x, y, TILE_SIZE, TILE_SIZE);
        }


    }

    //Key listener function

    @Override
    public void keyPressed(KeyEvent e) {
        switch (e.getKeyCode()) {
            case KeyEvent.VK_W:
                engine.handleInput(Direction.UP);
                break;
            case KeyEvent.VK_A:
                engine.handleInput(Direction.LEFT);
                break;
            case KeyEvent.VK_S:
                engine.handleInput(Direction.DOWN);
                break;
            case KeyEvent.VK_D:
                engine.handleInput(Direction.RIGHT);
                break;
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
    }

    @Override
    public void keyTyped(KeyEvent e) {
    }
}
