package ui;
import org.junit.Test;
import org.junit.Before;
import org.mockito.Mockito;

import core.GameEngine;
import core.GamePanel;
import app.StateManager;
import entity.PlayerPig;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;

/**
 * @author nathanomana
 *         Unit tests for InterfaceManager.
 *
 *         Tests InterfaceManager drawing states corresponding to StateManager.
 */
public class InterfaceManagerUnitTest {

    private GamePanel gp;
    private Graphics2D g2;

    @Before
    public void setUp() {
        // Setup dependencies
        gp = Mockito.mock(GamePanel.class);
        gp.stateM = Mockito.mock(StateManager.class);

        PlayerPig player = Mockito.mock(PlayerPig.class);
        gp.player = player;

        // Setup graphics
        BufferedImage image = new BufferedImage(800, 600, BufferedImage.TYPE_INT_ARGB);
        g2 = image.createGraphics();

        GameEngine engine = Mockito.mock(GameEngine.class);
        Mockito.when(gp.getEngine()).thenReturn(engine);
        Mockito.when(engine.getElapsedTicks()).thenReturn(100);
        Mockito.when(engine.getTicksPerSecond()).thenReturn(60);
    }

    @Test
    public void testDrawStates() {
        InterfaceManager uiM = new InterfaceManager(gp);

        // Test drawing Play State
        Mockito.when(gp.stateM.getCurrentState()).thenReturn(StateManager.gameState.PLAY);
        uiM.draw(g2);

        // Test drawing Title State
        Mockito.when(gp.stateM.getCurrentState()).thenReturn(StateManager.gameState.TITLE);
        uiM.draw(g2);

        Mockito.when(gp.stateM.getCurrentState()).thenReturn(StateManager.gameState.PAUSE);
        uiM.draw(g2);

        Mockito.when(gp.stateM.getCurrentState()).thenReturn(StateManager.gameState.WIN);
        uiM.draw(g2);

        Mockito.when(gp.stateM.getCurrentState()).thenReturn(StateManager.gameState.LOSE);
        uiM.draw(g2);
    }
}
