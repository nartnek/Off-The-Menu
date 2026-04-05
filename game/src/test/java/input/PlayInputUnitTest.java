package input;
import org.junit.Test;
import org.junit.Before;
import static org.junit.Assert.*;
import org.mockito.Mockito;

import app.GamePanel;
import app.StateManager;
import entity.PlayerPig;
import ui.InterfaceManager;

import java.awt.event.KeyEvent;

/**
 * @author nathanomana
 *         Unit tests for PlayInput.
 *
 *         Tests handling for movement keystrokes and inputs during play state.
 */
public class PlayInputUnitTest {

    GamePanel gp;
    PlayInput pi;

    @Before
    public void setUp() {
        gp = Mockito.mock(GamePanel.class);
        gp.stateM = Mockito.mock(StateManager.class);
        gp.uiM = Mockito.mock(InterfaceManager.class);
        gp.player = Mockito.mock(PlayerPig.class);
        
        // Mock SoundEffects singleton to avoid null pointers / real audio when testing
        // Wait, singleton involves private instance. We'll let PlayInput instantiate. 
        // We'll see if it works without mocking sound singleton since it handles headless well, 
        // or just test the state changes.
        
        pi = new PlayInput(gp);
    }

    @Test
    public void testKeyPressed_Movement() {
        KeyEvent mockW = Mockito.mock(KeyEvent.class);
        Mockito.when(mockW.getKeyCode()).thenReturn(KeyEvent.VK_W);
        pi.keyPressed(mockW);
        assertTrue(pi.up);

        KeyEvent mockA = Mockito.mock(KeyEvent.class);
        Mockito.when(mockA.getKeyCode()).thenReturn(KeyEvent.VK_A);
        pi.keyPressed(mockA);
        assertTrue(pi.left);

        KeyEvent mockS = Mockito.mock(KeyEvent.class);
        Mockito.when(mockS.getKeyCode()).thenReturn(KeyEvent.VK_S);
        pi.keyPressed(mockS);
        assertTrue(pi.down);

        KeyEvent mockD = Mockito.mock(KeyEvent.class);
        Mockito.when(mockD.getKeyCode()).thenReturn(KeyEvent.VK_D);
        pi.keyPressed(mockD);
        assertTrue(pi.right);
    }

    @Test
    public void testKeyReleased_Movement() {
        pi.up = true;
        pi.left = true;
        pi.down = true;
        pi.right = true;

        KeyEvent mockUp = Mockito.mock(KeyEvent.class);
        Mockito.when(mockUp.getKeyCode()).thenReturn(KeyEvent.VK_UP);
        pi.keyReleased(mockUp);
        assertFalse(pi.up);

        KeyEvent mockLeft = Mockito.mock(KeyEvent.class);
        Mockito.when(mockLeft.getKeyCode()).thenReturn(KeyEvent.VK_LEFT);
        pi.keyReleased(mockLeft);
        assertFalse(pi.left);

        KeyEvent mockDown = Mockito.mock(KeyEvent.class);
        Mockito.when(mockDown.getKeyCode()).thenReturn(KeyEvent.VK_DOWN);
        pi.keyReleased(mockDown);
        assertFalse(pi.down);

        KeyEvent mockRight = Mockito.mock(KeyEvent.class);
        Mockito.when(mockRight.getKeyCode()).thenReturn(KeyEvent.VK_RIGHT);
        pi.keyReleased(mockRight);
        assertFalse(pi.right);
    }

    @Test
    public void testKeyReleased_KonamiCode() {
        // Just send an arbitrary key to check konamicount logic
        KeyEvent mockW = Mockito.mock(KeyEvent.class);
        Mockito.when(mockW.getKeyCode()).thenReturn(KeyEvent.VK_W);
        
        int prevHealth = gp.player.health;
        pi.keyReleased(mockW);
        
        // Asserting count reset since W is not first konami key (UP)
        assertEquals(0, pi.konamiCount);
    }
}
