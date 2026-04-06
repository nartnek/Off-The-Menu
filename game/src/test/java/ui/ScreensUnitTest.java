package ui;
import org.junit.Test;
import org.junit.Before;
import org.mockito.Mockito;

import core.GamePanel;
import entity.PlayerPig;

import java.awt.Graphics2D;
import java.awt.image.BufferedImage;

/**
 * @author nathanomana
 *         Unit tests for User Interface Screens.
 *
 *         Tests UI drawing procedures using headless Graphics2D for line coverage.
 */
public class ScreensUnitTest {

    private GamePanel gp;
    private Graphics2D g2;

    @Before
    public void setUp() {
        gp = Mockito.mock(GamePanel.class);
        
        // Setup a dummy BufferedImage so we can get a real Graphics2D object to test the drawing methods
        BufferedImage image = new BufferedImage(800, 600, BufferedImage.TYPE_INT_ARGB);
        g2 = image.createGraphics();
        
        gp.player = Mockito.mock(PlayerPig.class);
        Mockito.when(gp.player.getScore()).thenReturn(100);

        // Mocking any necessary getters or properties if needed, 
        // GamePanel uses static fields for dimensions though.
    }

    @Test
    public void testLoseScreenDrawing() {
        LoseScreen lose = new LoseScreen(gp);
        
        for (int i = 0; i < lose.totalOptions; i++) {
            lose.selectPosition = i;
            lose.draw(g2);
        }
    }

    @Test
    public void testWinScreenDrawing() {
        WinScreen win = new WinScreen(gp);
        
        for (int i = 0; i < win.totalOptions; i++) {
            win.selectPosition = i;
            win.draw(g2);
        }
    }

    @Test
    public void testPauseScreenDrawing() {
        PauseScreen pause = new PauseScreen(gp);
        
        for (int i = 0; i < pause.totalOptions; i++) {
            pause.selectPosition = i;
            pause.draw(g2);
        }
    }
}
