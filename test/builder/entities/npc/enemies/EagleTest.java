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
        assertEquals("Constructor should set direction towards target", expectedDirection, eagle.getDirection());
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
        assertEquals("setDirectionTo(HasPosition) should set direction towards target", expected, eagle.getDirection());
    }

    @Test
    public void testSetDirectionToWithCoordinatesSetsDirection() throws Exception {
        Eagle eagle = new Eagle(10, 10, mockPlayer);
        java.lang.reflect.Method m = Eagle.class.getDeclaredMethod("setDirectionTo", double.class, double.class);
        m.setAccessible(true);
        m.invoke(eagle, 30.0, 50.0);

        int expected = (int) Math.toDegrees(Math.atan2(50.0 - eagle.getY(), 30.0 - eagle.getX()));
        assertEquals("setDirectionTo(x,y) should set direction towards coordinates", expected, eagle.getDirection());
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
            expectedDirection, eagle.getDirection());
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

    // ==================== New tests to kill surviving mutants ====================

    @Test
    public void testConstructorSetsDirectionNonZero() {
        // Place player to force a non-zero direction (90 degrees)
        mockPlayer.setPosition(50, 100);
        Eagle eagle = new Eagle(50, 50, mockPlayer);
        int expected = (int) Math.toDegrees(Math.atan2(100 - 50, 50 - 50));
        assertEquals("Constructor should set non-zero direction toward target", expected, eagle.getDirection());
    }

    @Test
    public void testPerformAttackPhaseSetsDirectionTowardPlayer() throws Exception {
        mockPlayer.setPosition(120, 80);
        Eagle eagle = new Eagle(50, 50, mockPlayer);
        // invoke only the attack phase to avoid movement side-effects
        java.lang.reflect.Method m = Eagle.class.getDeclaredMethod("performAttackPhase", EngineState.class, GameState.class);
        m.setAccessible(true);
        m.invoke(eagle, mockEngine, mockGame);
        int rawDirection = (int) Math.toDegrees(Math.atan2(mockPlayer.getY() - eagle.getY(), mockPlayer.getX() - eagle.getX()));
        // Normalize to 0-359 range (same as setDirection does)
        int expected = ((rawDirection % 360) + 360) % 360;
        assertEquals("Attack phase should set direction toward player", expected, eagle.getDirection());
    }

    @Test
    public void testPerformReturnPhaseSetsDirectionTowardSpawn() throws Exception {
        Eagle eagle = new Eagle(50, 50, mockPlayer);
        // force return phase
        java.lang.reflect.Field f = Eagle.class.getDeclaredField("attacking");
        f.setAccessible(true);
        f.setBoolean(eagle, false);
        // move eagle away
        eagle.setX(200);
        eagle.setY(200);
        java.lang.reflect.Method m = Eagle.class.getDeclaredMethod("performReturnPhase", EngineState.class);
        m.setAccessible(true);
        m.invoke(eagle, mockEngine);
        int rawDirection = (int) Math.toDegrees(Math.atan2(eagle.getSpawnY() - eagle.getY(), eagle.getSpawnX() - eagle.getX()));
        // Normalize to 0-359 range (same as setDirection does)
        int expected = ((rawDirection % 360) + 360) % 360;
        assertEquals("Return phase should set direction toward spawn", expected, eagle.getDirection());
    }

    @Test
    public void testUpdateSpriteDirectionAttackDownAndUp() throws Exception {
        // Attack: target below -> down sprite
        mockPlayer.setPosition(50, 100);
        Eagle eagle = new Eagle(50, 50, mockPlayer);
        java.lang.reflect.Method m = Eagle.class.getDeclaredMethod("updateSpriteDirection");
        m.setAccessible(true);
        m.invoke(eagle);
        assertSame("Attack down sprite expected", builder.ui.SpriteGallery.eagle.getSprite("down"), eagle.getSprite());
        // Attack: target above -> up sprite
        mockPlayer.setPosition(50, 0);
        m.invoke(eagle);
        assertSame("Attack up sprite expected", builder.ui.SpriteGallery.eagle.getSprite("up"), eagle.getSprite());
    }

    @Test
    public void testUpdateSpriteDirectionReturnUpAndDown() throws Exception {
        // Return phase
        mockPlayer.setPosition(999, 999); // irrelevant
        Eagle eagle = new Eagle(50, 50, mockPlayer);
        java.lang.reflect.Field f = Eagle.class.getDeclaredField("attacking");
        f.setAccessible(true);
        f.setBoolean(eagle, false);
        java.lang.reflect.Method m = Eagle.class.getDeclaredMethod("updateSpriteDirection");
        m.setAccessible(true);
        // current y below spawn -> up sprite
        eagle.setY(100); // spawnY=50 < currentY -> up
        m.invoke(eagle);
        assertSame("Return up sprite expected", builder.ui.SpriteGallery.eagle.getSprite("up"), eagle.getSprite());
        // current y above spawn -> down sprite
        eagle.setY(10); // spawnY=50 >= currentY -> down
        m.invoke(eagle);
        assertSame("Return down sprite expected", builder.ui.SpriteGallery.eagle.getSprite("down"), eagle.getSprite());
    }
}
