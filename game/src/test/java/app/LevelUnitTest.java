package app;
import org.junit.Test;

import entity.Farmer;
import entity.PlayerPig;
import object.OBJ_Pig;
import object.OBJ_Trap;
import object.OBJ_Wheat;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Random;

import core.GameMap;
import core.GamePanel;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;

/**
 * Unit tests for Level.
 * Checks spawning, collisions, win/lose logic, and bonus rewards.
 *
 * @author Joshua Tan
 */
public class LevelUnitTest {

    @Test
    public void constructorInitializesEmptyCollections() {
        PlayerPig player = new PlayerPig(3, 1);
        Level level = new Level(player);

        assertSame(player, level.getPlayerPig());
        assertTrue(level.getFarmers().isEmpty());
        assertTrue(level.getTraps().isEmpty());
        assertTrue(level.getPigNPCs().isEmpty());
        assertTrue(level.getBonusRewards().isEmpty());
    }

    @Test(expected = IllegalArgumentException.class)
    public void spawnEntitiesRejectsNullMap() {
        Level level = new Level(new PlayerPig(3, 1));
        level.spawnEntities(null, new GamePanel());
    }

    @Test(expected = IllegalArgumentException.class)
    public void spawnEntitiesRejectsNullPanel() throws Exception {
        Level level = new Level(new PlayerPig(3, 1));
        level.spawnEntities(createMap(new int[][]{
                {1}
        }, new int[][]{
                {0}
        }), null);
    }

    @Test
    public void spawnEntitiesPopulatesAllConfiguredSpawnTypesAndClearsOldOnes() throws Exception {
        GamePanel panel = new GamePanel();
        PlayerPig player = panel.player;
        Level level = new Level(player);
        panel.level = level;

        GameMap firstMap = createMap(new int[][]{
                {1, 2},
                {3, 4}
        }, new int[][]{
                {0, 0},
                {0, 0}
        });

        level.spawnEntities(firstMap, panel);

        assertEquals(0, player.getX());
        assertEquals(0, player.getY());
        assertEquals(1, level.getPigNPCs().size());
        assertEquals(1, level.getTraps().size());
        assertEquals(1, level.getFarmers().size());

        GameMap secondMap = createMap(new int[][]{
                {1, 0},
                {0, 0}
        }, new int[][]{
                {0, 0},
                {0, 0}
        });

        level.spawnEntities(secondMap, panel);

        assertEquals(0, player.getX());
        assertEquals(0, player.getY());
        assertTrue(level.getPigNPCs().isEmpty());
        assertTrue(level.getTraps().isEmpty());
        assertTrue(level.getFarmers().isEmpty());
    }

    @Test(expected = IllegalArgumentException.class)
    public void spawnEntitiesRejectsBadSpawnIdFromMap() throws Exception {
        GamePanel panel = new GamePanel();
        Level level = new Level(panel.player);

        GameMap map = createMap(new int[][]{
                {9}
        }, new int[][]{
                {0}
        });

        level.spawnEntities(map, panel);
    }

    @Test
    public void updateTriggersTrapCollisionRemovesTrapAndSyncsHud() throws Exception {
        GamePanel panel = new GamePanel();
        PlayerPig player = panel.player;
        Level level = new Level(player);
        panel.level = level;

        GameMap map = createMap(new int[][]{
                {0, 0, 0},
                {0, 3, 0},
                {0, 0, 0}
        }, new int[][]{
                {0, 0, 0},
                {0, 0, 0},
                {0, 0, 0}
        });
        level.spawnEntities(map, panel);
        disableBonusRewardSpawning(level);

        panel.getEngine().setPlayerPosition(1, 1);
        level.update(panel.getEngine(), map);

        assertEquals(2, player.getHearts());
        assertTrue(level.getTraps().isEmpty());
        assertEquals(0, panel.remainingPig);
    }

