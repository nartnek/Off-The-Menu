import org.junit.Test;
import static org.junit.Assert.*;

/**
 * test class for playerPig.java
 * It was observed that this class does not adhere to singleton standard.
 */
public class PlayerPigTest {
    /**
     * Checks if the player Object has been correctly initialized.
     */
    @Test
    public void PlayerPigInitializeTest() {
        PlayerPig player = new PlayerPig(3, 3);

        assertEquals(3, player.getHearts());
        assertEquals(3, player.getPigsGoal());
        assertEquals(0, player.getScore());
        assertEquals(0, player.getHighScore());
        assertEquals(0, player.getPigsRescued());
        assertEquals(3, player.getX());
        assertEquals(3, player.getY());
        assertFalse(player.isDead());
        assertFalse(player.hasMetRescueGoal());
    }

    /**
     * tests that queuemove correctly stores the next direction
     */
    @Test
    public void queueMoveStoresDirection() {
        PlayerPig player = new PlayerPig(3, 1);

        player.queueMove(Direction.LEFT);

        assertEquals(Direction.LEFT, player.getQueuedMove());
    }

    /**
     * checks score arithmetic
     */
    @Test
    public void addScoreUpdatesScoreAndHighScore() {
        PlayerPig player = new PlayerPig(3, 1);

        player.addScore(20);
        player.addScore(15);

        assertEquals(35, player.getScore());
        assertEquals(35, player.getHighScore());
    }
    /**
     * ensures that zero or negative score updates are ignored.
     */
    @Test
    public void nonPositiveScoreChangesAreIgnored() {
        PlayerPig player = new PlayerPig(3, 1);

        player.addScore(0);
        player.addScore(-5);
        player.deductScore(0);
        player.deductScore(-10);

        assertEquals(0, player.getScore());
        assertEquals(0, player.getHighScore());
    }
    /**
     * check that score deduction never results in negative score.
     */
    @Test
    public void deductScoreNeverDropsBelowZero() {
        PlayerPig player = new PlayerPig(3, 1);
        player.addScore(10);

        player.deductScore(4);
        player.deductScore(50);

        assertEquals(0, player.getScore());
        assertEquals(10, player.getHighScore());
    }

    /**
     * checks that hearts decrease correctly and player is marked dead at zero.
     */
    @Test
    public void heartsDecreaseUntilDeathNOTGoNegative() {
        PlayerPig player = new PlayerPig(2, 1);

        player.loseHeart();
        player.loseHeart();
        player.loseHeart();

        assertEquals(0, player.getHearts());
        assertTrue(player.isDead());
    }

    /**
     * cheks that heart gain and pig rescue add up toward goal.
     */
    @Test
    public void gainHeartAndRescuePigUpdateProgress() {
        PlayerPig player = new PlayerPig(1, 3);

        player.gainHeart();

        player.rescuePig();
        player.rescuePig();
        player.rescuePig();

        assertEquals(2, player.getHearts());
        assertEquals(3, player.getPigsRescued());
        assertTrue(player.hasMetRescueGoal());
    }

    /**
     * Tests that resetting level state clears everything except high score.
     */
    @Test
    public void ResetLevelStateResetProgressOnly() {
        PlayerPig player = new PlayerPig(3, 2);
        player.addScore(50);
        player.rescuePig();
        player.setPosition(8, 9);
        player.queueMove(Direction.UP);

        player.resetLevelState(3);

        assertEquals(0, player.getX());
        assertEquals(0, player.getY());
        assertEquals(3, player.getHearts());
        assertEquals(0, player.getScore());
        assertEquals(0, player.getPigsRescued());
        assertNull(player.getQueuedMove());
        assertEquals(50, player.getHighScore());
    }

    /**
     * Verifies that update() applies the queued movement.
     */
    @Test
    public void updateChangesFacingDirectionWhenMoveQueued() {
        PlayerPig player = new PlayerPig(3, 1);

        player.queueMove(Direction.RIGHT);
        player.update();

        assertEquals("right", player.direction);
    }
}

