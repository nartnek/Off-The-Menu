import org.junit.Assert;
import org.junit.Test;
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
}
