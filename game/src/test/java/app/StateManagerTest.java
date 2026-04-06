package app;
import java.util.Random;
import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;

import input.InputHandler;
import input.PauseInput;
import input.PlayInput;
import input.TitleInput;
import input.WinLoseInput;

import core.GamePanel;

public class StateManagerTest {
    Random randGen;
    GamePanel gp;
    StateManager stateM;

    StateManager.gameState[] states = {
            StateManager.gameState.PLAY,
            StateManager.gameState.PAUSE,
            StateManager.gameState.WIN,
            StateManager.gameState.LOSE,
            StateManager.gameState.TITLE
    };

    @Before
    public void setupTests() {
        randGen = new Random();
        gp = new GamePanel();
        stateM = gp.stateM;
    }

    @Test
    public void changeToNewState() {
        StateManager.gameState prevState = states[randGen.nextInt(states.length)];
        StateManager.gameState currState = states[randGen.nextInt(states.length)];

        while (currState == prevState) {
            currState = states[randGen.nextInt(states.length)];
        }

        stateM.setCurrentState(prevState);
        stateM.setCurrentState(currState);

        assertEquals(prevState, stateM.getPreviousState());
        assertEquals(currState, stateM.getCurrentState());

        InputHandler input = gp.inputM.getCurrentInput();

        switch (currState) {
            case WIN:
            case LOSE:
                assertTrue(input instanceof WinLoseInput);
                break;
            case PAUSE:
                assertTrue(input instanceof PauseInput);
                break;
            case PLAY:
                assertTrue(input instanceof PlayInput);
                break;
            case TITLE:
                assertTrue(input instanceof TitleInput);
                break;
        }
    }

    @Test
    public void revertToPreviousState() {
        StateManager.gameState prevState = states[randGen.nextInt(states.length)];
        StateManager.gameState currState = states[randGen.nextInt(states.length)];

        while (currState == prevState) {
            currState = states[randGen.nextInt(states.length)];
        }

        stateM.setCurrentState(prevState);
        stateM.setCurrentState(currState);
        stateM.revertPreviousState();

        assertEquals(prevState, stateM.getCurrentState());
        assertEquals(currState, stateM.getPreviousState());

        InputHandler input = gp.inputM.getCurrentInput();

        switch (prevState) {
            case WIN:
            case LOSE:
                assertTrue(input instanceof WinLoseInput);
                break;
            case PAUSE:
                assertTrue(input instanceof PauseInput);
                break;
            case PLAY:
                assertTrue(input instanceof PlayInput);
                break;
            case TITLE:
                assertTrue(input instanceof TitleInput);
                break;
        }
    }

    @Test
    public void changeToLoseState() {
        gp.stateM.setCurrentState(StateManager.gameState.LOSE);
        assertEquals(StateManager.gameState.LOSE, gp.stateM.getCurrentState());
    }

    @Test
    public void changeToWinState() {
        gp.stateM.setCurrentState(StateManager.gameState.WIN);
        assertEquals(StateManager.gameState.WIN, gp.stateM.getCurrentState());
    }
}