    @Test
    public void updateCollectsPigNpcAndWheatAtPlayerPosition() throws Exception {
        GamePanel panel = new GamePanel();
        PlayerPig player = panel.player;
        Level level = new Level(player);
        panel.level = level;

        GameMap map = createMap(new int[][]{
                {0, 0, 0},
                {0, 2, 0},
                {0, 0, 0}
        }, new int[][]{
                {0, 0, 0},
                {0, 0, 0},
                {0, 0, 0}
        });
        level.spawnEntities(map, panel);
        level.getBonusRewards().add(new OBJ_Wheat(1, 1));
        disableBonusRewardSpawning(level);

        panel.getEngine().setPlayerPosition(1, 1);
        level.update(panel.getEngine(), map);

        assertEquals(1, player.getPigsRescued());
        assertEquals(200, player.getScore());
        assertTrue(level.getPigNPCs().isEmpty());
        assertTrue(level.getBonusRewards().isEmpty());
        assertEquals(1, panel.remainingPig);
    }

    @Test
    public void updateSetsLoseStateWhenPlayerDies() throws Exception {
        GamePanel panel = new GamePanel();
        PlayerPig player = panel.player;
        Level level = new Level(player);
        panel.level = level;

        GameMap map = createMap(new int[][]{
                {0, 0, 0},
                {0, 4, 0},
                {0, 0, 0}
        }, new int[][]{
                {0, 0, 0},
                {0, 0, 0},
                {0, 0, 0}
        });
        level.spawnEntities(map, panel);
        disableBonusRewardSpawning(level);

        panel.getEngine().setPlayerPosition(1, 1);
        level.update(panel.getEngine(), map);

        assertTrue(player.isDead());
        assertEquals(StateManager.gameState.LOSE, panel.stateM.getCurrentState());
    }

    @Test
    public void updateSetsWinStateWhenGoalMetAtWalkableExit() throws Exception {
        GamePanel panel = new GamePanel();
        PlayerPig player = panel.player;
        Level level = new Level(player);
        panel.level = level;

        GameMap map = createMap(new int[][]{
                {0, 0, 0},
                {0, 0, 0},
                {0, 0, 0}
        }, new int[][]{
                {0, 0, 0},
                {0, 0, 0},
                {0, 0, 0}
        });
        level.spawnEntities(map, panel);
        disableBonusRewardSpawning(level);

        player.rescuePig();
        player.rescuePig();
        player.rescuePig();
        panel.getEngine().setPlayerPosition(0, 1);
        level.update(panel.getEngine(), map);

        assertEquals(StateManager.gameState.WIN, panel.stateM.getCurrentState());
    }

    @Test
    public void updateDoesNotWinWhenGoalMetAwayFromExit() throws Exception {
        GamePanel panel = new GamePanel();
        PlayerPig player = panel.player;
        Level level = new Level(player);
        panel.level = level;

        GameMap map = createMap(new int[][]{
                {0, 0, 0},
                {0, 0, 0},
                {0, 0, 0}
        }, new int[][]{
                {0, 0, 0},
                {0, 0, 0},
                {0, 0, 0}
        });
        level.spawnEntities(map, panel);
        disableBonusRewardSpawning(level);

        player.rescuePig();
        player.rescuePig();
        player.rescuePig();
        panel.getEngine().setPlayerPosition(1, 1);
        level.update(panel.getEngine(), map);

        assertEquals(StateManager.gameState.TITLE, panel.stateM.getCurrentState());
    }

    @Test
    public void updateDoesNotWinWhenGoalMetAtBlockedEdge() throws Exception {
        GamePanel panel = new GamePanel();
        PlayerPig player = panel.player;
        Level level = new Level(player);
        panel.level = level;

        GameMap map = createMap(new int[][]{
                {0, 0, 0},
                {0, 0, 0},
                {0, 0, 0}
        }, new int[][]{
                {1, 0, 0},
                {0, 0, 0},
                {0, 0, 0}
        });
        level.spawnEntities(map, panel);
        disableBonusRewardSpawning(level);

        player.rescuePig();
        player.rescuePig();
        player.rescuePig();
        panel.getEngine().setPlayerPosition(0, 0);
        level.update(panel.getEngine(), map);

        assertEquals(StateManager.gameState.TITLE, panel.stateM.getCurrentState());
    }

