package input;
import org.junit.Test;
import org.junit.Before;
import static org.junit.Assert.*;
import org.mockito.Mockito;

import core.GameEngine;
import core.GamePanel;
import core.GameState;
import app.Mode;
import app.StateManager;
import ui.InterfaceManager;

import java.awt.event.KeyEvent;

/**
 * @author nathanomana
 *         Unit tests for TitleInput.
 *
 *         Tests title menu interactions leading to playing or quitting the game.
 */
public class TitleInputUnitTest {

    GamePanel gp;
    TitleInput ti;

    @Before
    public void setUp() {
        gp = Mockito.mock(GamePanel.class);
        gp.stateM = Mockito.mock(StateManager.class);
        gp.uiM = Mockito.mock(InterfaceManager.class);
        
        GameEngine engine = Mockito.mock(GameEngine.class);
        GameState gameState = Mockito.mock(GameState.class);
        Mockito.when(gp.getEngine()).thenReturn(engine);
        Mockito.when(engine.getState()).thenReturn(gameState);
        
        ti = new TitleInput(gp);
    }

    @Test
    public void testKeyPressed_Up() {
        KeyEvent mockW = Mockito.mock(KeyEvent.class);
        Mockito.when(mockW.getKeyCode()).thenReturn(KeyEvent.VK_W);
        
        ti.select = false;
        ti.keyPressed(mockW);
        
        assertTrue(ti.select);
        Mockito.verify(gp.uiM).moveSelectorUp();
    }

    @Test
    public void testKeyPressed_Down() {
        KeyEvent mockS = Mockito.mock(KeyEvent.class);
        Mockito.when(mockS.getKeyCode()).thenReturn(KeyEvent.VK_S);
        
        ti.select = false;
        ti.keyPressed(mockS);
        
        assertTrue(ti.select);
        Mockito.verify(gp.uiM).moveSelectorDown();
    }

    @Test
    public void testKeyPressed_EnterPlay() {
        KeyEvent mockEnter = Mockito.mock(KeyEvent.class);
        Mockito.when(mockEnter.getKeyCode()).thenReturn(KeyEvent.VK_ENTER);
        Mockito.when(gp.uiM.getSelectorPosition()).thenReturn(0);
        
        ti.enter = false;
        ti.keyPressed(mockEnter);
        
        assertTrue(ti.enter);
        Mockito.verify(gp.stateM).setCurrentState(StateManager.gameState.PLAY);
        Mockito.verify(gp.getEngine().getState()).setMode(Mode.PLAYING);
    }
}
