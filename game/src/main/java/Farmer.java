/**
 * Moving farmer enemy that wakes up when the player is close
 * moves one tile per tick towards the player
 *
 * @author Joshua Tan
 * @version 1.0
 */
public class Farmer {
    private int x;
    private int y;
    private boolean awake;
    private int detectionRadius;
    private Direction facing;

    /**
     * Creates a farmer enemy at the given tile position.
     *
     * @param startX starting x tile
     * @param startY starting y tile
     * @param detectionRadius Manhattan-distance wake radius
     */
    public Farmer(int startX, int startY, int detectionRadius) {
        this.x = startX;
        this.y = startY;
        this.detectionRadius = detectionRadius;
        this.awake = false;
        this.facing = Direction.DOWN;
    }

    /**
     * Updates the farmer for one game tick.
     * Wakes up if the player is within range, then moves one tile toward them.
     *
     * @param engine the active game engine
     */
    public void update(GameEngine engine) {
        int playerX = engine.getPlayerX();
        int playerY = engine.getPlayerY();

        int distance = Math.abs(x - playerX) + Math.abs(y - playerY);

        if (!awake) {
            if (distance <= detectionRadius) {
                awake = true;
            } else {
                return;
            }
        }

        moveTowardPlayer(engine, playerX, playerY);
    }

    /**
     * Applies the farmer's hazard effect to the game state.
     * Change this later to match however your team stores health/score/loss.
     *
     * @param state current game state
     */
    public void triggerHazard(GameState state) {
        state.setMode(Mode.LOST);
    }

    /**
     * Chooses the valid adjacent move that reduces
     * Manhattan distance to the player the most.
     *
     * @param engine the game engine
     * @param playerX player's x tile
     * @param playerY player's y tile
     */
    private void moveTowardPlayer(GameEngine engine, int playerX, int playerY) {
        Direction bestDirection = Direction.IDLE;
        int bestDistance = Integer.MAX_VALUE;

        Direction[] directions = {
                Direction.UP,
                Direction.LEFT,
                Direction.DOWN,
                Direction.RIGHT
        };

        for (Direction direction : directions) {
            int nextX = x;
            int nextY = y;

            switch (direction) {
                case UP:
                    nextY--;
                    break;
                case DOWN:
                    nextY++;
                    break;
                case LEFT:
                    nextX--;
                    break;
                case RIGHT:
                    nextX++;
                    break;
                default:
                    break;
            }

            if (!engine.isWalkable(nextX, nextY)) {
                continue;
            }

            int newDistance = Math.abs(nextX - playerX) + Math.abs(nextY - playerY);

            if (newDistance < bestDistance) {
                bestDistance = newDistance;
                bestDirection = direction;
            }
        }

        switch (bestDirection) {
            case UP:
                y--;
                facing = Direction.UP;
                break;
            case DOWN:
                y++;
                facing = Direction.DOWN;
                break;
            case LEFT:
                x--;
                facing = Direction.LEFT;
                break;
            case RIGHT:
                x++;
                facing = Direction.RIGHT;
                break;
            default:
                break;
        }
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public boolean isAwake() {
        return awake;
    }

    public Direction getFacing() {
        return facing;
    }
}
