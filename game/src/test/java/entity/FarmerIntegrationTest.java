package entity;
import org.junit.Test;

import app.Direction;
import core.GameEngine;
import core.GamePanel;
import app.Position;

import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.lang.reflect.Field;

import static org.junit.Assert.*;

/**
 * Integration-style tests for Farmer behavior with GameEngine and GamePanel.
 *
 * These tests verify:
 *farmer state after one update tick
 *farmer next move (calculating based on which diection's nextY and nextX is the closest to the player)
 *farmer movement toward the player
 *farmer rendering through draw()
 *farmer hazard effect on PlayerPig
 */
public class FarmerIntegrationTest {

    /**
     * check that after one update tick, a nearby farmer wakes up
     * but does not move yet because movement happens only after enough ticks.
     */
    @Test
    public void updateOneTickWakesFarmerButDoesNotMoveYet() {
        GameEngine engine = new GameEngine();

        // Put player close enough so farmer wakes up
        engine.setPlayerPosition(5, 5);
        Farmer farmer = new Farmer(5, 6, 2);

        farmer.update(engine);

        assertTrue(farmer.isAwake());
        assertEquals(5, farmer.getX());
        assertEquals(6, farmer.getY());
        assertEquals(Direction.DOWN, farmer.getFacing());
    }

    /**
     * checks that (farmer moves toward the player when the internal move counter
     * is ready to trigger movement on the next update.
     */
    @Test
    public void updateMovesFarmerTowardPlayerWhenMoveIntervalReached() throws Exception {
        GameEngine engine = new GameEngine();
        engine.setPlayerPosition(5, 5);

        Farmer farmer = new Farmer(5, 6, 2);

        // Force the farmer to move on the next update call
        Field moveCounterField = Farmer.class.getDeclaredField("moveCounter"); // using this to bypass private field
        moveCounterField.setAccessible(true);
        moveCounterField.setInt(farmer, 16); // next update -> 17, which triggers movement

        farmer.update(engine);

        assertTrue(farmer.isAwake());
        assertEquals(5, farmer.getX());
        assertEquals(5, farmer.getY());
        assertEquals(Direction.UP, farmer.getFacing());
    }

    /**
     * verify that draw() runs without throwing an exception when give a valid graphics context and game panel.
     */
    @Test
    public void drawDoesNotThrowException() {
        GamePanel panel = new GamePanel();
        Farmer farmer = new Farmer(3, 4, 5);

        BufferedImage canvas = new BufferedImage(200, 200, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2 = canvas.createGraphics();

        try {
            farmer.draw(g2, panel, new Position(3, 3));
        } finally {
            g2.dispose();
        }

        assertEquals(3, farmer.getX());
        assertEquals(4, farmer.getY());
    }

    /**
     * triggerHazard() removes all player hearts and kills the player.
     */
    @Test
    public void triggerHazardKillsPlayer() {
        PlayerPig player = new PlayerPig(3, 1, 32);
        Farmer farmer = new Farmer(2, 2, 5);

        farmer.triggerHazard(player);

        assertEquals(0, player.getHearts());
        assertTrue(player.isDead());
    }

    /**
     * Verifies Farmer interaction in a more complete setup using both
     * GameEngine and GamePanel.
     */
    @Test
    public void farmerAttributesCanBeCheckedAfterGameTickWithEngineAndPanel() {
        GameEngine engine = new GameEngine();
        GamePanel panel = new GamePanel();

        engine.setPlayerPosition(10, 10);
        Farmer farmer = new Farmer(10, 11, 3);

        farmer.update(engine);

        assertNotNull(panel);
        assertTrue(farmer.isAwake()); //wake up farmer
        assertEquals(10, farmer.getX());
        assertEquals(11, farmer.getY());
        assertEquals(Direction.DOWN, farmer.getFacing());
    }
}
