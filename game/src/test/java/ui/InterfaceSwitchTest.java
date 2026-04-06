package ui;
import static org.junit.Assert.*;
import org.junit.Test;

import core.GamePanel;
import app.StateManager;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;
import java.awt.event.KeyEvent;

public class InterfaceSwitchTest {

    @Test
    public void startWithTitle() {
        GamePanel gp = new GamePanel();
        assertEquals(StateManager.gameState.TITLE, gp.stateM.getCurrentState());
        assertEquals(TitleScreen.class, gp.uiM.ui[gp.stateM.getCurrentState().getValue()].getClass());
    }

    @Test
    public void TitletoPlay() {
        GamePanel gp = new GamePanel();
        gp.stateM.setCurrentState(StateManager.gameState.TITLE);

        gp.uiM.ui[gp.stateM.getCurrentState().getValue()].selectPosition = 0;

        KeyEvent e = mock(KeyEvent.class);
        when(e.getKeyCode()).thenReturn(KeyEvent.VK_ENTER);
        gp.inputM.getCurrentInput().keyPressed(e);

        assertEquals(StateManager.gameState.PLAY, gp.stateM.getCurrentState());
        assertEquals(PlayScreen.class, gp.uiM.ui[gp.stateM.getCurrentState().getValue()].getClass());
    }

    @Test
    public void PlaytoPause() {
        GamePanel gp = new GamePanel();
        gp.stateM.setCurrentState(StateManager.gameState.PLAY);

        KeyEvent e = mock(KeyEvent.class);
        when(e.getKeyCode()).thenReturn(KeyEvent.VK_ESCAPE);
        gp.inputM.getCurrentInput().keyPressed(e);

        assertEquals(StateManager.gameState.PAUSE, gp.stateM.getCurrentState());
        assertEquals(PauseScreen.class, gp.uiM.ui[gp.stateM.getCurrentState().getValue()].getClass());
    }

    @Test
    public void PlaytoWin() {
        GamePanel gp = new GamePanel();
        gp.stateM.setCurrentState(StateManager.gameState.PLAY);

        // trigger win directly
        gp.stateM.setCurrentState(StateManager.gameState.WIN);

        assertEquals(StateManager.gameState.WIN, gp.stateM.getCurrentState());
        assertEquals(WinScreen.class, gp.uiM.ui[gp.stateM.getCurrentState().getValue()].getClass());
    }

    @Test
    public void PlaytoLose() {
        GamePanel gp = new GamePanel();
        gp.stateM.setCurrentState(StateManager.gameState.PLAY);

        // trigger lose directly
        gp.stateM.setCurrentState(StateManager.gameState.LOSE);

        assertEquals(StateManager.gameState.LOSE, gp.stateM.getCurrentState());
        assertEquals(LoseScreen.class, gp.uiM.ui[gp.stateM.getCurrentState().getValue()].getClass());
    }

    @Test
    public void PausetoPlay() {
        GamePanel gp = new GamePanel();
        gp.stateM.setCurrentState(StateManager.gameState.PAUSE);

        KeyEvent e = mock(KeyEvent.class);
        when(e.getKeyCode()).thenReturn(KeyEvent.VK_ESCAPE);
        gp.inputM.getCurrentInput().keyPressed(e);

        assertEquals(StateManager.gameState.PLAY, gp.stateM.getCurrentState());
        assertEquals(PlayScreen.class, gp.uiM.ui[gp.stateM.getCurrentState().getValue()].getClass());
    }

    @Test
    public void PausetoTitle() {
        GamePanel gp = new GamePanel();
        gp.stateM.setCurrentState(StateManager.gameState.PAUSE);

        gp.uiM.ui[gp.stateM.getCurrentState().getValue()].selectPosition = 1;

        KeyEvent e = mock(KeyEvent.class);
        when(e.getKeyCode()).thenReturn(KeyEvent.VK_ENTER);
        gp.inputM.getCurrentInput().keyPressed(e);

        assertEquals(StateManager.gameState.TITLE, gp.stateM.getCurrentState());
        assertEquals(TitleScreen.class, gp.uiM.ui[gp.stateM.getCurrentState().getValue()].getClass());
    }

    @Test
    public void WintoTitle() {
        GamePanel gp = new GamePanel();
        gp.stateM.setCurrentState(StateManager.gameState.WIN);

        gp.uiM.ui[gp.stateM.getCurrentState().getValue()].selectPosition = 1;

        KeyEvent e = mock(KeyEvent.class);
        when(e.getKeyCode()).thenReturn(KeyEvent.VK_ENTER);
        gp.inputM.getCurrentInput().keyPressed(e);

        assertEquals(StateManager.gameState.TITLE, gp.stateM.getCurrentState());
        assertEquals(TitleScreen.class, gp.uiM.ui[gp.stateM.getCurrentState().getValue()].getClass());
    }

    @Test
    public void WintoPlay() {
        GamePanel gp = new GamePanel();
        gp.stateM.setCurrentState(StateManager.gameState.WIN);

        gp.uiM.ui[gp.stateM.getCurrentState().getValue()].selectPosition = 0;

        KeyEvent e = mock(KeyEvent.class);
        when(e.getKeyCode()).thenReturn(KeyEvent.VK_ENTER);
        gp.inputM.getCurrentInput().keyPressed(e);

        assertEquals(StateManager.gameState.PLAY, gp.stateM.getCurrentState());
        assertEquals(PlayScreen.class, gp.uiM.ui[gp.stateM.getCurrentState().getValue()].getClass());
    }

    @Test
    public void LosetoTitle() {
        GamePanel gp = new GamePanel();
        gp.stateM.setCurrentState(StateManager.gameState.LOSE);

        gp.uiM.ui[gp.stateM.getCurrentState().getValue()].selectPosition = 1;

        KeyEvent e = mock(KeyEvent.class);
        when(e.getKeyCode()).thenReturn(KeyEvent.VK_ENTER);
        gp.inputM.getCurrentInput().keyPressed(e);

        assertEquals(StateManager.gameState.TITLE, gp.stateM.getCurrentState());
        assertEquals(TitleScreen.class, gp.uiM.ui[gp.stateM.getCurrentState().getValue()].getClass());
    }

    @Test
    public void LosetoPlay() {
        GamePanel gp = new GamePanel();
        gp.stateM.setCurrentState(StateManager.gameState.LOSE);

        gp.uiM.ui[gp.stateM.getCurrentState().getValue()].selectPosition = 0;

        KeyEvent e = mock(KeyEvent.class);
        when(e.getKeyCode()).thenReturn(KeyEvent.VK_ENTER);
        gp.inputM.getCurrentInput().keyPressed(e);

        assertEquals(StateManager.gameState.PLAY, gp.stateM.getCurrentState());
        assertEquals(PlayScreen.class, gp.uiM.ui[gp.stateM.getCurrentState().getValue()].getClass());
    }
}