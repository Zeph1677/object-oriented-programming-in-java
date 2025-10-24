package builder.entities.npc.enemies;

import builder.GameState;
import builder.entities.npc.NpcManager;
import builder.inventory.Inventory;
import builder.inventory.items.Item;
import builder.player.Player;
import builder.world.World;
import engine.game.HasPosition;
import engine.renderer.Dimensions;
import engine.renderer.TileGrid;
import engine.timing.FixedTimer;
import org.junit.Before;
import org.junit.Test;
import scenarios.mocks.MockEngineState;

import static org.junit.Assert.*;

public class MagpieTest {

    private Magpie magpie;
    private GameState mockGameState;
    private MockEngineState mockEngineState;
    private MockPlayer mockPlayer;
    private MockInventory mockInventory;
    private static final int TILES_PER_ROW = 25;
    private static final int SIZE = 2000;

    @Before
    public void setUp() {
        Dimensions dimensions = new TileGrid(TILES_PER_ROW, SIZE);
        mockEngineState = new MockEngineState(dimensions);
        mockPlayer = new MockPlayer(100, 100);
        mockInventory = new MockInventory();
        mockGameState = new MockGameState(mockPlayer, mockInventory);
    }

    @Test
    public void testConstructorSetsSprite() {
        HasPosition target = createTarget(50, 50);
        magpie = new Magpie(10, 10, target);
        assertNotNull("Sprite should be set in constructor", magpie.getSprite());
    }

    @Test
    public void testConstructorSetsSpriteCorrectly() {
        HasPosition target = createTarget(50, 50);
        magpie = new Magpie(10, 10, target);
        // Ensure exact sprite from gallery to catch removed setSprite in constructor
        assertSame("Constructor should set 'down' sprite", builder.ui.SpriteGallery.magpie.getSprite("down"), magpie.getSprite());
    }

    @Test
    public void testConstructorCalculatesDirection() {
        HasPosition target = createTarget(100, 50);
        magpie = new Magpie(10, 20, target);
        // Direction should be calculated from delta
        double expectedDeltaX = 100 - 10;
        double expectedDeltaY = 50 - 20;
        double expectedDirection = Math.toDegrees(Math.atan2(expectedDeltaY, expectedDeltaX));
        assertEquals("Direction should be calculated correctly", (int) expectedDirection, magpie.getDirection());
    }

    @Test
    public void testConstructorSetsAttackingTrue() {
        HasPosition target = createTarget(50, 50);
        magpie = new Magpie(10, 10, target);
        assertTrue("Magpie should start in attacking state", magpie.isAttacking());
    }

    @Test
    public void testGetLifespanReturnsTimer() {
        HasPosition target = createTarget(50, 50);
        magpie = new Magpie(10, 10, target);
        assertNotNull("Lifespan should not be null", magpie.getLifespan());
    }

    @Test
    public void testSetLifespanChangesTimer() {
        HasPosition target = createTarget(50, 50);
        magpie = new Magpie(10, 10, target);
        FixedTimer newTimer = new FixedTimer(5000);
        magpie.setLifespan(newTimer);
        assertEquals("Lifespan should be updated", newTimer, magpie.getLifespan());
    }

    @Test
    public void testLifespanExpiredMarksForRemoval() {
        HasPosition target = createTarget(50, 50);
        magpie = new Magpie(10, 10, target);
        magpie.setLifespan(new FixedTimer(1));
        magpie.tick(mockEngineState, mockGameState);
        assertTrue("Magpie should be marked for removal after lifespan expires", magpie.isMarkedForRemoval());
    }

    @Test
    public void testGetTrackedTarget() {
        HasPosition target = createTarget(50, 50);
        magpie = new Magpie(10, 10, target);
        assertEquals("Should return tracked target", target, magpie.getTrackedTarget());
    }

    @Test
    public void testSetTrackedTarget() {
        HasPosition target1 = createTarget(50, 50);
        HasPosition target2 = createTarget(100, 100);
        magpie = new Magpie(10, 10, target1);
        magpie.setTrackedTarget(target2);
        assertEquals("Tracked target should be updated", target2, magpie.getTrackedTarget());
    }

    @Test
    public void testIsAttackingInitiallyTrue() {
        HasPosition target = createTarget(50, 50);
        magpie = new Magpie(10, 10, target);
        assertTrue("Magpie should start attacking", magpie.isAttacking());
    }

