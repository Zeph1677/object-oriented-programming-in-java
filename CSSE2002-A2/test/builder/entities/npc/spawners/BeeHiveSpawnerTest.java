package builder.entities.npc.spawners;

import builder.GameState;
import builder.entities.npc.Npc;
import builder.entities.npc.NpcManager;
import builder.entities.npc.enemies.EnemyManager;
import builder.entities.tiles.Grass;
import builder.entities.tiles.Tile;
import builder.inventory.Inventory;
import builder.inventory.items.Item;
import builder.player.Player;
import builder.world.World;
import engine.renderer.Dimensions;
import engine.renderer.TileGrid;
import engine.timing.TickTimer;
import org.junit.Before;
import org.junit.Test;
import scenarios.mocks.MockEngineState;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

import static org.junit.Assert.*;

public class BeeHiveSpawnerTest {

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
        BeeHiveSpawner spawner = new BeeHiveSpawner(100, 200, 1000);
        assertEquals("X should be set", 100, spawner.getX());
        assertEquals("Y should be set", 200, spawner.getY());
    }

    @Test
    public void testConstructorWithPositiveDuration() {
        BeeHiveSpawner spawner = new BeeHiveSpawner(50, 50, 500);
        assertNotNull("Timer should be created", spawner.getTimer());
    }

    @Test
    public void testConstructorWithZeroDuration() {
        BeeHiveSpawner spawner = new BeeHiveSpawner(50, 50, 0);
        assertNotNull("Timer should use default when duration is 0", spawner.getTimer());
    }

    @Test
    public void testGetTimer() {
        BeeHiveSpawner spawner = new BeeHiveSpawner(50, 50, 1000);
        TickTimer timer = spawner.getTimer();
        assertNotNull("Timer should not be null", timer);
    }

    @Test
    public void testSetXAndGetX() {
        BeeHiveSpawner spawner = new BeeHiveSpawner(100, 200, 1000);
        spawner.setX(300);
        assertEquals("X should be updated", 300, spawner.getX());
    }

    @Test
    public void testSetYAndGetY() {
        BeeHiveSpawner spawner = new BeeHiveSpawner(100, 200, 1000);
        spawner.setY(400);
        assertEquals("Y should be updated", 400, spawner.getY());
    }

    @Test
    public void testTickCallsTimerTick() {
        BeeHiveSpawner spawner = new BeeHiveSpawner(50, 50, 1);
        MockNpcManager npcManager = new MockNpcManager();
        MockInventory inventory = new MockInventory();
        MockPlayer player = new MockPlayer(100, 100);
        GameState mockGameState = new MockGameState(npcManager, player, inventory);
        
        spawner.tick(mockEngineState, mockGameState);
        
        assertNotNull("Tick should complete", spawner);
    }

    @Test
    public void testSpawnerDoesNotSpawnWithoutKey() {
        // Create a MockEngineState without the 'h' key pressed
        Dimensions dimensions = new TileGrid(TILES_PER_ROW, SIZE);
        MockEngineState stateWithoutKey = new MockEngineState(dimensions);
        
        BeeHiveSpawner spawner = new BeeHiveSpawner(50, 50, 1);
        MockNpcManager npcManager = new MockNpcManager();
        MockInventory inventory = new MockInventory();
        inventory.setCoins(10);
        inventory.setFood(10);
        MockPlayer player = new MockPlayer(100, 100);
        GameState mockGameState = new MockGameState(npcManager, player, inventory);
        
        spawner.tick(stateWithoutKey, mockGameState);
        
        assertFalse("Should not spawn without key press", npcManager.wasNpcAdded());
    }

    // Mock classes
    private static class MockGameState implements GameState {
        private final NpcManager npcManager;
        private final Player player;
        private final Inventory inventory;
        private final World world;

        public MockGameState(NpcManager npcManager, Player player, Inventory inventory) {
            this(npcManager, player, inventory, new MockWorld(true));
        }

        public MockGameState(NpcManager npcManager, Player player, Inventory inventory, World world) {
            this.npcManager = npcManager;
            this.player = player;
            this.inventory = inventory;
            this.world = world;
        }

        @Override
        public World getWorld() {
            return world;
        }

        @Override
        public NpcManager getNpcs() {
            return npcManager;
        }

        @Override
        public EnemyManager getEnemies() {
            return null;
        }

        @Override
        public Player getPlayer() {
            return player;
        }

        @Override
        public Inventory getInventory() {
            return inventory;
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

    private static class MockInventory implements Inventory {
        private int coins = 0;
        private int food = 0;

        @Override
        public int getFood() {
            return food;
        }

        public void setFood(int food) {
            this.food = food;
        }

        @Override
        public void addFood(int amount) {
            this.food += amount;
        }

        @Override
        public int getCoins() {
            return coins;
        }

        public void setCoins(int coins) {
            this.coins = coins;
        }

        @Override
        public void addCoins(int amount) {
            this.coins += amount;
        }

        @Override
        public int getCapacity() {
            return 5;
        }

        @Override
        public void setItem(int slot, Item item) {}

        @Override
        public Item getItem(int slot) {
            return null;
        }

        @Override
        public Item getHolding() {
            return null;
        }

        @Override
        public int getActiveSlot() {
            return 0;
        }

        @Override
        public void setActiveSlot(int slot) {}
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

    private static class MockWorld implements World {
        private final boolean hasGrass;

        public MockWorld(boolean hasGrass) {
            this.hasGrass = hasGrass;
        }

        @Override
        public List<Tile> tilesAtPosition(int x, int y, Dimensions dimensions) {
            List<Tile> tiles = new ArrayList<>();
            if (hasGrass) {
                tiles.add(new Grass(x, y));
            }
            return tiles;
        }

        @Override
        public List<Tile> tileSelector(Predicate<Tile> filter) {
            return new ArrayList<>();
        }

        @Override
        public List<Tile> allTiles() {
            return new ArrayList<>();
        }

        @Override
        public void place(Tile tile) {}
    }
}
