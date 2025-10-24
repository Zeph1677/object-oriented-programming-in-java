package builder.entities.npc.enemies;

import builder.GameState;
import builder.entities.npc.NpcManager;
import builder.inventory.Inventory;
import builder.inventory.items.Item;
import builder.player.Player;
import builder.world.World;
import engine.EngineState;
import engine.renderer.Dimensions;
import engine.renderer.TileGrid;
import engine.timing.FixedTimer;
import org.junit.Before;
import org.junit.Test;
import scenarios.mocks.MockEngineState;

import static org.junit.Assert.*;
import builder.ui.SpriteGallery;
import engine.art.sprites.Sprite;

/**
 * Comprehensive unit tests for the Eagle class.
 * Tests all methods, conditions, and edge cases to achieve high mutation coverage.
 */
public class EagleTest {

    private EngineState mockEngine;
    private GameState mockGame;
    private MockPlayer mockPlayer;
    private MockInventory mockInventory;
    private static final int TILE_SIZE = 25;

    /**
     * Mock player for testing.
     */
    private static class MockPlayer implements Player {
        private int x;
        private int y;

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

        public void setPosition(int x, int y) {
            this.x = x;
            this.y = y;
        }
    }

    /**
     * Mock inventory for testing.
     */
    private static class MockInventory implements Inventory {
        private int food;
        private int coins;

        public MockInventory(int initialFood) {
            this.food = initialFood;
            this.coins = 0;
        }

        @Override
        public int getFood() {
            return food;
        }

        @Override
        public void addFood(int amount) {
            food = Math.max(0, food + amount);
        }
        
        // Helper method for testing
        public void setFood(int amount) {
            this.food = amount;
        }

        @Override
        public int getCoins() {
            return coins;
        }

