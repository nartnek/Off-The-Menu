/**
 * @author nathanomana
 *         The game engine connects the game loop logic and systems together.
 *         Acts as the central coordinator which receives input, updates
 *         entities,
 *         and exposes read-only state for the renderer.
 */
public class GameEngine {

    // Configuration
    private final int ticksPerSecond;

    // Game Systems
    private final GameState state;
    private final GameMap map;

    // Player
    private final Position playerPosition;
    private Direction queuedMove;
    private int elapsedTicks;

    // Constructor

    public GameEngine() {
        this.ticksPerSecond = 60;
        this.state = new GameState();
        this.map = GameMap.createDefaultMap();
        this.queuedMove = Direction.IDLE;
        this.playerPosition = new Position(50, 30);
        this.elapsedTicks = 0;
    }

    // Game Loop

    // Advances the game by one tick. Called once per frame by GamePanel.
    public void tick() {
        if (state.getMode() != Mode.PLAYING) {
            return;
        }

        elapsedTicks++;

        if (queuedMove != Direction.IDLE) {
            tryMove(queuedMove);
            queuedMove = Direction.IDLE;
        }
    }

    // Queues a movement direction to be processed on the next tick.
    public void handleInput(Direction d) {
        if (state.getMode() == Mode.PLAYING) {
            queuedMove = d;
        }
    }

    // Attempts to move the player one tile in the given direction.
    private void tryMove(Direction direction) {
        int newX = playerPosition.getX();
        int newY = playerPosition.getY();

        switch (direction) {
            case UP:
                newY--;
                break;
            case DOWN:
                newY++;
                break;
            case LEFT:
                newX--;
                break;
            case RIGHT:
                newX++;
                break;
            default:
                return;
        }

        if (map.isWalkable(newX, newY)) {
            playerPosition.setX(newX);
            playerPosition.setY(newY);
        }
    }

    // Map Queries (from GameMap)

    public boolean isWall(int x, int y) {
        return !map.isWalkable(x, y);
    }

    public int getMapWidth() {
        return map.getWidth();
    }

    public int getMapHeight() {
        return map.getHeight();
    }

    public GameMap getMap() {
        return map;
    }

    // Getters

    // Returns a copy of the player's current position.
    public Position getPlayerPosition() {
        return new Position(playerPosition);
    }

    // Returns the current game state (score, hearts, mode).
    public GameState getState() {
        return state;
    }

    // Returns the target ticks per second for the game loop.
    public int getTicksPerSecond() {
        return ticksPerSecond;
    }

    public int getElapsedTicks() {
        return elapsedTicks;
    }

    public void setElapsedTicks(int elapsedTicks) {
        this.elapsedTicks = elapsedTicks;
    }

    public Direction getQueuedMove() {
        return queuedMove;
    }

    public int getPlayerX() {
        return playerPosition.getX();
    }

    public int getPlayerY() {
        return playerPosition.getY();
    }

    public boolean isWalkable(int x, int y) {
        return map.isWalkable(x, y);
    }

    public void setPlayerPosition(int x, int y) {
        playerPosition.setX(x);
        playerPosition.setY(y);
    }
}

