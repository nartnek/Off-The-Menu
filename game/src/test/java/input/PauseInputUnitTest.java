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
 *         Unit tests for PauseInput.
 *
 *         Tests handling for interface interactions within the paused state.
 */
public class PauseInputUnitTest {

    GamePanel gp;
    PauseInput pi;

    @Before
    public void setUp() {
        gp = Mockito.mock(GamePanel.class);
        gp.stateM = Mockito.mock(StateManager.class);
        gp.uiM = Mockito.mock(InterfaceManager.class);
        
        pi = new PauseInput(gp);
    }

    @Test
    public void testKeyPressed_Escape() {
        KeyEvent mockEsc = Mockito.mock(KeyEvent.class);
        Mockito.when(mockEsc.getKeyCode()).thenReturn(KeyEvent.VK_ESCAPE);
        
        pi.paused = false;
        pi.keyPressed(mockEsc);
        
        assertTrue(pi.paused);
        Mockito.verify(gp.stateM).setCurrentState(StateManager.gameState.PLAY);
    }

    @Test
    public void testKeyPressed_Up() {
        KeyEvent mockW = Mockito.mock(KeyEvent.class);
        Mockito.when(mockW.getKeyCode()).thenReturn(KeyEvent.VK_W);
        
        pi.select = false;
        pi.keyPressed(mockW);
        
        assertTrue(pi.select);
        Mockito.verify(gp.uiM).moveSelectorUp();
    }

    @Test
    public void testKeyPressed_Down() {
        KeyEvent mockS = Mockito.mock(KeyEvent.class);
        Mockito.when(mockS.getKeyCode()).thenReturn(KeyEvent.VK_S);
        
        pi.select = false;
        pi.keyPressed(mockS);
        
        assertTrue(pi.select);
        Mockito.verify(gp.uiM).moveSelectorDown();
    }

    @Test
    public void testKeyPressed_EnterResume() {
        KeyEvent mockEnter = Mockito.mock(KeyEvent.class);
        Mockito.when(mockEnter.getKeyCode()).thenReturn(KeyEvent.VK_ENTER);
        Mockito.when(gp.uiM.getSelectorPosition()).thenReturn(0);
        
        pi.enter = false;
        pi.keyPressed(mockEnter);
        
        assertTrue(pi.enter);
        Mockito.verify(gp.stateM).setCurrentState(StateManager.gameState.PLAY);
    }

    @Test
    public void testKeyPressed_EnterMainMenu() {
        KeyEvent mockEnter = Mockito.mock(KeyEvent.class);
        Mockito.when(mockEnter.getKeyCode()).thenReturn(KeyEvent.VK_ENTER);
        Mockito.when(gp.uiM.getSelectorPosition()).thenReturn(1);
        
        pi.enter = false;
        pi.keyPressed(mockEnter);
        
        assertTrue(pi.enter);
        Mockito.verify(gp.stateM).setCurrentState(StateManager.gameState.TITLE);
    }
}
