package ui;
import static org.junit.Assert.*;
import org.junit.Test;

import core.GamePanel;

import org.junit.Before;



public class InterfaceTest {
    public class InterfaceHelper extends Interface {
        public InterfaceHelper(GamePanel gp) {
            super(gp);
            totalOptions = 5;
        }
    }

    InterfaceHelper ui;
    GamePanel gp;

    @Before
    public void setupTests() {
        ui = new InterfaceHelper(gp);
    }

    @Test
    public void moveSelectorUpOnce() {
        ui.moveSelectorUp();

        assertEquals(5, ui.getSelectorPosition());
    }

    @Test
    public void moveSelectorDownOnce() {
        ui.moveSelectorDown();

        assertEquals(1, ui.getSelectorPosition());
    }

    @Test
    public void moveSelectorUpManyTimes() {
        for (int i = 0; i < 10; i++) {
            ui.moveSelectorUp();
        }

        assertEquals(2, ui.getSelectorPosition());
    }

    @Test
    public void moveSelectorDownManyTimes() {
        for (int i = 0; i < 10; i++) {
            ui.moveSelectorDown();
        }

        assertEquals(4, ui.getSelectorPosition());
    }

}