    @Test
    public void testSetAttackingChangeState() {
        HasPosition target = createTarget(50, 50);
        magpie = new Magpie(10, 10, target);
        magpie.setAttacking(false);
        assertFalse("Attacking state should be false", magpie.isAttacking());
    }

    @Test
    public void testGetCoinsInitiallyZero() {
        HasPosition target = createTarget(50, 50);
        magpie = new Magpie(10, 10, target);
        assertEquals("Coins should start at 0", 0, magpie.getCoins());
    }

    @Test
    public void testSetCoinsUpdatesValue() {
        HasPosition target = createTarget(50, 50);
        magpie = new Magpie(10, 10, target);
        magpie.setCoins(5);
        assertEquals("Coins should be updated", 5, magpie.getCoins());
    }

    @Test
    public void testPlayerCollisionStealsOneCoin() {
        mockPlayer.setPosition(10, 10);
        mockInventory.setCoins(10);
        HasPosition target = createTarget(100, 100);
        magpie = new Magpie(10, 10, target);
        magpie.setAttacking(true);
        magpie.tick(mockEngineState, mockGameState);
        assertEquals("One coin should be stolen", 9, mockInventory.getCoins());
        assertEquals("Magpie should have 1 coin", 1, magpie.getCoins());
    }

    @Test
    public void testPlayerCollisionTransitionsToReturnPhase() {
        mockPlayer.setPosition(10, 10);
        mockInventory.setCoins(5);
        HasPosition target = createTarget(100, 100);
        magpie = new Magpie(10, 10, target);
        magpie.setAttacking(true);
        magpie.tick(mockEngineState, mockGameState);
        assertFalse("Magpie should stop attacking after stealing", magpie.isAttacking());
    }

    @Test
    public void testPlayerCollisionIncreasesSpeed() {
        mockPlayer.setPosition(10, 10);
        mockInventory.setCoins(5);
        HasPosition target = createTarget(100, 100);
        magpie = new Magpie(10, 10, target);
        magpie.setAttacking(true);
        magpie.tick(mockEngineState, mockGameState);
        assertEquals("Speed should increase to 2 after stealing", 2.0, magpie.getSpeed(), 0.01);
    }

    @Test
    public void testNoStealWhenNoCoins() {
        mockPlayer.setPosition(10, 10);
        mockInventory.setCoins(0);
        HasPosition target = createTarget(100, 100);
        magpie = new Magpie(10, 10, target);
        magpie.setAttacking(true);
        magpie.tick(mockEngineState, mockGameState);
        assertTrue("Magpie should still be attacking when no coins", magpie.isAttacking());
        assertEquals("No coins should be stolen", 0, magpie.getCoins());
    }

    @Test
    public void testNoStealWhenNotAttacking() {
        mockPlayer.setPosition(10, 10);
        mockInventory.setCoins(5);
        HasPosition target = createTarget(100, 100);
        magpie = new Magpie(10, 10, target);
        magpie.setAttacking(false);
        int initialCoins = mockInventory.getCoins();
        magpie.tick(mockEngineState, mockGameState);
        assertEquals("No coins should be stolen when not attacking", initialCoins, mockInventory.getCoins());
    }

    @Test
    public void testReturnToSpawnMarksForRemoval() {
        HasPosition target = createTarget(100, 100);
        magpie = new Magpie(10, 10, target);
        magpie.setAttacking(false);
        magpie.setX(10);
        magpie.setY(10);
        magpie.tick(mockEngineState, mockGameState);
        assertTrue("Magpie should be marked for removal at spawn", magpie.isMarkedForRemoval());
    }

    @Test
    public void testReturnToSpawnOnlyWhenNotAttacking() {
        HasPosition target = createTarget(100, 100);
        magpie = new Magpie(10, 10, target);
        magpie.setAttacking(true);
        magpie.setX(10);
        magpie.setY(10);
        magpie.tick(mockEngineState, mockGameState);
        assertFalse("Magpie should not be removed while attacking", magpie.isMarkedForRemoval());
    }

    @Test
    public void testPrematureRemovalReturnsCoins() {
        HasPosition target = createTarget(100, 100);
        magpie = new Magpie(10, 10, target);
        magpie.setCoins(3);
        magpie.setAttacking(true);
        mockInventory.setCoins(5);
        magpie.markForRemoval();
        magpie.tick(mockEngineState, mockGameState);
        assertEquals("Coins should be returned on premature removal", 8, mockInventory.getCoins());
    }

