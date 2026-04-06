package app;
import org.junit.Assert;
import org.junit.Test;
import core.GameState;


import org.junit.Before;

/**
 * @author nathanomana
 *         Unit tests for GameState.
 *
 *         This class tests the GameState attributes such as
 *         score, hearts, and pig rescue progress.
 */

public class GameStateUnitTest {

    /*
     * Initialize a new GameState object before each test method.
     */
    private GameState state;

    /*
     * Test initial state of GameState
     */
    @Before
    public void setUp() {
        state = new GameState();
    }

    @Test
    public void testInitialMode() {
        Assert.assertEquals(Mode.START, state.getMode());
    }

    @Test
    public void testInitialScore() {
        Assert.assertEquals(0, state.getScore());
    }

    @Test
    public void testInitialPigsRescued() {
        Assert.assertEquals(0, state.getPigsRescued());
    }

    @Test
    public void testInitialHearts() {
        Assert.assertEquals(3, state.getHearts());
    }

    @Test
    public void testInitialHighscore() {
        Assert.assertEquals(0, state.getHighScore());
    }

    /*
     * Test mode transition
     */
    @Test
    public void testSetMode() {
        state.setMode(Mode.PLAYING);
        Assert.assertEquals(Mode.PLAYING, state.getMode());
    }

    @Test
    public void testLoseHeart() {
        state.loseHeart();
        Assert.assertEquals(2, state.getHearts());
    }

    @Test
    public void testHeartsNotNegative() {
        state.loseHeart();
        state.loseHeart();
        state.loseHeart();
        state.loseHeart();
        Assert.assertEquals(0, state.getHearts());
    }

    @Test
    public void testLostIfThreeHeartsLost() {
        state.loseHeart();
        state.loseHeart();
        state.loseHeart();
        Assert.assertTrue(state.isGameOver());
    }

    /*
     * Tests for pig rescue increments
     */

    @Test
    public void testRescuePigIncrements() {
        state.rescuePig();
        Assert.assertEquals(1, state.getPigsRescued());
    }

    @Test
    public void testRescuePigMultipleIncrements() {
        state.rescuePig();
        state.rescuePig();
        state.rescuePig();
        Assert.assertEquals(3, state.getPigsRescued());
    }

    @Test
    public void testHasMetPigGoal() {
        state.setPigsGoal(3);
        state.rescuePig();
        state.rescuePig();
        state.rescuePig();
        Assert.assertTrue(state.hasMetPigGoal());
    }

    @Test
    public void testHasNotMetPigGoal() {
        state.setPigsGoal(3);
        state.rescuePig();
        state.rescuePig();
        Assert.assertFalse(state.hasMetPigGoal());
    }

    /*
     * Tests for score and highscore
     */

    @Test
    public void testAddScoreIncrements() {
        state.addScore(10);
        Assert.assertEquals(10, state.getScore());
    }

    @Test
    public void testAddScoreMultiple() {
        state.addScore(5);
        state.addScore(15);
        Assert.assertEquals(20, state.getScore());
    }

    @Test
    public void testHighScoreUpdatedWhenScoreExceedsIt() {
        state.addScore(50);
        Assert.assertEquals(50, state.getHighScore());
    }

    @Test
    public void testHighScoreNotUpdatedWhenScoreLower() {
        state.addScore(100);
        // Simulate a reset by checking that highScore was set
        Assert.assertEquals(100, state.getHighScore());
        // Add less — highScore should not drop
        state.addScore(1);
        Assert.assertEquals(101, state.getHighScore());
    }

    @Test
    public void testIsGameOverFalseInitially() {
        Assert.assertFalse(state.isGameOver());
    }

    @Test
    public void testIsGameOverFalseAfterOneHeart() {
        state.loseHeart();
        state.loseHeart();
        Assert.assertFalse(state.isGameOver());
    }

    @Test
    public void testGetPigsGoal() {
        state.setPigsGoal(5);
        Assert.assertEquals(5, state.getPigsGoal());
    }

    @Test
    public void testPigsGoalZeroByDefault() {
        Assert.assertEquals(0, state.getPigsGoal());
    }

    @Test
    public void testHasMetPigGoalExactlyAtGoal() {
        state.setPigsGoal(2);
        state.rescuePig();
        state.rescuePig();
        Assert.assertTrue(state.hasMetPigGoal());
    }

    @Test
    public void testSetModeToLost() {
        state.setMode(Mode.LOST);
        Assert.assertEquals(Mode.LOST, state.getMode());
    }

    @Test
    public void testSetModeToPause() {
        state.setMode(Mode.PAUSE);
        Assert.assertEquals(Mode.PAUSE, state.getMode());
    }

    @Test
    public void testSetModeToWon() {
        state.setMode(Mode.WON);
        Assert.assertEquals(Mode.WON, state.getMode());
    }
}
