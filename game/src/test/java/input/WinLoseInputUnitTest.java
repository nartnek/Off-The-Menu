package input;
import org.junit.Test;
import org.junit.Before;
import static org.junit.Assert.*;
import org.mockito.Mockito;

import core.GamePanel;
import app.StateManager;
import ui.InterfaceManager;

import java.awt.event.KeyEvent;


/**
 * @author nathanomana
 *         Unit tests for WinLoseInput.
 *
 *         Tests menu interactions when the player wins or loses the game.
 */
public class WinLoseInputUnitTest {

    GamePanel gp;
    WinLoseInput wli;

    @Before
    public void setUp() {
        gp = Mockito.mock(GamePanel.class);
        gp.stateM = Mockito.mock(StateManager.class);
        gp.uiM = Mockito.mock(InterfaceManager.class);
        
        wli = new WinLoseInput(gp);
    }

    @Test
    public void testKeyPressed_Up() {
        KeyEvent mockW = Mockito.mock(KeyEvent.class);
        Mockito.when(mockW.getKeyCode()).thenReturn(KeyEvent.VK_W);
        
        wli.select = false;
        wli.keyPressed(mockW);
        
        assertTrue(wli.select);
        Mockito.verify(gp.uiM).moveSelectorUp();
    }

    @Test
    public void testKeyPressed_Down() {
        KeyEvent mockS = Mockito.mock(KeyEvent.class);
        Mockito.when(mockS.getKeyCode()).thenReturn(KeyEvent.VK_S);
        
        wli.select = false;
        wli.keyPressed(mockS);
        
        assertTrue(wli.select);
        Mockito.verify(gp.uiM).moveSelectorDown();
    }

    @Test
    public void testKeyPressed_EnterRetry() {
        KeyEvent mockEnter = Mockito.mock(KeyEvent.class);
        Mockito.when(mockEnter.getKeyCode()).thenReturn(KeyEvent.VK_ENTER);
        Mockito.when(gp.uiM.getSelectorPosition()).thenReturn(0);
        
        wli.enter = false;
        wli.keyPressed(mockEnter);
        
        assertTrue(wli.enter);
        // Position 0 triggers retryGame
        Mockito.verify(gp.stateM).retryGame();
    }

    @Test
    public void testKeyPressed_EnterMainMenu() {
        KeyEvent mockEnter = Mockito.mock(KeyEvent.class);
        Mockito.when(mockEnter.getKeyCode()).thenReturn(KeyEvent.VK_ENTER);
        Mockito.when(gp.uiM.getSelectorPosition()).thenReturn(1);
        
        wli.enter = false;
        wli.keyPressed(mockEnter);
        
        assertTrue(wli.enter);
        Mockito.verify(gp.stateM).setCurrentState(StateManager.gameState.TITLE);
    }
}
