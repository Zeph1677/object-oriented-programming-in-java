package builder.entities.npc.spawners;

import builder.GameState;
import builder.entities.npc.NpcManager;
import builder.entities.npc.enemies.Enemy;
import builder.entities.npc.enemies.EnemyManager;
import builder.entities.npc.enemies.Magpie;
import builder.inventory.Inventory;
import builder.player.Player;
import builder.world.World;
import engine.renderer.Dimensions;
import engine.renderer.TileGrid;
import engine.timing.TickTimer;
import org.junit.Before;
import org.junit.Test;
import scenarios.mocks.MockEngineState;

import java.util.ArrayList;

import static org.junit.Assert.*;

public class MagpieSpawnerTest {

    private MockEngineState mockEngineState;
    private static final int TILES_PER_ROW = 25;
    private static final int SIZE = 2000;

    @Before
    public void setUp() {
        Dimensions dimensions = new TileGrid(TILES_PER_ROW, SIZE);
        mockEngineState = new MockEngineState(dimensions);
    }

    @Test
    public void testConstructorSetsPosition() {
        MagpieSpawner spawner = new MagpieSpawner(100, 200, 1000);
        assertEquals("X should be set", 100, spawner.getX());
        assertEquals("Y should be set", 200, spawner.getY());
    }

    @Test
    public void testConstructorWithPositiveDuration() {
        MagpieSpawner spawner = new MagpieSpawner(50, 50, 500);
        assertNotNull("Timer should be created", spawner.getTimer());
    }

    @Test
    public void testConstructorWithZeroDuration() {
        MagpieSpawner spawner = new MagpieSpawner(50, 50, 0);
        assertNotNull("Timer should use default when duration is 0", spawner.getTimer());
    }

    @Test
    public void testGetTimer() {
        MagpieSpawner spawner = new MagpieSpawner(50, 50, 1000);
        TickTimer timer = spawner.getTimer();
        assertNotNull("Timer should not be null", timer);
    }

    @Test
    public void testSetXAndGetX() {
        MagpieSpawner spawner = new MagpieSpawner(100, 200, 1000);
        spawner.setX(300);
        assertEquals("X should be updated", 300, spawner.getX());
    }

    @Test
    public void testSetYAndGetY() {
        MagpieSpawner spawner = new MagpieSpawner(100, 200, 1000);
        spawner.setY(400);
        assertEquals("Y should be updated", 400, spawner.getY());
    }

    @Test
    public void testTickSpawnsMagpieWhenTimerFinished() {
        MagpieSpawner spawner = new MagpieSpawner(50, 50, 1);
        MockPlayer mockPlayer = new MockPlayer(100, 100);
        MockEnemyManager enemyManager = new MockEnemyManager();
        GameState mockGameState = new MockGameState(enemyManager, mockPlayer);
        
        spawner.tick(mockEngineState, mockGameState);
        
        assertTrue("Magpie should be spawned", enemyManager.getSpawnCount() > 0);
    }

    @Test
    public void testSpawnerSetsSpawnCoordinates() {
        MagpieSpawner spawner = new MagpieSpawner(75, 125, 1);
        MockPlayer mockPlayer = new MockPlayer(100, 100);
        MockEnemyManager enemyManager = new MockEnemyManager();
        GameState mockGameState = new MockGameState(enemyManager, mockPlayer);
        
        spawner.tick(mockEngineState, mockGameState);
        
        assertEquals("Spawn X should be set", 75, enemyManager.getSpawnX());
        assertEquals("Spawn Y should be set", 125, enemyManager.getSpawnY());
    }

    @Test
    public void testMockPlayerGettersAndSetters() {
        // Covers MockPlayer#getX and #getY mutated returns
        MockPlayer p = new MockPlayer(10, 20);
        assertEquals("getX should return constructor value", 10, p.getX());
        assertEquals("getY should return constructor value", 20, p.getY());

        p.setX(30);
        p.setY(40);
        assertEquals("getX should reflect setX", 30, p.getX());
        assertEquals("getY should reflect setY", 40, p.getY());
    }

    @Test
    public void testMockPlayerDamageAndID() {
        // Covers MockPlayer#getDamage and #getID mutated returns
        MockPlayer p = new MockPlayer(0, 0);
        assertEquals("getDamage should return 1", 1, p.getDamage());
        assertEquals("getID should return fixed mock id", "mock-player", p.getID());
    }

    // Mock classes
    private static class MockGameState implements GameState {
        private final EnemyManager enemyManager;
        private final Player player;

        public MockGameState(EnemyManager enemyManager, Player player) {
            this.enemyManager = enemyManager;
            this.player = player;
        }

        @Override
        public World getWorld() {
            return null;
        }

        @Override
        public NpcManager getNpcs() {
            return null;
        }

        @Override
        public EnemyManager getEnemies() {
            return enemyManager;
        }

        @Override
        public Player getPlayer() {
            return player;
        }

        @Override
        public Inventory getInventory() {
            return null;
        }
    }

    private static class MockEnemyManager extends EnemyManager {
        private final ArrayList<Enemy> birds = new ArrayList<>();
        private int spawnX;
        private int spawnY;
        private int spawnCount = 0;

        public MockEnemyManager() {
            super(null);
        }

        @Override
        public ArrayList<Enemy> getBirds() {
            return birds;
        }

        @Override
        public int getSpawnX() {
            return spawnX;
        }

        @Override
        public void setSpawnX(int x) {
            this.spawnX = x;
        }

        @Override
        public int getSpawnY() {
            return spawnY;
        }

        @Override
        public void setSpawnY(int y) {
            this.spawnY = y;
        }

        @Override
        public Magpie mkM(Player player) {
            spawnCount++;
            Magpie magpie = new Magpie(spawnX, spawnY, player);
            birds.add(magpie);
            return magpie;
        }

        public int getSpawnCount() {
            return spawnCount;
        }
    }

    private static class MockPlayer implements Player {
        private int x, y;

        public MockPlayer(int x, int y) {
            this.x = x;
            this.y = y;
        }

        @Override
        public int getX() {
            return x;
        }

        @Override
        public int getY() {
            return y;
        }

        @Override
        public void setX(int x) {
            this.x = x;
        }

        @Override
        public void setY(int y) {
            this.y = y;
        }

        @Override
        public int getDamage() {
            return 1;
        }

        @Override
        public String getID() {
            return "mock-player";
        }
    }
}
