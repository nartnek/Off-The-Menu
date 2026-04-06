package input;
import org.junit.Test;
import static org.junit.Assert.*;
import org.mockito.Mockito;


import java.awt.event.KeyEvent;

/**
 * @author nathanomana
 *         Unit tests for KeyHandler.
 *
 *         Tests standard WASD up and down presses and their boolean values.
 */
public class KeyHandlerUnitTest {

    @Test
    public void testKeyPressed() {
        KeyHandler kh = new KeyHandler();
        
        KeyEvent mockW = Mockito.mock(KeyEvent.class);
        Mockito.when(mockW.getKeyCode()).thenReturn(KeyEvent.VK_W);
        kh.keyPressed(mockW);
        assertTrue(kh.upPressed);

        KeyEvent mockA = Mockito.mock(KeyEvent.class);
        Mockito.when(mockA.getKeyCode()).thenReturn(KeyEvent.VK_A);
        kh.keyPressed(mockA);
        assertTrue(kh.leftPressed);

        KeyEvent mockS = Mockito.mock(KeyEvent.class);
        Mockito.when(mockS.getKeyCode()).thenReturn(KeyEvent.VK_S);
        kh.keyPressed(mockS);
        assertTrue(kh.downPressed);

        KeyEvent mockD = Mockito.mock(KeyEvent.class);
        Mockito.when(mockD.getKeyCode()).thenReturn(KeyEvent.VK_D);
        kh.keyPressed(mockD);
        assertTrue(kh.rightPressed);

        KeyEvent mockEnter = Mockito.mock(KeyEvent.class);
        Mockito.when(mockEnter.getKeyCode()).thenReturn(KeyEvent.VK_ENTER);
        kh.keyPressed(mockEnter);
        assertTrue(kh.enterPressed);
    }

    @Test
    public void testKeyReleased() {
        KeyHandler kh = new KeyHandler();
        kh.upPressed = true;
        kh.leftPressed = true;
        kh.downPressed = true;
        kh.rightPressed = true;
        kh.enterPressed = true;
        
        KeyEvent mockW = Mockito.mock(KeyEvent.class);
        Mockito.when(mockW.getKeyCode()).thenReturn(KeyEvent.VK_W);
        kh.keyReleased(mockW);
        assertFalse(kh.upPressed);

        KeyEvent mockA = Mockito.mock(KeyEvent.class);
        Mockito.when(mockA.getKeyCode()).thenReturn(KeyEvent.VK_A);
        kh.keyReleased(mockA);
        assertFalse(kh.leftPressed);

        KeyEvent mockS = Mockito.mock(KeyEvent.class);
        Mockito.when(mockS.getKeyCode()).thenReturn(KeyEvent.VK_S);
        kh.keyReleased(mockS);
        assertFalse(kh.downPressed);

        KeyEvent mockD = Mockito.mock(KeyEvent.class);
        Mockito.when(mockD.getKeyCode()).thenReturn(KeyEvent.VK_D);
        kh.keyReleased(mockD);
        assertFalse(kh.rightPressed);

        KeyEvent mockEnter = Mockito.mock(KeyEvent.class);
        Mockito.when(mockEnter.getKeyCode()).thenReturn(KeyEvent.VK_ENTER);
        kh.keyReleased(mockEnter);
        assertFalse(kh.enterPressed);
    }
}
