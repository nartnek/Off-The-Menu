package object;
import org.junit.Test;

import entity.PlayerPig;

import static org.junit.Assert.*;

/**
 * @author nimarad
 * test methods for trap object (electric trap)
 */
public class Obj_TrapTest {


    @Test
    public void constructorInitializesDefaults() {
        OBJ_Trap trap = new OBJ_Trap();

        assertEquals("ElectricTrap", trap.name);
        assertTrue(trap.collision);
        assertEquals(25, trap.getScorePenalty());
        assertTrue(trap.isActive());
        assertNotNull(trap.sound);
    }


    @Test
    public void constructorSetsWorldPosition() {
        OBJ_Trap trap = new OBJ_Trap(4, 7);

        assertEquals(4, trap.worldX);
        assertEquals(7, trap.worldY);
    }

    @Test
    public void scorePenaltyGetterSetterWorks() {
        OBJ_Trap trap = new OBJ_Trap();

        trap.setScorePenalty(40);

        assertEquals(40, trap.getScorePenalty());
    }


    @Test
    public void activateAndDeactivateChangeState() {
        OBJ_Trap trap = new OBJ_Trap();

        trap.deactivate();
        assertFalse(trap.isActive());

        trap.activate();
        assertTrue(trap.isActive());
    }


    @Test
    public void triggerHazardDamagesPlayerAndRemovesTrap() {
        OBJ_Trap trap = new OBJ_Trap(2, 3);
        PlayerPig player = new PlayerPig(3, 1, 32);

        trap.triggerHazard(player);

        assertEquals(2, player.getHearts());
        assertFalse(trap.isActive());
        assertEquals(-9999, trap.worldX);
        assertEquals(-9999, trap.worldY);
        assertNull(trap.image);
    }


    @Test
    public void triggerHazardWithNullPlayerDoesNothing() {
        OBJ_Trap trap = new OBJ_Trap(2, 3);

        trap.triggerHazard(null);

        assertTrue(trap.isActive());
        assertEquals(2, trap.worldX);
        assertEquals(3, trap.worldY);
    }


    @Test
    public void removeTrapClearsTrapState() {
        OBJ_Trap trap = new OBJ_Trap(5, 6);

        trap.removeTrap();

        assertFalse(trap.isActive());
        assertEquals(-9999, trap.worldX);
        assertEquals(-9999, trap.worldY);
        assertNull(trap.image);
    }
}