    @Test
    public void testNoPrematureReturnWhenNotAttacking() {
        HasPosition target = createTarget(100, 100);
        magpie = new Magpie(10, 10, target);
        magpie.setCoins(3);
        magpie.setAttacking(false);
        mockInventory.setCoins(5);
        magpie.markForRemoval();
        magpie.tick(mockEngineState, mockGameState);
        assertEquals("Coins should not be returned when not attacking", 5, mockInventory.getCoins());
    }

    @Test
    public void testPerformAttackPhaseSetsDirectionToTarget() {
        mockPlayer.setPosition(100, 50);
        HasPosition target = mockPlayer;
        magpie = new Magpie(10, 10, target);
        magpie.setAttacking(true);
        
        // Calculate expected direction before tick (from magpie start position to target)
        double expectedDeltaX = 100 - 10;
        double expectedDeltaY = 50 - 10;
        double expectedDirection = Math.toDegrees(Math.atan2(expectedDeltaY, expectedDeltaX));
        
        magpie.tick(mockEngineState, mockGameState);
        
        // Direction should be towards target
        assertTrue("Direction should be towards target", Math.abs(magpie.getDirection() - expectedDirection) < 5);
    }

    @Test
    public void testPerformReturnPhaseSetsDirectionToSpawn() {
        HasPosition target = createTarget(100, 100);
        magpie = new Magpie(50, 50, target);
        magpie.setAttacking(false);
        magpie.setX(200);
        magpie.setY(200);
        
        // Calculate expected direction before tick (from current position to spawn)
        double expectedDeltaX = 50 - 200;
        double expectedDeltaY = 50 - 200;
        double expectedDirection = Math.toDegrees(Math.atan2(expectedDeltaY, expectedDeltaX));
        // Normalize to 0-359 range like setDirection() does
        int normalizedDirection = (int) ((((int)expectedDirection % 360) + 360) % 360);
        
        magpie.tick(mockEngineState, mockGameState);
        
        // Direction should be towards spawn (50, 50)
        assertTrue("Direction should be towards spawn", Math.abs(magpie.getDirection() - normalizedDirection) < 5);
    }

    @Test
    public void testUpdateSpriteDirectionDown() {
        mockPlayer.setPosition(10, 100);
        HasPosition target = mockPlayer;
        magpie = new Magpie(10, 10, target);
        magpie.setAttacking(true);
        magpie.tick(mockEngineState, mockGameState);
        assertNotNull("Sprite should be set", magpie.getSprite());
    }

    @Test
    public void testUpdateSpriteDirectionUp() {
        mockPlayer.setPosition(10, 10);
        HasPosition target = mockPlayer;
        magpie = new Magpie(10, 100, target);
        magpie.setAttacking(false);
        magpie.tick(mockEngineState, mockGameState);
        assertNotNull("Sprite should be set", magpie.getSprite());
    }

    @Test
    public void testMoveIsCalled() {
        HasPosition target = createTarget(100, 100);
        magpie = new Magpie(10, 10, target);
        int initialX = magpie.getX();
        int initialY = magpie.getY();
        magpie.tick(mockEngineState, mockGameState);
        // Position should change due to move() being called
        assertTrue("Position should change after tick", 
            magpie.getX() != initialX || magpie.getY() != initialY);
    }

    private HasPosition createTarget(int x, int y) {
        return new HasPosition() {
            public int getX() { return x; }
            public int getY() { return y; }
            public void setX(int x) {}
            public void setY(int y) {}
        };
    }

    // Mock classes
    private static class MockGameState implements GameState {
        private final Player player;
        private final Inventory inventory;

        public MockGameState(Player player, Inventory inventory) {
            this.player = player;
            this.inventory = inventory;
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

    private static class MockPlayer implements Player {
        private int x, y;

        public MockPlayer(int x, int y) {
            this.x = x;
            this.y = y;
        }

        public void setPosition(int x, int y) {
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

    private static class MockInventory implements Inventory {
        private int coins = 10;
        private int food = 0;

        public MockInventory() {
        }

        @Override
        public int getFood() {
            return food;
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
}
