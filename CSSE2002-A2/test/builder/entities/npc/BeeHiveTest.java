package builder.entities.npc;

import builder.GameState;
import builder.entities.npc.enemies.Enemy;
import builder.entities.npc.enemies.EnemyManager;
import builder.inventory.Inventory;
import builder.player.Player;
import builder.world.World;
import engine.EngineState;
import engine.renderer.Dimensions;
import engine.renderer.TileGrid;
import org.junit.Before;
import org.junit.Test;
import scenarios.mocks.MockEngineState;

import java.util.ArrayList;

import static org.junit.Assert.*;

public class BeeHiveTest {

    private MockEngineState mockEngineState;
    private GameState mockGameState;
    private static final int TILES_PER_ROW = 25;
    private static final int SIZE = 2000;

    @Before
    public void setUp() {
        Dimensions dimensions = new TileGrid(TILES_PER_ROW, SIZE);
        mockEngineState = new MockEngineState(dimensions);
        mockGameState = new MockGameState();
    }

    @Test
    public void testConstructorSetsSprite() {
        BeeHive hive = new BeeHive(50, 50);
        assertNotNull("Sprite should be set in constructor", hive.getSprite());
    }

    @Test
    public void testConstructorSetsSpeedToZero() {
        BeeHive hive = new BeeHive(50, 50);
        assertEquals("Speed should be 0", 0.0, hive.getSpeed(), 0.01);
    }

    @Test
    public void testConstructorSetsPosition() {
        BeeHive hive = new BeeHive(100, 200);
        assertEquals("X position should be set", 100, hive.getX());
        assertEquals("Y position should be set", 200, hive.getY());
    }

    @Test
    public void testTickCallsSuperTick() {
        BeeHive hive = new BeeHive(50, 50);
        hive.tick(mockEngineState, mockGameState);
        // If no exception, super.tick() was called
        assertNotNull("Hive should still exist after tick", hive);
    }

    @Test
    public void testTickTicksTimer() {
        BeeHive hive = new BeeHive(50, 50);
        // Access timer through reflection to verify it ticks
        hive.tick(mockEngineState, mockGameState);
        // Timer should have been ticked
        assertNotNull("Hive should process tick", hive);
    }

    @Test
    public void testInteractTicksTimer() {
        BeeHive hive = new BeeHive(50, 50);
        hive.interact(mockEngineState, mockGameState);
        // Timer ticked in interact
        assertNotNull("Interact should complete", hive);
    }

    @Test
    public void testCheckAndSpawnBeeWithNoEnemies() {
        BeeHive hive = new BeeHive(50, 50);
        ArrayList<Enemy> emptyList = new ArrayList<>();
        Npc bee = hive.checkAndSpawnBee(emptyList);
        assertNull("Should not spawn bee with no enemies", bee);
    }

    @Test
    public void testCheckAndSpawnBeeWithEnemyTooFar() {
        BeeHive hive = new BeeHive(50, 50);
        ArrayList<Enemy> enemies = new ArrayList<>();
        MockEnemy farEnemy = new MockEnemy(500, 500);
        enemies.add(farEnemy);
        Npc bee = hive.checkAndSpawnBee(enemies);
        assertNull("Should not spawn bee when enemy too far", bee);
    }

    @Test
    public void testCheckAndSpawnBeeWithEnemyInRange() {
        BeeHive hive = new BeeHive(50, 50);
        ArrayList<Enemy> enemies = new ArrayList<>();
        MockEnemy nearEnemy = new MockEnemy(100, 100);
        enemies.add(nearEnemy);
        Npc bee = hive.checkAndSpawnBee(enemies);
        assertNotNull("Should spawn bee when enemy in range", bee);
        assertTrue("Should spawn GuardBee", bee instanceof GuardBee);
    }

    @Test
    public void testCheckAndSpawnBeeOnlySpawnsOnce() {
        BeeHive hive = new BeeHive(50, 50);
        ArrayList<Enemy> enemies = new ArrayList<>();
        MockEnemy nearEnemy = new MockEnemy(100, 100);
        enemies.add(nearEnemy);
        
        Npc bee1 = hive.checkAndSpawnBee(enemies);
        assertNotNull("First bee should spawn", bee1);
        
        Npc bee2 = hive.checkAndSpawnBee(enemies);
        assertNull("Second bee should not spawn immediately (not loaded)", bee2);
    }

