import org.junit.Test;
import static org.junit.Assert.*;

public class PlayerPigTest {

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

}