    @Test
    public void updateRemovesExpiredBonusReward() throws Exception {
        GamePanel panel = new GamePanel();
        PlayerPig player = panel.player;
        Level level = new Level(player);
        panel.level = level;

        GameMap map = createMap(new int[][]{
                {0, 0, 0},
                {0, 0, 0},
                {0, 0, 0}
        }, new int[][]{
                {0, 0, 0},
                {0, 0, 0},
                {0, 0, 0}
        });
        level.spawnEntities(map, panel);
        disableBonusRewardSpawning(level);

        OBJ_Wheat wheat = new OBJ_Wheat(2, 2);
        setRemainingTicks(wheat, 1);
        level.getBonusRewards().add(wheat);

        panel.getEngine().setPlayerPosition(1, 1);
        level.update(panel.getEngine(), map);

        assertTrue(level.getBonusRewards().isEmpty());
    }

    @Test
    public void bonusRewardSpawnCheckReturnsFalseForBlockedOrUsedTiles() throws Exception {
        GamePanel panel = new GamePanel();
        PlayerPig player = panel.player;
        Level level = new Level(player);
        panel.level = level;

        GameMap map = createMap(new int[][]{
                {0, 0, 0},
                {0, 0, 0},
                {0, 0, 0}
        }, new int[][]{
                {1, 0, 0},
                {0, 0, 0},
                {0, 0, 0}
        });
        level.spawnEntities(map, panel);

        player.setPosition(1, 1);
        level.getFarmers().add(new Farmer(2, 1, 7));
        level.getTraps().add(new OBJ_Trap(1, 2));
        level.getPigNPCs().add(new OBJ_Pig(2, 2));
        level.getBonusRewards().add(new OBJ_Wheat(0, 1));

        assertFalse(canSpawnBonusRewardAt(level, map, 0, 0));
        assertFalse(canSpawnBonusRewardAt(level, map, 1, 1));
        assertFalse(canSpawnBonusRewardAt(level, map, 2, 1));
        assertFalse(canSpawnBonusRewardAt(level, map, 1, 2));
        assertFalse(canSpawnBonusRewardAt(level, map, 2, 2));
        assertFalse(canSpawnBonusRewardAt(level, map, 0, 1));
    }

    @Test
    public void bonusRewardSpawnCheckReturnsTrueForOpenTile() throws Exception {
        GamePanel panel = new GamePanel();
        PlayerPig player = panel.player;
        Level level = new Level(player);
        panel.level = level;

        GameMap map = createMap(new int[][]{
                {0, 0, 0},
                {0, 0, 0},
                {0, 0, 0}
        }, new int[][]{
                {0, 0, 0},
                {0, 0, 0},
                {0, 0, 0}
        });
        level.spawnEntities(map, panel);
        player.setPosition(0, 0);

        assertTrue(canSpawnBonusRewardAt(level, map, 2, 2));
    }

    @Test
    public void trySpawnBonusRewardAddsRewardAtGoodTileWhenChanceSucceeds() throws Exception {
        GamePanel panel = new GamePanel();
        PlayerPig player = panel.player;
        Level level = new Level(player);
        panel.level = level;

        GameMap map = createMap(new int[][]{
                {0, 0, 0},
                {0, 0, 0},
                {0, 0, 0}
        }, new int[][]{
                {0, 0, 0},
                {0, 0, 0},
                {0, 0, 0}
        });
        level.spawnEntities(map, panel);
        player.setPosition(0, 0);
        setRandom(level, new TestRandom(0.0, new int[]{2, 1}));

        trySpawnBonusReward(level, map);

        assertEquals(1, level.getBonusRewards().size());
        assertEquals(2, level.getBonusRewards().get(0).getX());
        assertEquals(1, level.getBonusRewards().get(0).getY());
    }

    @Test
    public void trySpawnBonusRewardDoesNothingWhenChanceFails() throws Exception {
        GamePanel panel = new GamePanel();
        PlayerPig player = panel.player;
        Level level = new Level(player);
        panel.level = level;

        GameMap map = createMap(new int[][]{
                {0, 0, 0},
                {0, 0, 0},
                {0, 0, 0}
        }, new int[][]{
                {0, 0, 0},
                {0, 0, 0},
                {0, 0, 0}
        });
        level.spawnEntities(map, panel);
        setRandom(level, new TestRandom(1.0, new int[]{1, 1}));

        trySpawnBonusReward(level, map);

        assertTrue(level.getBonusRewards().isEmpty());
    }