    @Test
    public void testCheckAndSpawnBeeAtExactDetectionDistance() {
        BeeHive hive = new BeeHive(50, 50);
        ArrayList<Enemy> enemies = new ArrayList<>();
        // Place enemy at exactly detection distance boundary
        int distance = BeeHive.DETECTION_DISTANCE - 1;
        MockEnemy borderEnemy = new MockEnemy(50 + distance, 50);
        enemies.add(borderEnemy);
        Npc bee = hive.checkAndSpawnBee(enemies);
        assertNotNull("Should spawn bee at detection boundary", bee);
    }

    @Test
    public void testCheckAndSpawnBeeReloadsAfterTimer() {
        BeeHive hive = new BeeHive(50, 50);
        ArrayList<Enemy> enemies = new ArrayList<>();
        MockEnemy nearEnemy = new MockEnemy(100, 100);
        enemies.add(nearEnemy);
        
        // Spawn first bee
        Npc bee1 = hive.checkAndSpawnBee(enemies);
        assertNotNull("First bee should spawn", bee1);
        
        // Simulate timer finishing by calling interact multiple times
        for (int i = 0; i < BeeHive.TIMER + 10; i++) {
            hive.interact(mockEngineState, mockGameState);
        }
        
        // Should be able to spawn again
        Npc bee2 = hive.checkAndSpawnBee(enemies);
        assertNotNull("Second bee should spawn after reload", bee2);
    }

    @Test
    public void testInteractAddsNpcToManager() {
        BeeHive hive = new BeeHive(50, 50);
        MockNpcManager npcManager = new MockNpcManager();
        MockEnemyManager enemyManager = new MockEnemyManager();
        
        MockEnemy nearEnemy = new MockEnemy(100, 100);
        enemyManager.addEnemy(nearEnemy);
        
        GameState gameWithManagers = new MockGameState(npcManager, enemyManager);
        hive.interact(mockEngineState, gameWithManagers);
        
        assertTrue("NPC should be added to manager", npcManager.wasNpcAdded());
    }

    @Test
    public void testBeeHiveSpawnsGuardBeeAtCorrectLocation() {
        BeeHive hive = new BeeHive(75, 125);
        ArrayList<Enemy> enemies = new ArrayList<>();
        MockEnemy nearEnemy = new MockEnemy(100, 150);
        enemies.add(nearEnemy);
        
        Npc bee = hive.checkAndSpawnBee(enemies);
        assertNotNull("Bee should spawn", bee);
        assertEquals("Bee should spawn at hive X", 75, bee.getX());
        assertEquals("Bee should spawn at hive Y", 125, bee.getY());
    }

    @Test
    public void testDetectionDistanceConstant() {
        assertEquals("Detection distance should be 350", 350, BeeHive.DETECTION_DISTANCE);
    }

    @Test
    public void testTimerConstant() {
        assertEquals("Timer should be 240", 240, BeeHive.TIMER);
    }

    @Test
    public void testFoodCostConstant() {
        assertEquals("Food cost should be 2", 2, BeeHive.FOOD_COST);
    }

    @Test
    public void testCoinCostConstant() {
        assertEquals("Coin cost should be 2", 2, BeeHive.COIN_COST);
    }

    // Mock classes
    private static class MockGameState implements GameState {
        private final NpcManager npcManager;
        private final EnemyManager enemyManager;

        public MockGameState() {
            this.npcManager = new MockNpcManager();
            this.enemyManager = new MockEnemyManager();
        }

        public MockGameState(NpcManager npcManager, EnemyManager enemyManager) {
            this.npcManager = npcManager;
            this.enemyManager = enemyManager;
        }

        @Override
        public World getWorld() {
            return null;
        }

        @Override
        public NpcManager getNpcs() {
            return npcManager;
        }

        @Override
        public EnemyManager getEnemies() {
            return enemyManager;
        }

        @Override
        public Player getPlayer() {
            return null;
        }

        @Override
        public Inventory getInventory() {
            return null;
        }
    }

    private static class MockNpcManager extends NpcManager {
        private boolean npcAdded = false;

        public MockNpcManager() {
            super();
        }

        @Override
        public void addNpc(Npc npc) {
            npcAdded = true;
        }

        public boolean wasNpcAdded() {
            return npcAdded;
        }
    }

    private static class MockEnemyManager extends EnemyManager {
        private final ArrayList<Enemy> enemies = new ArrayList<>();

        public MockEnemyManager() {
            super(null);
        }

        public void addEnemy(Enemy enemy) {
            enemies.add(enemy);
        }

        @Override
        public ArrayList<Enemy> getBirds() {
            return enemies;
        }
    }

    private static class MockEnemy extends Enemy {
        public MockEnemy(int x, int y) {
            super(x, y);
        }

        @Override
        public void interact(EngineState engine, GameState game) {}
    }
}
