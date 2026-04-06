package input;
import org.junit.Test;

import core.GamePanel;

import static org.junit.Assert.*;

import java.awt.Canvas;
import java.awt.event.KeyEvent;

/**
 * Unit tests for InputHandler.
 */
public class InputHandlerTest {


    private static class TestInputHandler extends InputHandler {
        public TestInputHandler(GamePanel gp) {
            super(gp);
        }
    }

    @Test
    public void resetKeyPressResetsAllValues() {
        GamePanel gp = new GamePanel();
        TestInputHandler handler = new TestInputHandler(gp);

        handler.up = true;
        handler.down = true;
        handler.left = true;
        handler.right = true;
        handler.select = true;
        handler.enter = true;
        handler.cluck = true;
        handler.paused = true;

        handler.resetKeyPress();

        assertFalse(handler.up);
        assertFalse(handler.down);
        assertFalse(handler.left);
        assertFalse(handler.right);
        assertFalse(handler.select);
        assertFalse(handler.enter);
        assertFalse(handler.cluck);
        assertFalse(handler.paused);
    }

    @Test
    public void keyReleasedMovementResetsDirections() {
        GamePanel gp = new GamePanel();
        TestInputHandler handler = new TestInputHandler(gp);

        handler.up = true;
        handler.left = true;
        handler.down = true;
        handler.right = true;

        KeyEvent e = new KeyEvent(new Canvas(),
                KeyEvent.KEY_RELEASED, 0, 0, KeyEvent.VK_W, 'W');

        handler.keyReleased(e);

        assertFalse(handler.up);
        assertFalse(handler.left);
        assertFalse(handler.down);
        assertFalse(handler.right);
        assertFalse(handler.select);
    }


    @Test
    public void keyReleasedEscapeResetsPause() {
        GamePanel gp = new GamePanel();
        TestInputHandler handler = new TestInputHandler(gp);

        handler.paused = true;

        KeyEvent e = new KeyEvent(new Canvas(),
                KeyEvent.KEY_RELEASED, 0, 0, KeyEvent.VK_ESCAPE, (char)27);

        handler.keyReleased(e);

        assertFalse(handler.paused);
    }



    @Test
    public void keyReleasedEnterResetsEnter() {
        GamePanel gp = new GamePanel();
        TestInputHandler handler = new TestInputHandler(gp);

        handler.enter = true;

        KeyEvent e = new KeyEvent(new Canvas(),
                KeyEvent.KEY_RELEASED, 0, 0, KeyEvent.VK_ENTER, '\n');

        handler.keyReleased(e);

        assertFalse(handler.enter);
    }



}