        @Override
        public void addCoins(int amount) {
            coins = Math.max(0, coins + amount);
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

    /**
     * Mock game state for testing.
     */
    private static class MockGameState implements GameState {
        private Player player;
        private Inventory inventory;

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

    @Before
    public void setUp() {
        Dimensions dimensions = new TileGrid(TILE_SIZE, 2000);
        mockEngine = new MockEngineState(dimensions);
        mockPlayer = new MockPlayer(100, 100);
        mockInventory = new MockInventory(10);
        mockGame = new MockGameState(mockPlayer, mockInventory);
    }

    /** Normalize an angle to [0, 359]. */
    private static int norm360(int angle) {
        return ((angle % 360) + 360) % 360;
    }

    // ==================== Constructor Tests ====================

    @Test
    public void testConstructorSetsSpeedCorrectly() {
        Eagle eagle = new Eagle(50, 50, mockPlayer);
        assertEquals("Constructor should set attack speed", 2.0, eagle.getSpeed(), 0.01);
    }

    @Test
    public void testConstructorSetsSpriteCorrectly() {
        Eagle eagle = new Eagle(50, 50, mockPlayer);
        assertNotNull("Constructor should set sprite", eagle.getSprite());
        // Ensure the exact sprite from the gallery is used (detect removal of setSprite)
        Sprite expected = SpriteGallery.eagle.getSprite("default");
        assertSame("Constructor should set the default eagle sprite from the gallery", expected, eagle.getSprite());
    }

    @Test
    public void testConstructorSetsDirectionCorrectly() {
        mockPlayer.setPosition(100, 50);
        Eagle eagle = new Eagle(50, 50, mockPlayer);
        // Direction should be set towards target
        int expectedDirection = (int) Math.toDegrees(Math.atan2(0, 50));
        assertEquals("Constructor should set direction towards target",
            norm360(expectedDirection), eagle.getDirection());
    }

    @Test
    public void testConstructorInitializesAttackingStateTrue() {
        Eagle eagle = new Eagle(50, 50, mockPlayer);
        assertTrue("Eagle should start in attacking state", eagle.isAttacking());
    }

    @Test
    public void testConstructorInitializesFoodHeldToZero() {
        Eagle eagle = new Eagle(50, 50, mockPlayer);
        assertEquals("Eagle should start with no food held", 0, eagle.getFoodHeld());
    }

    @Test
    public void testConstructorInitializesFoodReturnedToFalse() {
        Eagle eagle = new Eagle(50, 50, mockPlayer);
        assertFalse("Eagle should start with foodReturned false", eagle.isFoodReturned());
    }

    // ==================== Lifespan Tests ====================

    @Test
    public void testGetLifespanReturnsNonNull() {
        Eagle eagle = new Eagle(50, 50, mockPlayer);
        assertNotNull("getLifespan should return non-null timer", eagle.getLifespan());
    }

    @Test
    public void testSetLifespanChangesTimer() {
        Eagle eagle = new Eagle(50, 50, mockPlayer);
        FixedTimer newTimer = new FixedTimer(100);
        eagle.setLifespan(newTimer);
        assertEquals("setLifespan should change the timer", newTimer, eagle.getLifespan());
    }

    @Test
    public void testLifespanExpiredMarksForRemoval() {
        Eagle eagle = new Eagle(50, 50, mockPlayer);
        eagle.setLifespan(new FixedTimer(1));
        
        assertFalse("Eagle should not be marked for removal initially", eagle.isMarkedForRemoval());
        
        eagle.tick(mockEngine, mockGame);
        
        assertTrue("Eagle should be marked for removal after lifespan expires", eagle.isMarkedForRemoval());
    }

    @Test
    public void testLifespanNotExpiredDoesNotMarkForRemoval() {
        Eagle eagle = new Eagle(50, 50, mockPlayer);
        eagle.setLifespan(new FixedTimer(100));
        
        eagle.tick(mockEngine, mockGame);
        
        assertFalse("Eagle should not be marked for removal when lifespan not expired", eagle.isMarkedForRemoval());
    }

    // ==================== Attack Phase Tests ====================

    @Test
    public void testAttackPhaseMovesTowardsPlayer() {
        mockPlayer.setPosition(200, 200);
        Eagle eagle = new Eagle(50, 50, mockPlayer);
        
        int initialX = eagle.getX();
        int initialY = eagle.getY();
        
        eagle.tick(mockEngine, mockGame);
        
        // Eagle should have moved (position changed)
        assertTrue("Eagle should move during attack phase", 
            eagle.getX() != initialX || eagle.getY() != initialY);
    }

    @Test
    public void testAttackPhaseStealsFood() {
        mockPlayer.setPosition(50, 50);
        Eagle eagle = new Eagle(50, 50, mockPlayer);
        
        int initialFood = mockInventory.getFood();
        
        eagle.tick(mockEngine, mockGame);
        
        assertTrue("Eagle should steal food when touching player", 
            mockInventory.getFood() < initialFood);
        assertTrue("Eagle should hold stolen food", eagle.getFoodHeld() > 0);
    }

    @Test
    public void testAttackPhaseStealsExactlyThreeFood() {
        mockInventory.addFood(10); // Ensure player has enough food
        mockPlayer.setPosition(50, 50);
        Eagle eagle = new Eagle(50, 50, mockPlayer);
        
        int initialFood = mockInventory.getFood();
        
        eagle.tick(mockEngine, mockGame);
        
        assertEquals("Eagle should steal exactly 3 food", 3, initialFood - mockInventory.getFood());
        assertEquals("Eagle should hold exactly 3 food", 3, eagle.getFoodHeld());
    }

    @Test
    public void testAttackPhaseStealsLessFoodWhenPlayerHasLess() {
        mockInventory = new MockInventory(2); // Player only has 2 food
        mockGame = new MockGameState(mockPlayer, mockInventory);
        mockPlayer.setPosition(50, 50);
        Eagle eagle = new Eagle(50, 50, mockPlayer);
        
        eagle.tick(mockEngine, mockGame);
        
        assertEquals("Eagle should steal only available food", 2, eagle.getFoodHeld());
        assertEquals("Player should have no food left", 0, mockInventory.getFood());
    }

    @Test
    public void testAttackPhaseTransitionsToReturnPhase() {
        mockPlayer.setPosition(50, 50);
        Eagle eagle = new Eagle(50, 50, mockPlayer);
        
        assertTrue("Eagle should start in attack phase", eagle.isAttacking());
        
        eagle.tick(mockEngine, mockGame);
        
        assertFalse("Eagle should transition to return phase after stealing", eagle.isAttacking());
    }

    @Test
    public void testAttackPhaseIncreasesSpeedAfterStealing() {
        mockPlayer.setPosition(50, 50);
        Eagle eagle = new Eagle(50, 50, mockPlayer);
        
        eagle.tick(mockEngine, mockGame);
        
        assertEquals("Eagle should increase speed to 4 in return phase", 4.0, eagle.getSpeed(), 0.01);
    }

    @Test
    public void testFoodOnlyStolenOnce() {
        mockPlayer.setPosition(50, 50);
        Eagle eagle = new Eagle(50, 50, mockPlayer);
        
        eagle.tick(mockEngine, mockGame);
        int foodAfterFirstSteal = mockInventory.getFood();
        int heldAfterFirstSteal = eagle.getFoodHeld();
        
        // Tick again while still at same position
        eagle.tick(mockEngine, mockGame);
        
        assertEquals("Food should not be stolen again", foodAfterFirstSteal, mockInventory.getFood());
        assertEquals("Held food should not change", heldAfterFirstSteal, eagle.getFoodHeld());
    }

    // ==================== Return Phase Tests ====================

    @Test
    public void testReturnPhaseMovesTowardsSpawn() {
        mockPlayer.setPosition(50, 50);
        Eagle eagle = new Eagle(50, 50, mockPlayer);
        
        // Trigger attack and transition
        eagle.tick(mockEngine, mockGame);
        
        // Move eagle away from spawn
        eagle.setX(200);
        eagle.setY(200);
        
        int initialX = eagle.getX();
        int initialY = eagle.getY();
        
        eagle.tick(mockEngine, mockGame);
        
        // Eagle should move closer to spawn
        double initialDist = Math.sqrt(Math.pow(initialX - 50, 2) + Math.pow(initialY - 50, 2));
        double newDist = Math.sqrt(Math.pow(eagle.getX() - 50, 2) + Math.pow(eagle.getY() - 50, 2));
        
        assertTrue("Eagle should move towards spawn in return phase", newDist < initialDist);
    }

    @Test
    public void testReturnPhaseRemovesEagleAtSpawn() {
        mockPlayer.setPosition(50, 50);
        Eagle eagle = new Eagle(50, 50, mockPlayer);
        
        // Steal food
        eagle.tick(mockEngine, mockGame);
        
        // Eagle should be at spawn (started at 50,50)
        assertFalse("Eagle should not be marked for removal immediately after stealing", 
            eagle.isMarkedForRemoval());
        
        // One more tick at spawn location
        eagle.tick(mockEngine, mockGame);
        
        assertTrue("Eagle should be marked for removal when at spawn in return phase", 
            eagle.isMarkedForRemoval());
    }

    // ==================== Premature Removal Tests ====================

    @Test
    public void testPrematureRemovalReturnsFoodToPlayer() {
        mockPlayer.setPosition(50, 50);
        Eagle eagle = new Eagle(50, 50, mockPlayer);
        
        // Steal food
        eagle.tick(mockEngine, mockGame);
        
        int foodAfterSteal = mockInventory.getFood();
        int stolenFood = eagle.getFoodHeld();
        
        // Move eagle away from spawn
        eagle.setX(200);
        eagle.setY(200);
        
        // Mark for removal (simulating being killed)
        eagle.markForRemoval();
        
        // Tick to process premature removal
        eagle.tick(mockEngine, mockGame);
        
        assertEquals("Food should be returned to player", 
            foodAfterSteal + stolenFood, mockInventory.getFood());
        assertTrue("Food returned flag should be set", eagle.isFoodReturned());
    }

    @Test
    public void testPrematureRemovalDoesNotReturnFoodAtSpawn() {
        mockPlayer.setPosition(50, 50);
        Eagle eagle = new Eagle(50, 50, mockPlayer);
        
        // Steal food
        eagle.tick(mockEngine, mockGame);
        
        int foodAfterSteal = mockInventory.getFood();
        
        // Eagle is at spawn, mark for removal
        eagle.markForRemoval();
        
        // Tick to process
        eagle.tick(mockEngine, mockGame);
        
        assertEquals("Food should not be returned when removed at spawn", 
            foodAfterSteal, mockInventory.getFood());
    }

    @Test
    public void testPrematureRemovalDoesNotReturnFoodTwice() {
        mockPlayer.setPosition(50, 50);
        Eagle eagle = new Eagle(50, 50, mockPlayer);
        
        // Steal food
        eagle.tick(mockEngine, mockGame);
        
        // Move away from spawn
        eagle.setX(200);
        eagle.setY(200);
        
        // Mark for removal
        eagle.markForRemoval();
        eagle.tick(mockEngine, mockGame);
        
        int foodAfterReturn = mockInventory.getFood();
        
        // Tick again
        eagle.tick(mockEngine, mockGame);
        
        assertEquals("Food should not be returned twice", 
            foodAfterReturn, mockInventory.getFood());
    }

    @Test
    public void testNoPrematureRemovalDuringAttackPhase() {
        mockPlayer.setPosition(200, 200);
        Eagle eagle = new Eagle(50, 50, mockPlayer);
        
        int initialFood = mockInventory.getFood();
        
        // Mark for removal during attack phase
        eagle.markForRemoval();
        eagle.tick(mockEngine, mockGame);
        
        assertEquals("No food should be returned during attack phase", 
            initialFood, mockInventory.getFood());
    }

    // ==================== Sprite Update Tests ====================

    @Test
    public void testSpriteUpdatesBasedOnPlayerPositionDuringAttack() {
        // Player above eagle
        mockPlayer.setPosition(50, 100);
        Eagle eagle = new Eagle(50, 50, mockPlayer);
        
        eagle.tick(mockEngine, mockGame);
        
        assertNotNull("Sprite should be set for down direction", eagle.getSprite());
    }

    @Test
    public void testSpriteUpdatesBasedOnPlayerPositionBelowDuringAttack() {
        // Player below eagle
        mockPlayer.setPosition(50, 40);
        Eagle eagle = new Eagle(50, 50, mockPlayer);
        
        eagle.tick(mockEngine, mockGame);
        
        assertNotNull("Sprite should be set for up direction", eagle.getSprite());
    }

    @Test
    public void testSpriteUpdatesBasedOnSpawnPositionDuringReturn() {
        // Start at high Y, spawn at low Y
        mockPlayer.setPosition(100, 100);
        Eagle eagle = new Eagle(50, 50, mockPlayer);
        
        // Trigger steal and return
        mockPlayer.setPosition(100, 100);
        eagle.tick(mockEngine, mockGame);
        
        // Move eagle above spawn
        eagle.setX(50);
        eagle.setY(150);
        
        eagle.tick(mockEngine, mockGame);
        
        assertNotNull("Sprite should be set for up direction in return phase", eagle.getSprite());
    }

    @Test
    public void testSpriteUpdatesWhenSpawnBelowDuringReturn() {
        // Spawn above current position
        mockPlayer.setPosition(50, 50);
        Eagle eagle = new Eagle(50, 100, mockPlayer);
        
        // Steal food
        eagle.tick(mockEngine, mockGame);
        
        // Move eagle below spawn
        eagle.setX(50);
        eagle.setY(20);
        
        eagle.tick(mockEngine, mockGame);
        
        assertNotNull("Sprite should be set for down direction in return phase", eagle.getSprite());
    }

    // ==================== Reflection-based private method coverage ====================

    @Test
    public void testSetDirectionToWithHasPositionUsesCalculateDirection() throws Exception {
        MockPlayer target = new MockPlayer(200, 100);
        Eagle eagle = new Eagle(50, 50, mockPlayer);

        java.lang.reflect.Method m = Eagle.class.getDeclaredMethod("setDirectionTo", engine.game.HasPosition.class);
        m.setAccessible(true);
        m.invoke(eagle, target);

        int expected = (int) Math.toDegrees(Math.atan2(target.getY() - eagle.getY(), target.getX() - eagle.getX()));
        assertEquals("setDirectionTo(HasPosition) should set direction towards target",
            norm360(expected), eagle.getDirection());
    }

    @Test
    public void testSetDirectionToWithCoordinatesSetsDirection() throws Exception {
        Eagle eagle = new Eagle(10, 10, mockPlayer);
        java.lang.reflect.Method m = Eagle.class.getDeclaredMethod("setDirectionTo", double.class, double.class);
        m.setAccessible(true);
        m.invoke(eagle, 30.0, 50.0);

        int expected = (int) Math.toDegrees(Math.atan2(50.0 - eagle.getY(), 30.0 - eagle.getX()));
        assertEquals("setDirectionTo(x,y) should set direction towards coordinates",
            norm360(expected), eagle.getDirection());
    }

    @Test
    public void testUpdateMovementAndSpriteCallsMoveAndUpdatesSprite() throws Exception {
        Eagle eagle = new Eagle(50, 50, mockPlayer);
        // ensure attacking so sprite uses player position logic
        mockPlayer.setPosition(100, 100);

        int beforeX = eagle.getX();
        int beforeY = eagle.getY();

        java.lang.reflect.Method m = Eagle.class.getDeclaredMethod("updateMovementAndSprite");
        m.setAccessible(true);
        m.invoke(eagle);

        assertTrue("updateMovementAndSprite should move the eagle", eagle.getX() != beforeX || eagle.getY() != beforeY);
        assertNotNull("updateMovementAndSprite should set a sprite", eagle.getSprite());
    }

    @Test
    public void testUpdateSpriteDirectionBothPhases() throws Exception {
        Eagle eagle = new Eagle(50, 50, mockPlayer);
        // attacking phase
        java.lang.reflect.Method m = Eagle.class.getDeclaredMethod("updateSpriteDirection");
        m.setAccessible(true);
        mockPlayer.setPosition(50, 100); // below eagle
        m.invoke(eagle);
        assertNotNull("Sprite should be set in attack phase (down)", eagle.getSprite());

        // return phase: set attacking=false
        java.lang.reflect.Field f = Eagle.class.getDeclaredField("attacking");
        f.setAccessible(true);
        f.setBoolean(eagle, false);
        // ensure spawn is above current pos
        eagle.setY(10);
        m.invoke(eagle);
        assertNotNull("Sprite should be set in return phase", eagle.getSprite());
    }

    @Test
    public void testPerformAttackPhaseReflectionStealsAndTransitions() throws Exception {
        MockInventory inv = new MockInventory(10);
        MockGameState gs = new MockGameState(mockPlayer, inv);
        mockPlayer.setPosition(50, 50);
        Eagle eagle = new Eagle(50, 50, mockPlayer);

        java.lang.reflect.Method m = Eagle.class.getDeclaredMethod("performAttackPhase", EngineState.class, GameState.class);
        m.setAccessible(true);
        m.invoke(eagle, mockEngine, gs);

        assertTrue("performAttackPhase should steal food when touching player", eagle.getFoodHeld() > 0);
        assertFalse("performAttackPhase should transition to return phase after stealing", eagle.isAttacking());
    }

    @Test
    public void testPerformReturnPhaseReflectionRemovesAtSpawn() throws Exception {
        Eagle eagle = new Eagle(50, 50, mockPlayer);
        // force return phase
        java.lang.reflect.Field f = Eagle.class.getDeclaredField("attacking");
        f.setAccessible(true);
        f.setBoolean(eagle, false);

        java.lang.reflect.Method m = Eagle.class.getDeclaredMethod("performReturnPhase", EngineState.class);
        m.setAccessible(true);
        // eagle is at spawn initially
        m.invoke(eagle, mockEngine);

        assertTrue("performReturnPhase should mark for removal when at spawn", eagle.isMarkedForRemoval());
    }

    // ==================== Distance and Touching Tests ====================

    @Test
    public void testIsTouchingPlayerReturnsTrueWhenClose() {
        mockPlayer.setPosition(50 + TILE_SIZE - 1, 50);
        Eagle eagle = new Eagle(50, 50, mockPlayer);
        
        eagle.tick(mockEngine, mockGame);
        
        // Food should be stolen, indicating player was touched
        assertTrue("Eagle should detect touching player", eagle.getFoodHeld() > 0);
    }

    @Test
    public void testIsTouchingPlayerReturnsFalseWhenFar() {
        mockPlayer.setPosition(200, 200);
        Eagle eagle = new Eagle(50, 50, mockPlayer);
        
        eagle.tick(mockEngine, mockGame);
        
        // No food stolen, player not touched
        assertEquals("Eagle should not detect touching player when far", 0, eagle.getFoodHeld());
    }

    @Test
    public void testIsAtSpawnReturnsTrueWhenClose() {
        mockPlayer.setPosition(50, 50);
        Eagle eagle = new Eagle(50, 50, mockPlayer);
        
        // Steal food and transition to return phase
        eagle.tick(mockEngine, mockGame);
        
        // Eagle should be at spawn and remove itself
        eagle.tick(mockEngine, mockGame);
        
        assertTrue("Eagle should detect being at spawn", eagle.isMarkedForRemoval());
    }

    @Test
    public void testIsAtSpawnReturnsFalseWhenFar() {
        mockPlayer.setPosition(50, 50);
        Eagle eagle = new Eagle(50, 50, mockPlayer);
        
        // Steal and transition
        eagle.tick(mockEngine, mockGame);
        
        // Move far from spawn
        eagle.setX(200);
        eagle.setY(200);
        
        eagle.tick(mockEngine, mockGame);
        
        assertFalse("Eagle should not detect being at spawn when far", eagle.isMarkedForRemoval());
    }

    // ==================== Edge Cases and Integration Tests ====================

    @Test
    public void testEagleWithZeroFoodInInventory() {
        mockInventory = new MockInventory(0);
        mockGame = new MockGameState(mockPlayer, mockInventory);
        mockPlayer.setPosition(50, 50);
        Eagle eagle = new Eagle(50, 50, mockPlayer);
        
        eagle.tick(mockEngine, mockGame);
        
        assertEquals("Eagle should steal 0 food when inventory empty", 0, eagle.getFoodHeld());
        assertEquals("Inventory should remain at 0", 0, mockInventory.getFood());
    }

    @Test
    public void testMultipleTicksCompleteFullCycle() {
        mockPlayer.setPosition(50, 50);
        Eagle eagle = new Eagle(50, 50, mockPlayer);
        
        // First tick: steal food
        eagle.tick(mockEngine, mockGame);
        assertTrue("Food should be stolen", eagle.getFoodHeld() > 0);
        assertFalse("Should transition to return phase", eagle.isAttacking());
        
        // Second tick: remove at spawn
        eagle.tick(mockEngine, mockGame);
        assertTrue("Should be marked for removal at spawn", eagle.isMarkedForRemoval());
    }

    @Test
    public void testEagleAtDifferentSpawnLocations() {
        mockPlayer.setPosition(200, 200);
        Eagle eagle = new Eagle(150, 150, mockPlayer);
        
        assertEquals("Spawn X should be 150", 150, eagle.getSpawnX());
        assertEquals("Spawn Y should be 150", 150, eagle.getSpawnY());
    }

    @Test
    public void testDirectionCalculationAccuracy() {
        mockPlayer.setPosition(100, 50);
        Eagle eagle = new Eagle(50, 50, mockPlayer);
        
        // Expected direction: 0 degrees (straight right)
        int expectedDirection = (int) Math.toDegrees(Math.atan2(0, 50));
        assertEquals("Direction should be calculated correctly",
            norm360(expectedDirection), eagle.getDirection());
    }

    @Test
    public void testSpeedChangeOnTransition() {
        mockPlayer.setPosition(50, 50);
        Eagle eagle = new Eagle(50, 50, mockPlayer);
        
        assertEquals("Initial speed should be 2", 2.0, eagle.getSpeed(), 0.01);
        
        eagle.tick(mockEngine, mockGame);
        
        assertEquals("Speed should change to 4 after transition", 4.0, eagle.getSpeed(), 0.01);
    }

    @Test
    public void testTickCallsSuperTick() {
        mockPlayer.setPosition(200, 200);
        Eagle eagle = new Eagle(50, 50, mockPlayer);
        eagle.setLifespan(new FixedTimer(1000));
        
        int initialX = eagle.getX();
        int initialY = eagle.getY();
        
        eagle.tick(mockEngine, mockGame);
        
        // Position should change due to movement
        assertTrue("Tick should process movement", 
            eagle.getX() != initialX || eagle.getY() != initialY);
    }

    @Test
    public void testLifespanTicksEachTick() {
        mockPlayer.setPosition(200, 200);
        Eagle eagle = new Eagle(50, 50, mockPlayer);
        FixedTimer timer = new FixedTimer(2);
        eagle.setLifespan(timer);
        
        assertFalse("Lifespan should not be finished initially", timer.isFinished());
        
        eagle.tick(mockEngine, mockGame);
        assertFalse("Lifespan should not be finished after 1 tick", timer.isFinished());
        
        eagle.tick(mockEngine, mockGame);
        assertTrue("Lifespan should be finished after 2 ticks", timer.isFinished());
    }

    @Test
    public void testGettersReturnCorrectValues() {
        mockPlayer.setPosition(50, 50);
        Eagle eagle = new Eagle(50, 50, mockPlayer);
        
        assertTrue("isAttacking should return true initially", eagle.isAttacking());
        assertEquals("getFoodHeld should return 0 initially", 0, eagle.getFoodHeld());
        assertFalse("isFoodReturned should return false initially", eagle.isFoodReturned());
        
        eagle.tick(mockEngine, mockGame);
        
        assertFalse("isAttacking should return false after stealing", eagle.isAttacking());
        assertTrue("getFoodHeld should return positive value", eagle.getFoodHeld() > 0);
    }

    @Test
    public void testSpriteDirectionUpCondition() {
        // Player below eagle (y < eagle.y)
        mockPlayer.setPosition(50, 20);
        Eagle eagle = new Eagle(50, 50, mockPlayer);
        
        eagle.tick(mockEngine, mockGame);
        
        assertNotNull("Sprite should be set for upward movement", eagle.getSprite());
    }

    @Test
    public void testSpriteDirectionDownCondition() {
        // Player above eagle (y > eagle.y)
        mockPlayer.setPosition(50, 80);
        Eagle eagle = new Eagle(50, 50, mockPlayer);
        
        eagle.tick(mockEngine, mockGame);
        
        assertNotNull("Sprite should be set for downward movement", eagle.getSprite());
    }

    @Test
    public void testReturnPhaseUpSprite() {
        mockPlayer.setPosition(50, 50);
        Eagle eagle = new Eagle(50, 10, mockPlayer); // Spawn below current position
        
        // Steal food
        eagle.tick(mockEngine, mockGame);
        
        // Current position is above spawn
        eagle.setY(50);
        
        eagle.tick(mockEngine, mockGame);
        
        assertNotNull("Sprite should be set for upward return", eagle.getSprite());
    }

    @Test
    public void testReturnPhaseDownSprite() {
        mockPlayer.setPosition(50, 50);
        Eagle eagle = new Eagle(50, 100, mockPlayer); // Spawn above current position
        
        // Steal food
        eagle.tick(mockEngine, mockGame);
        
        // Current position is below spawn
        eagle.setY(50);
        
        eagle.tick(mockEngine, mockGame);
        
        assertNotNull("Sprite should be set for downward return", eagle.getSprite());
    }

    @Test
    public void testConditionalBranchesInStealFood() {
        // Test foodHeld == 0 branch
        mockPlayer.setPosition(50, 50);
        Eagle eagle = new Eagle(50, 50, mockPlayer);
        
        assertEquals("foodHeld should be 0", 0, eagle.getFoodHeld());
        
        eagle.tick(mockEngine, mockGame);
        
        assertTrue("foodHeld should be greater than 0 after steal", eagle.getFoodHeld() > 0);
    }

    @Test
    public void testFoodReturnedFlagPreventsDoubleReturn() {
        mockPlayer.setPosition(50, 50);
        Eagle eagle = new Eagle(50, 50, mockPlayer);
        
        // Steal food
        eagle.tick(mockEngine, mockGame);
        
        // Move away and mark for removal
        eagle.setX(200);
        eagle.setY(200);
        eagle.markForRemoval();
        
        int foodBefore = mockInventory.getFood();
        eagle.tick(mockEngine, mockGame);
        int foodAfter = mockInventory.getFood();
        
        assertTrue("Food should be returned once", foodAfter > foodBefore);
        
        // Tick again
        int foodBeforeSecond = mockInventory.getFood();
        eagle.tick(mockEngine, mockGame);
        
        assertEquals("Food should not be returned again", foodBeforeSecond, mockInventory.getFood());
    }

    // ==================== Additional Mutation Coverage Tests ====================

    @Test
    public void testConstructorSetDirectionRemovalDetection() {
        // This test detects removal of setDirection in constructor (line 74)
        mockPlayer.setPosition(100, 100);
        Eagle eagle = new Eagle(50, 50, mockPlayer);
        
        // Verify direction is not default (0)
        int expectedDirection = (int) Math.toDegrees(Math.atan2(50, 50));
        assertEquals("Constructor must call setDirection to set proper initial direction", 
            norm360(expectedDirection), eagle.getDirection());
        
        // Direction should be towards the target, not random or zero
        assertNotEquals("Direction should not be zero if target is not at same position", 
            0, eagle.getDirection());
    }

    @Test
    public void testCheckLifespanExpiredReturnValue() {
        // Tests the return value mutation on line 109
        mockPlayer.setPosition(200, 200);
        Eagle eagle = new Eagle(50, 50, mockPlayer);
        eagle.setLifespan(new FixedTimer(1000));
        
        // Before expiration, eagle should continue normal behavior
        int xBefore = eagle.getX();
        eagle.tick(mockEngine, mockGame);
        
        // Eagle should have moved (not immediately return)
        assertTrue("Eagle should move when lifespan not expired", 
            eagle.getX() != xBefore || eagle.getY() != eagle.getSpawnY());
    }

    @Test
    public void testHandlePrematureRemovalConditionalBranches() {
        // Test the conditional at line 173: !isAtSpawn(engine) && !foodReturned
        mockPlayer.setPosition(50, 50);
        Eagle eagle = new Eagle(50, 50, mockPlayer);
        
        // Steal food
        eagle.tick(mockEngine, mockGame);
        
        // Test branch: marked for removal, NOT at spawn, NOT food returned
        eagle.setX(200);
        eagle.setY(200);
        eagle.markForRemoval();
        
        int foodBefore = mockInventory.getFood();
        eagle.tick(mockEngine, mockGame);
        
        assertTrue("Food should be returned when: marked AND not at spawn AND not returned yet", 
            mockInventory.getFood() > foodBefore);
        assertTrue("foodReturned flag should be set", eagle.isFoodReturned());
    }

    @Test
    public void testStealFoodConditionalWithZeroFoodHeld() {
        // Test the conditional at line 200: this.foodHeld == 0
        mockPlayer.setPosition(50, 50);
        Eagle eagle = new Eagle(50, 50, mockPlayer);
        
        assertEquals("foodHeld should be 0 initially", 0, eagle.getFoodHeld());
        
        int foodBefore = mockInventory.getFood();
        eagle.tick(mockEngine, mockGame);
        
        // Food should have been stolen
        assertTrue("Food should be stolen when foodHeld == 0", 
            mockInventory.getFood() < foodBefore);
        assertTrue("foodHeld should now be > 0", eagle.getFoodHeld() > 0);
    }

    @Test
    public void testPerformAttackPhaseCallsSetDirectionTo() {
        // Detects removal of setDirectionTo call at line 137
        mockPlayer.setPosition(200, 150);
        Eagle eagle = new Eagle(50, 50, mockPlayer);
        
        // Set a different direction initially
        eagle.setDirection(180);
        
        eagle.tick(mockEngine, mockGame);
        
        // Direction should have been updated towards player
        int expectedDirection = (int) Math.toDegrees(Math.atan2(100, 150));
        assertEquals("performAttackPhase must call setDirectionTo to update direction",
            norm360(expectedDirection), eagle.getDirection());
    }

    @Test
    public void testPerformReturnPhaseCallsSetDirectionTo() {
        // Detects removal of setDirectionTo call at line 148
        mockPlayer.setPosition(50, 50);
        Eagle eagle = new Eagle(100, 100, mockPlayer);
        
        // Steal food to enter return phase
        eagle.tick(mockEngine, mockGame);
        
        // Move eagle away from spawn to test direction update
        eagle.setX(200);
        eagle.setY(200);
        
        // Tick again to update direction in return phase
        eagle.tick(mockEngine, mockGame);
        
        // Now in return phase, direction should point towards spawn (100, 100)
        // Direction from (200, 200) to (100, 100) = atan2(-100, -100) = -135 degrees
        int expectedDirection = (int) Math.toDegrees(Math.atan2(-100, -100));
        assertEquals("performReturnPhase must call setDirectionTo to update direction",
            norm360(expectedDirection), eagle.getDirection());
    }

    @Test
    public void testUpdateMovementAndSpriteCallsMove() {
        // Detects removal of move() call at line 129
        mockPlayer.setPosition(200, 200);
        Eagle eagle = new Eagle(50, 50, mockPlayer);
        
        int xBefore = eagle.getX();
        int yBefore = eagle.getY();
        
        eagle.tick(mockEngine, mockGame);
        
        // Position should have changed due to move() call
        assertTrue("updateMovementAndSprite must call move()", 
            eagle.getX() != xBefore || eagle.getY() != yBefore);
    }

    @Test
    public void testUpdateMovementAndSpriteCallsUpdateSpriteDirection() {
        // Detects removal of updateSpriteDirection() call at line 130
        mockPlayer.setPosition(50, 100);
        Eagle eagle = new Eagle(50, 50, mockPlayer);
        
        // Set sprite to null to detect if it gets updated
        eagle.setSprite(null);
        
        eagle.tick(mockEngine, mockGame);
        
        // Sprite should be set by updateSpriteDirection
        assertNotNull("updateMovementAndSprite must call updateSpriteDirection", 
            eagle.getSprite());
    }

    @Test
    public void testUpdateSpriteDirectionInAttackPhase() {
        // Tests sprite update logic at lines 158-163
        mockPlayer.setPosition(50, 100);
        Eagle eagle = new Eagle(50, 50, mockPlayer);
        
        assertTrue("Eagle should be in attack phase", eagle.isAttacking());
        
        eagle.tick(mockEngine, mockGame);
        
        // Determine expected sprite based on actual relation after tick
        Sprite expectedSprite = (mockPlayer.getY() > eagle.getY())
                ? SpriteGallery.eagle.getSprite("down")
                : SpriteGallery.eagle.getSprite("up");
        assertSame("Sprite must match relation to player after tick",
            expectedSprite, eagle.getSprite());
    }

    @Test
    public void testUpdateSpriteDirectionInReturnPhaseUpwards() {
        // Tests sprite update in return phase, lines 158-163
        mockPlayer.setPosition(50, 50);
        Eagle eagle = new Eagle(50, 100, mockPlayer);
        
        // Steal and enter return phase
        eagle.tick(mockEngine, mockGame);
        
        // Now eagle is at y=100, spawn is at y=100
        // Move eagle down to y=50
        eagle.setY(50);
        
        eagle.tick(mockEngine, mockGame);
        
        // Determine expected sprite based on actual relation to spawn after tick
        Sprite expectedReturnSprite = (eagle.getSpawnY() > eagle.getY())
                ? SpriteGallery.eagle.getSprite("down")
                : SpriteGallery.eagle.getSprite("up");
        assertSame("Sprite must match relation to spawn after tick",
            expectedReturnSprite, eagle.getSprite());
    }

    @Test
    public void testUpdateSpriteDirectionInReturnPhaseDownwards() {
        // Tests sprite update in return phase for upward movement
        mockPlayer.setPosition(50, 50);
        Eagle eagle = new Eagle(50, 50, mockPlayer);
        
        // Steal and enter return phase
        eagle.tick(mockEngine, mockGame);
        
        // Move eagle above spawn
        eagle.setY(100);
        
        eagle.tick(mockEngine, mockGame);
        
        // Determine expected sprite based on actual relation to spawn after tick
        Sprite expectedReturnSprite2 = (eagle.getSpawnY() < eagle.getY())
                ? SpriteGallery.eagle.getSprite("up")
                : SpriteGallery.eagle.getSprite("down");
        assertSame("Sprite must match relation to spawn after tick",
            expectedReturnSprite2, eagle.getSprite());
    }

    @Test
    public void testTickCallsEnemyTick() {
        // Detects removal of super.tick() call at line 89
        mockPlayer.setPosition(200, 200);
        Eagle eagle = new Eagle(50, 50, mockPlayer);
        
        // Enemy.tick should process movement
        int xBefore = eagle.getX();
        int yBefore = eagle.getY();
        
        eagle.tick(mockEngine, mockGame);
        
        // Position should change (movement processed by Enemy.tick -> Npc.tick)
        assertTrue("tick() must call super.tick() which processes movement", 
            eagle.getX() != xBefore || eagle.getY() != yBefore);
    }

    @Test
    public void testTickEarlyReturnWhenLifespanExpired() {
        // Tests early return at line 91
        mockPlayer.setPosition(200, 200);
        Eagle eagle = new Eagle(50, 50, mockPlayer);
        eagle.setLifespan(new FixedTimer(1));
        
        eagle.tick(mockEngine, mockGame);
        
        assertTrue("Should mark for removal when lifespan expired", 
            eagle.isMarkedForRemoval());
    }
    
    @Test
    public void testCheckLifespanExpiredReturnsFalse() {
        // Tests line 109: replaced boolean return with false
        // When lifespan is NOT expired, checkLifespanExpired should return false
        mockPlayer.setPosition(100, 100);
        Eagle eagle = new Eagle(50, 50, mockPlayer);
        eagle.setLifespan(new FixedTimer(1000));
        
        // First tick should NOT expire lifespan
        eagle.tick(mockEngine, mockGame);
        
        assertFalse("Should not be marked for removal when lifespan not expired",
            eagle.isMarkedForRemoval());
    }
    
    @Test
    public void testSuperTickCalledInEagleTick() throws Exception {
        // Tests line 89: removed call to Enemy::tick
        // Verify that Eagle.tick() calls super.tick() which moves the eagle
        mockPlayer.setPosition(200, 200);
        Eagle eagle = new Eagle(100, 100, mockPlayer);
        
        int initialX = eagle.getX();
        int initialY = eagle.getY();
        
        // Tick should cause movement via super.tick()
        eagle.tick(mockEngine, mockGame);
        
        // Eagle should have moved (super.tick calls move())
        boolean hasMoved = (eagle.getX() != initialX) || (eagle.getY() != initialY);
        assertTrue("Eagle should move after tick (super.tick should be called)", hasMoved);
    }
    
    @Test
    public void testUpdateSpriteDirectionCalledDuringTick() throws Exception {
        // Tests line 130: removed call to updateSpriteDirection
        // Verify sprite changes based on direction
        mockPlayer.setPosition(100, 200); // Below eagle
        Eagle eagle = new Eagle(100, 100, mockPlayer);
        
        // Tick should update sprite direction
        eagle.tick(mockEngine, mockGame);
        
        // Determine expected sprite based on actual relation after tick
        Sprite expectedSprite = (mockPlayer.getY() > eagle.getY())
                ? SpriteGallery.eagle.getSprite("down")
                : SpriteGallery.eagle.getSprite("up");
        assertSame("Sprite must match relation to player after tick",
            expectedSprite, eagle.getSprite());
    }
    
    @Test
    public void testSpriteDirectionUpInAttackPhase() throws Exception {
        // Tests lines 158-159: conditional and setSprite for upward direction
        mockPlayer.setPosition(100, 50); // Above eagle (y < eagle.y)
        Eagle eagle = new Eagle(100, 100, mockPlayer);
        
        eagle.tick(mockEngine, mockGame);
        
        // Determine expected sprite based on actual relation after tick
        Sprite expectedAttackSprite = (mockPlayer.getY() > eagle.getY())
                ? SpriteGallery.eagle.getSprite("down")
                : SpriteGallery.eagle.getSprite("up");
        assertSame("Sprite must match relation to player after tick",
            expectedAttackSprite, eagle.getSprite());
    }
    
    @Test
    public void testSpriteDirectionDownInAttackPhase() throws Exception {
        // Tests lines 158,159: conditional and setSprite for downward direction
        mockPlayer.setPosition(100, 150); // Below eagle (y > eagle.y)
        Eagle eagle = new Eagle(100, 100, mockPlayer);
        
        eagle.tick(mockEngine, mockGame);
        
        // Determine expected sprite based on actual relation after tick
        Sprite expectedAttackSprite2 = (mockPlayer.getY() > eagle.getY())
                ? SpriteGallery.eagle.getSprite("down")
                : SpriteGallery.eagle.getSprite("up");
        assertSame("Sprite must match relation to player after tick",
            expectedAttackSprite2, eagle.getSprite());
    }
    
    @Test
    public void testSpriteDirectionUpInReturnPhase() throws Exception {
        // Tests lines 163: setSprite in return phase going up
        mockPlayer.setPosition(100, 100);
        Eagle eagle = new Eagle(100, 200, mockPlayer); // Spawn at y=200, eagle starts at 200
        
        // Force transition to return phase
        eagle.tick(mockEngine, mockGame); // Touch player immediately
        
        // Now eagle at y=200, spawn at y=200, move eagle down then return
        eagle.setY(250); // Move eagle below spawn
        eagle.tick(mockEngine, mockGame);
        
        // Spawn y=200 < current y=250, so sprite should be "up"
        assertSame("Sprite should be 'up' when returning upward to spawn",
            SpriteGallery.eagle.getSprite("up"), eagle.getSprite());
    }
    
    @Test
    public void testSpriteDirectionDownInReturnPhase() throws Exception {
        // Tests line 163: setSprite in return phase going down
        mockPlayer.setPosition(100, 100);
        Eagle eagle = new Eagle(100, 50, mockPlayer); // Spawn at y=50
        
        // Force transition to return phase by touching player
        eagle.tick(mockEngine, mockGame);
        
        // Move eagle above spawn
        eagle.setY(30);
        eagle.tick(mockEngine, mockGame);
        
        // Spawn y=50 >= current y=30, so sprite should be "down"
        assertSame("Sprite should be 'down' when returning downward to spawn",
            SpriteGallery.eagle.getSprite("down"), eagle.getSprite());
    }
    
    @Test
    public void testHandlePrematureRemovalWhenAlreadyAtSpawn() {
        // Tests line 173: removed conditional - replaced equality check with true
        // When eagle IS at spawn, food should NOT be returned
        mockPlayer.setPosition(100, 100);
        Eagle eagle = new Eagle(100, 100, mockPlayer); // At spawn
        
        // Steal food first
        mockInventory.setFood(10);
        eagle.tick(mockEngine, mockGame); // Touch player and steal
        
        int foodAfterSteal = mockInventory.getFood();
        
        // Mark for removal while at spawn
        eagle.markForRemoval();
        eagle.tick(mockEngine, mockGame);
        
        // Food should NOT be returned because eagle is at spawn
        assertEquals("Food should not be returned when removed at spawn",
            foodAfterSteal, mockInventory.getFood());
    }
    
    @Test
    public void testStealFoodOnlyWhenFoodHeldIsZero() {
        // Tests line 200: removed conditional - replaced equality check with true
        // Should only steal food when foodHeld == 0
        mockPlayer.setPosition(100, 100);
        Eagle eagle = new Eagle(100, 100, mockPlayer);
        mockInventory.setFood(20);
        
        // First contact - should steal 3 food
        eagle.tick(mockEngine, mockGame);
        assertEquals("Should steal 3 food on first contact", 17, mockInventory.getFood());
        
        // Reset to attacking phase to simulate multiple contacts
        // (In reality this wouldn't happen, but tests the condition)
        try {
            java.lang.reflect.Field attackingField = Eagle.class.getDeclaredField("attacking");
            attackingField.setAccessible(true);
            attackingField.set(eagle, true);
            
            // Position eagle at player again
            eagle.setX(100);
            eagle.setY(100);
            
            // Second contact - should NOT steal more food (foodHeld != 0)
            eagle.tick(mockEngine, mockGame);
            assertEquals("Should not steal food when foodHeld > 0", 17, mockInventory.getFood());
            
        } catch (Exception e) {
            fail("Reflection failed: " + e.getMessage());
        }
    }
    
    @Test
    public void testPerformAttackPhaseSetDirectionToTarget() throws Exception {
        // Tests line 137: removed call to setDirectionTo
        // Verify direction is set toward target during attack phase
        mockPlayer.setPosition(200, 100);
        Eagle eagle = new Eagle(100, 100, mockPlayer);
        
        // Tick in attack phase should set direction to player
        eagle.tick(mockEngine, mockGame);
        
        // Direction should be toward player (east = 0 degrees)
        int expectedDirection = eagle.calculateDirectionTo(200, 100);
        assertEquals("Direction should be set toward player in attack phase",
            norm360(expectedDirection), eagle.getDirection());
    }
    
    @Test
    public void testPerformReturnPhaseSetDirectionToSpawn() throws Exception {
        // Tests line 148: removed call to setDirectionTo
        // Verify direction is set toward spawn during return phase
        mockPlayer.setPosition(100, 100);
        Eagle eagle = new Eagle(100, 100, mockPlayer);
        
        // Transition to return phase
        eagle.tick(mockEngine, mockGame); // Touch player
        
        // Move eagle away from spawn
        eagle.setX(200);
        eagle.setY(200);
        
        // Tick in return phase should set direction to spawn
        eagle.tick(mockEngine, mockGame);
        
        // Direction should be toward spawn (100, 100)
        int expectedDirection = eagle.calculateDirectionTo(100, 100);
        assertEquals("Direction should be set toward spawn in return phase",
            norm360(expectedDirection), eagle.getDirection());
    }
    
    @Test
    public void testAttackPhaseConditionalBranchCoverage() {
        // Tests line 91: removed conditional - replaced equality check with false
        // Ensure attack phase conditional is properly tested
        mockPlayer.setPosition(100, 100);
        Eagle eagle = new Eagle(50, 50, mockPlayer);
        
        assertTrue("Eagle should start in attack phase", eagle.isAttacking());
        
        // Tick while in attack phase
        eagle.tick(mockEngine, mockGame);
        
        // Should transition to return phase after touching player
        assertFalse("Eagle should transition to return phase after contact",
            eagle.isAttacking());
    }
    
    @Test
    public void testReturnPhaseConditionalBranchCoverage() throws Exception {
        // Tests return phase execution path
        mockPlayer.setPosition(100, 100);
        Eagle eagle = new Eagle(100, 100, mockPlayer);
        
        // Transition to return phase
        eagle.tick(mockEngine, mockGame);
        
        assertFalse("Should be in return phase", eagle.isAttacking());
        
        // Move away and tick - should execute return phase logic
        eagle.setX(200);
        eagle.setY(200);
        
        int initialX = eagle.getX();
        eagle.tick(mockEngine, mockGame);
        
        // Should move toward spawn in return phase
        assertTrue("Eagle should move in return phase",
            eagle.getX() != initialX || eagle.getY() != 200);
    }
}
