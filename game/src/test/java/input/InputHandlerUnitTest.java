package input;
import org.junit.Test;
import org.junit.Before;
import static org.junit.Assert.*;
import org.mockito.Mockito;

import core.GamePanel;
import ui.InterfaceManager;

import java.awt.event.KeyEvent;

/**
 * @author nathanomana
 *         Unit tests for InputHandler.
 *
 *         Tests core boolean resets and menu keystroke behaviors.
 */
public class InputHandlerUnitTest {

    private class ConcreteInputHandler extends InputHandler {
        protected ConcreteInputHandler(GamePanel gp) {
            super(gp);
        }
    }

    GamePanel gp;
    ConcreteInputHandler ih;

    @Before
    public void setUp() {
        gp = Mockito.mock(GamePanel.class);
        gp.uiM = Mockito.mock(InterfaceManager.class);
        ih = new ConcreteInputHandler(gp);
    }

    @Test
    public void testResetKeyPress() {
        ih.up = true;
        ih.down = true;
        ih.left = true;
        ih.right = true;
        ih.select = true;
        ih.enter = true;
        ih.cluck = true;
        ih.paused = true;

        ih.resetKeyPress();

        assertFalse(ih.up);
        assertFalse(ih.down);
        assertFalse(ih.left);
        assertFalse(ih.right);
        assertFalse(ih.select);
        assertFalse(ih.enter);
        assertFalse(ih.cluck);
        assertFalse(ih.paused);
    }

    @Test
    public void testKeyReleased_MovementKeys() {
        ih.up = true;
        ih.left = true;
        
        KeyEvent mockW = Mockito.mock(KeyEvent.class);
        Mockito.when(mockW.getKeyCode()).thenReturn(KeyEvent.VK_W);
        
        ih.keyReleased(mockW);
        
        assertFalse(ih.up);
        assertFalse(ih.left);
    }

    @Test
    public void testKeyReleased_FullscreenToggle() {
        KeyEvent mockP = Mockito.mock(KeyEvent.class);
        Mockito.when(mockP.getKeyCode()).thenReturn(KeyEvent.VK_P);
        
        Mockito.when(gp.uiM.getFullScreen()).thenReturn(false);
        ih.keyReleased(mockP);
        Mockito.verify(gp.uiM).setFullScreen(true);
        Mockito.verify(gp).setFullScreen();

        Mockito.when(gp.uiM.getFullScreen()).thenReturn(true);
        ih.keyReleased(mockP);
        Mockito.verify(gp.uiM).setFullScreen(false);
        Mockito.verify(gp).setWindowScreen();
    }
}