    @Test
    public void trySpawnBonusRewardDoesNothingWhenMaxRewardsReached() throws Exception {
        GamePanel panel = new GamePanel();
        PlayerPig player = panel.player;
        Level level = new Level(player);
        panel.level = level;

        GameMap map = createMap(new int[][]{
                {0, 0, 0},
                {0, 0, 0},
                {0, 0, 0}
        }, new int[][]{
                {0, 0, 0},
                {0, 0, 0},
                {0, 0, 0}
        });
        level.spawnEntities(map, panel);
        for (int i = 0; i < 5; i++) {
            level.getBonusRewards().add(new OBJ_Wheat(i % 3, i / 3));
        }
        setRandom(level, new TestRandom(0.0, new int[]{2, 2}));

        trySpawnBonusReward(level, map);

        assertEquals(5, level.getBonusRewards().size());
    }

    @Test
    public void trySpawnBonusRewardDoesNothingAfterTwentyFailedAttempts() throws Exception {
        GamePanel panel = new GamePanel();
        PlayerPig player = panel.player;
        Level level = new Level(player);
        panel.level = level;

        GameMap map = createMap(new int[][]{
                {0, 0, 0},
                {0, 0, 0},
                {0, 0, 0}
        }, new int[][]{
                {0, 0, 0},
                {0, 0, 0},
                {0, 0, 0}
        });
        level.spawnEntities(map, panel);
        player.setPosition(1, 1);
        setRandom(level, new TestRandom(0.0, new int[]{1, 1}));

        trySpawnBonusReward(level, map);

        assertTrue(level.getBonusRewards().isEmpty());
    }

    private static GameMap createMap(int[][] spawns, int[][] walls) throws Exception {
        int height = walls.length;
        int width = walls[0].length;
        int[][] tiles = new int[height][width];

        Constructor<GameMap> constructor = GameMap.class.getDeclaredConstructor(int[][].class, int[][].class, int[][].class);
        constructor.setAccessible(true);
        return constructor.newInstance(walls, tiles, spawns);
    }

    private static void disableBonusRewardSpawning(Level level) throws Exception {
        Field randomField = Level.class.getDeclaredField("random");
        randomField.setAccessible(true);
        randomField.set(level, new Random() {
            @Override
            public double nextDouble() {
                return 1.0;
            }
        });
    }

    private static boolean canSpawnBonusRewardAt(Level level, GameMap map, int x, int y) throws Exception {
        Method method = Level.class.getDeclaredMethod("canSpawnBonusRewardAt", GameMap.class, int.class, int.class);
        method.setAccessible(true);
        return (boolean) method.invoke(level, map, x, y);
    }

    private static void trySpawnBonusReward(Level level, GameMap map) throws Exception {
        Method method = Level.class.getDeclaredMethod("trySpawnBonusReward", GameMap.class);
        method.setAccessible(true);
        method.invoke(level, map);
    }

    private static void setRemainingTicks(OBJ_Wheat wheat, int value) throws Exception {
        Field field = OBJ_Wheat.class.getDeclaredField("remainingTicks");
        field.setAccessible(true);
        field.setInt(wheat, value);
    }

    private static void setRandom(Level level, Random random) throws Exception {
        Field field = Level.class.getDeclaredField("random");
        field.setAccessible(true);
        field.set(level, random);
    }

    private static class TestRandom extends Random {
        private final double nextDoubleValue;
        private final int[] ints;
        private int index = 0;

        private TestRandom(double nextDoubleValue, int[] ints) {
            this.nextDoubleValue = nextDoubleValue;
            this.ints = ints;
        }

        @Override
        public double nextDouble() {
            return nextDoubleValue;
        }

        @Override
        public int nextInt(int bound) {
            int value = ints[index % ints.length];
            index++;
            return value % bound;
        }
    }
}
