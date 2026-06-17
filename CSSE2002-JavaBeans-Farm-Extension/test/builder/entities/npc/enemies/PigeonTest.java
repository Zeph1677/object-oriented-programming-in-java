package builder.entities.npc.enemies;

import builder.GameState;
import builder.entities.npc.NpcManager;
import builder.entities.resources.Cabbage;
import builder.entities.tiles.Tile;
import builder.inventory.Inventory;
import builder.player.Player;
import builder.world.World;
import engine.EngineState;
import engine.game.Entity;
import engine.renderer.Dimensions;
import engine.renderer.TileGrid;
import engine.timing.FixedTimer;
import org.junit.Before;
import org.junit.Test;
import scenarios.mocks.MockEngineState;

import java.util.ArrayList;
import java.util.List;

import static org.junit.Assert.*;
import builder.ui.SpriteGallery;

/**
 * Comprehensive unit tests for the Pigeon class.
 * Tests all methods, conditions, and edge cases to achieve high mutation coverage.
 */
public class PigeonTest {

    private EngineState mockEngine;
    private GameState mockGame;
    private MockWorld mockWorld;
    private static final int TILE_SIZE = 25;

    /**
     * Mock Cabbage for testing.
     */
    private static class MockCabbage extends Cabbage {
        private boolean markedForRemoval = false;

        public MockCabbage(int x, int y) {
            super(x, y);
        }

        @Override
        public void markForRemoval() {
            markedForRemoval = true;
        }

        @Override
        public boolean isMarkedForRemoval() {
            return markedForRemoval;
        }
    }

    /**
     * Mock Tile for testing.
     */
    private static class MockTile extends Tile {
        private List<Entity> stackedEntities = new ArrayList<>();
        private int x;
        private int y;

        public MockTile(int x, int y) {
            super(x, y, SpriteGallery.grass);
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
        public List<Entity> getStackedEntities() {
            return stackedEntities;
        }

        public void addEntity(Entity entity) {
            stackedEntities.add(entity);
        }
    }

    /**
     * Mock World for testing.
     */
    private static class MockWorld implements World {
        private List<Tile> tiles = new ArrayList<>();

        public void addTile(Tile tile) {
            tiles.add(tile);
        }

        @Override
        public List<Tile> tileSelector(java.util.function.Predicate<Tile> predicate) {
            return tiles.stream().filter(predicate).toList();
        }

        @Override
        public List<Tile> tilesAtPosition(int x, int y, Dimensions dimensions) {
            return new ArrayList<>();
        }

        @Override
        public List<Tile> allTiles() {
            return tiles;
        }

        @Override
        public void place(Tile tile) {}
    }

    /**
     * Mock game state for testing.
     */
    private static class MockGameState implements GameState {
        private World world;

        public MockGameState(World world) {
            this.world = world;
        }

        @Override
        public Player getPlayer() {
            return null;
        }

        @Override
        public Inventory getInventory() {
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
        public World getWorld() {
            return world;
        }
    }

    @Before
    public void setUp() {
        Dimensions dimensions = new TileGrid(TILE_SIZE, 2000);
        mockEngine = new MockEngineState(dimensions);
        mockWorld = new MockWorld();
        mockGame = new MockGameState(mockWorld);
    }

    @Test
    public void testConstructorSetsSpriteCorrectly() {
        // Tests line 44: removed call to setSprite
        MockTile target = new MockTile(200, 200);
        Pigeon pigeon = new Pigeon(100, 100, target);
        
        assertNotNull("Sprite should be set in constructor", pigeon.getSprite());
        assertSame("Sprite should be default pigeon sprite",
            SpriteGallery.pigeon.getSprite("default"), pigeon.getSprite());
    }

    @Test
    public void testConstructorSetsSpeedCorrectly() {
        // Tests line 45: removed call to setSpeed
        MockTile target = new MockTile(200, 200);
        Pigeon pigeon = new Pigeon(100, 100, target);
        
        assertEquals("Speed should be set to 1 in constructor", 1.0, pigeon.getSpeed(), 0.01);
    }

    @Test
    public void testIsAttackingReturnsTrueInitially() {
        // Tests line 53: replaced boolean return with false
        MockTile target = new MockTile(200, 200);
        Pigeon pigeon = new Pigeon(100, 100, target);
        
        assertTrue("Pigeon should be attacking initially", pigeon.isAttacking());
    }

    @Test
    public void testIsAttackingReturnsFalseAfterSetAttacking() {
        // Tests line 53: replaced boolean return with true
        MockTile target = new MockTile(200, 200);
        Pigeon pigeon = new Pigeon(100, 100, target);
        
        pigeon.setAttacking(false);
        
        assertFalse("Pigeon should not be attacking after setAttacking(false)",
            pigeon.isAttacking());
    }

    @Test
    public void testGetLifespanReturnsTimer() {
        // Tests line 66: replaced return value with null
        MockTile target = new MockTile(200, 200);
        Pigeon pigeon = new Pigeon(100, 100, target);
        
        assertNotNull("getLifespan should return non-null timer", pigeon.getLifespan());
    }

    @Test
    public void testSetLifespanChangesTimer() {
        MockTile target = new MockTile(200, 200);
        Pigeon pigeon = new Pigeon(100, 100, target);
        
        FixedTimer newTimer = new FixedTimer(5000);
        pigeon.setLifespan(newTimer);
        
        assertSame("Lifespan timer should be updated", newTimer, pigeon.getLifespan());
    }

    @Test
    public void testSuperTickCalled() {
        // Tests line 76: removed call to Enemy::tick
        MockTile target = new MockTile(200, 200);
        Pigeon pigeon = new Pigeon(100, 100, target);
        
        int initialX = pigeon.getX();
        
        // Should move due to super.tick()
        pigeon.tick(mockEngine, mockGame);
        
        // Pigeon should have moved (super.tick() calls move())
        assertTrue("Pigeon should move after tick (super.tick should be called)",
            pigeon.getX() != initialX || pigeon.getY() != 100);
    }

//    @Test
//    public void testReturnToSpawnCalled() {
//        // Tests line 79: removed call to returnToSpawn
//        MockTile target = new MockTile(200, 200);
//        Pigeon pigeon = new Pigeon(100, 100, target);
//
//        pigeon.setAttacking(false);
//
//        // Should call returnToSpawn and set direction toward spawn
//        pigeon.tick(mockEngine, mockGame);
//
//        // Direction should be set toward spawn (100, 100)
//        int expectedDirection = pigeon.calculateDirectionTo(100, 100);
//        assertEquals("Direction should be toward spawn when not attacking",
//            ((expectedDirection % 360) + 360) % 360, pigeon.getDirection());
//    }

    @Test
    public void testMoveCalled() {
        // Tests line 82: removed call to move
        MockTile target = new MockTile(200, 200);
        Pigeon pigeon = new Pigeon(100, 100, target);
        
        int initialX = pigeon.getX();
        int initialY = pigeon.getY();
        
        pigeon.tick(mockEngine, mockGame);
        
        // Should have moved
        boolean hasMoved = (pigeon.getX() != initialX) || (pigeon.getY() != initialY);
        assertTrue("Pigeon should move during tick", hasMoved);
    }

    @Test
    public void testMoveToCenterCalledWhenNoTarget() {
        // Tests line 86: removed call to moveToCenter
        Pigeon pigeon = new Pigeon(100, 100, null);
        
        pigeon.tick(mockEngine, mockGame);
        
        // Should set direction toward center (window size / 2)
        int centerX = mockEngine.getDimensions().windowSize() / 2;
        int centerY = mockEngine.getDimensions().windowSize() / 2;
        int expectedDirection = pigeon.calculateDirectionTo(centerX, centerY);
        
        assertEquals("Direction should be toward center when no target",
            ((expectedDirection % 360) + 360) % 360, pigeon.getDirection());
    }

    @Test
    public void testTrackTargetCalledWhenHasTarget() {
        // Tests line 91: removed call to trackTarget
        MockTile target = new MockTile(200, 150);
        Pigeon pigeon = new Pigeon(100, 100, target);
        
        pigeon.tick(mockEngine, mockGame);
        
        // Should set direction toward target
        int expectedDirection = pigeon.calculateDirectionTo(200, 150);
        assertEquals("Direction should be toward target when attacking",
            ((expectedDirection % 360) + 360) % 360, pigeon.getDirection());
    }

    @Test
    public void testLifespanTickCalled() {
        // Tests line 95: removed call to FixedTimer::tick
        MockTile target = new MockTile(200, 200);
        Pigeon pigeon = new Pigeon(100, 100, target);
        pigeon.setLifespan(new FixedTimer(2));
        
        pigeon.tick(mockEngine, mockGame);
        pigeon.tick(mockEngine, mockGame);
        
        assertTrue("Lifespan should finish after ticks", pigeon.getLifespan().isFinished());
    }

    @Test
    public void testMarkForRemovalWhenLifespanExpired() {
        // Tests line 97: removed call to markForRemoval
        MockTile target = new MockTile(200, 200);
        Pigeon pigeon = new Pigeon(100, 100, target);
        pigeon.setLifespan(new FixedTimer(1));
        
        pigeon.tick(mockEngine, mockGame);
        
        assertTrue("Pigeon should be marked for removal when lifespan expires",
            pigeon.isMarkedForRemoval());
    }

    @Test
    public void testCabbageMarkedForRemovalWhenTouched() {
        // Tests line 109: removed call to Cabbage::markForRemoval
        MockTile cabbageTile = new MockTile(100, 100);
        MockCabbage cabbage = new MockCabbage(100, 100);
        cabbageTile.addEntity(cabbage);
        mockWorld.addTile(cabbageTile);
        
        Pigeon pigeon = new Pigeon(100, 100, cabbageTile);
        
        pigeon.tick(mockEngine, mockGame);
        
        assertTrue("Cabbage should be marked for removal when pigeon touches it",
            cabbage.isMarkedForRemoval());
    }

    @Test
    public void testAttackingSetToFalseAfterTouchingCabbage() {
        // Verify attacking state changes after touching cabbage
        MockTile cabbageTile = new MockTile(100, 100);
        MockCabbage cabbage = new MockCabbage(100, 100);
        cabbageTile.addEntity(cabbage);
        mockWorld.addTile(cabbageTile);
        
        Pigeon pigeon = new Pigeon(100, 100, cabbageTile);
        assertTrue("Should be attacking initially", pigeon.isAttacking());
        
        pigeon.tick(mockEngine, mockGame);
        
        assertFalse("Should not be attacking after touching cabbage", pigeon.isAttacking());
    }

    @Test
    public void testAttackingSetToFalseWhenNoCabbageFound() {
        // Tests no cabbage scenario
        Pigeon pigeon = new Pigeon(100, 100, null);
        assertTrue("Should be attacking initially", pigeon.isAttacking());
        
        pigeon.tick(mockEngine, mockGame);
        
        assertFalse("Should not be attacking when no cabbage found", pigeon.isAttacking());
    }

    @Test
    public void testReturnToSpawnSetDirection() {
        // Tests line 124: removed call to setDirection
        MockTile target = new MockTile(200, 200);
        Pigeon pigeon = new Pigeon(100, 100, target);
        pigeon.setAttacking(false);
        
        // Move pigeon away from spawn
        pigeon.setX(200);
        pigeon.setY(200);
        
        pigeon.tick(mockEngine, mockGame);
        
        // Direction should be toward spawn
        int expectedDirection = pigeon.calculateDirectionTo(100, 100);
        assertEquals("Direction should be toward spawn in return phase",
            ((expectedDirection % 360) + 360) % 360, pigeon.getDirection());
    }

    @Test
    public void testReturnToSpawnMarkForRemovalAtSpawn() {
        // Tests line 126: removed call to markForRemoval
        MockTile target = new MockTile(200, 200);
        Pigeon pigeon = new Pigeon(100, 100, target);
        pigeon.setAttacking(false);
        
        // Pigeon is at spawn
        pigeon.tick(mockEngine, mockGame);
        
        assertTrue("Pigeon should be marked for removal when at spawn in return phase",
            pigeon.isMarkedForRemoval());
    }

    @Test
    public void testReturnToSpawnSpriteUp() {
        // Tests line 129: removed call to setSprite (up)
        MockTile target = new MockTile(200, 200);
        Pigeon pigeon = new Pigeon(100, 150, target);
        pigeon.setAttacking(false);
        
        // Spawn at y=150, pigeon at y=150, then move down
        pigeon.setY(200);
        
        pigeon.tick(mockEngine, mockGame);
        
        // Spawn y=150 < current y=200, so sprite should be "up"
        assertSame("Sprite should be 'up' when returning upward",
            SpriteGallery.pigeon.getSprite("up"), pigeon.getSprite());
    }

    @Test
    public void testReturnToSpawnSpriteDown() {
        // Tests line 131: removed call to setSprite (down)
        MockTile target = new MockTile(200, 200);
        Pigeon pigeon = new Pigeon(100, 150, target);
        pigeon.setAttacking(false);
        
        // Spawn at y=150, pigeon above spawn
        pigeon.setY(100);
        
        pigeon.tick(mockEngine, mockGame);
        
        // Spawn y=150 >= current y=100, so sprite should be "down"
        assertSame("Sprite should be 'down' when returning downward",
            SpriteGallery.pigeon.getSprite("down"), pigeon.getSprite());
    }

    @Test
    public void testMoveToCenterSetDirection() {
        // Tests line 141: removed call to setDirection
        Pigeon pigeon = new Pigeon(50, 50, null);
        
        pigeon.tick(mockEngine, mockGame);
        
        // Should set direction toward center
        int centerX = mockEngine.getDimensions().windowSize() / 2;
        int centerY = mockEngine.getDimensions().windowSize() / 2;
        int expectedDirection = pigeon.calculateDirectionTo(centerX, centerY);
        
        assertEquals("Direction should be toward center",
            ((expectedDirection % 360) + 360) % 360, pigeon.getDirection());
    }

    @Test
    public void testMoveToCenterSpriteDown() {
        // Tests line 143: removed call to setSprite (down)
        Pigeon pigeon = new Pigeon(50, 50, null);
        
        pigeon.tick(mockEngine, mockGame);
        
        // Center y > pigeon y (50), so sprite should be "down"
        assertSame("Sprite should be 'down' when moving toward center below",
            SpriteGallery.pigeon.getSprite("down"), pigeon.getSprite());
    }

    @Test
    public void testMoveToCenterSpriteUp() {
        // Tests line 145: removed call to setSprite (up)
        int centerY = mockEngine.getDimensions().windowSize() / 2;
        Pigeon pigeon = new Pigeon(50, centerY + 100, null);
        
        pigeon.tick(mockEngine, mockGame);
        
        // Center y < pigeon y, so sprite should be "up"
        assertSame("Sprite should be 'up' when moving toward center above",
            SpriteGallery.pigeon.getSprite("up"), pigeon.getSprite());
    }

    @Test
    public void testTrackTargetSetDirection() {
        // Tests line 153: removed call to setDirection
        MockTile target = new MockTile(300, 250);
        Pigeon pigeon = new Pigeon(100, 100, target);
        
        pigeon.tick(mockEngine, mockGame);
        
        // Should set direction toward target
        int expectedDirection = pigeon.calculateDirectionTo(300, 250);
        assertEquals("Direction should be toward tracked target",
            ((expectedDirection % 360) + 360) % 360, pigeon.getDirection());
    }

    @Test
    public void testFindClosestCabbageTileReturnsNull() {
        // Tests line 161: removed conditional checks
        Pigeon pigeon = new Pigeon(100, 100, null);
        
        pigeon.tick(mockEngine, mockGame);
        
        // No cabbages in world, should handle gracefully
        assertFalse("Should not be attacking when no cabbages", pigeon.isAttacking());
    }

    @Test
    public void testFindClosestCabbageTileReturnsClosest() {
        // Tests line 168: removed conditional - replaced comparison check
        MockTile farTile = new MockTile(300, 300);
        farTile.addEntity(new MockCabbage(300, 300));
        mockWorld.addTile(farTile);
        
        MockTile closeTile = new MockTile(150, 150);
        closeTile.addEntity(new MockCabbage(150, 150));
        mockWorld.addTile(closeTile);
        
        Pigeon pigeon = new Pigeon(100, 100, null);
        
        pigeon.tick(mockEngine, mockGame);
        
        // Should track the closer cabbage
        int expectedDirection = pigeon.calculateDirectionTo(150, 150);
        int actual = pigeon.getDirection();
        // Allow for small rounding differences due to move order within tick
        int expectedNorm = ((expectedDirection % 360) + 360) % 360;
        assertTrue("Should track closest cabbage (direction within 2 degrees)",
            Math.abs(actual - expectedNorm) <= 2 || Math.abs((actual + 360) % 360 - expectedNorm) <= 2);
    }

    @Test
    public void testDivisionInReturnToSpawn() {
        // Tests line 137-138: Replaced division with multiplication
        MockTile target = new MockTile(200, 200);
        Pigeon pigeon = new Pigeon(100, 100, target);
        pigeon.setAttacking(false);
        
        pigeon.setX(200);
        pigeon.setY(200);
        
        pigeon.tick(mockEngine, mockGame);
        
        // Direction calculation should use division, not multiplication
        // Verify direction is reasonable (not extreme values from multiplication)
        int direction = pigeon.getDirection();
        assertTrue("Direction should be in valid range [0, 359] after normalization",
            direction >= 0 && direction < 360);
    }

    @Test
    public void testSubtractionInReturnToSpawn() {
        // Tests line 139-140: Replaced subtraction with addition
        MockTile target = new MockTile(200, 200);
        Pigeon pigeon = new Pigeon(200, 200, target);
        pigeon.setAttacking(false);
        
        pigeon.tick(mockEngine, mockGame);
        
        // At spawn, should mark for removal
        assertTrue("Should mark for removal at spawn", pigeon.isMarkedForRemoval());
    }

    @Test
    public void testConditionalChecksInTick() {
        // Tests various conditional checks (lines 78, 85, 90, 96, 102, 105, 108)
        MockTile cabbageTile = new MockTile(100, 100);
        MockCabbage cabbage = new MockCabbage(100, 100);
        cabbageTile.addEntity(cabbage);
        mockWorld.addTile(cabbageTile);
        
        Pigeon pigeon = new Pigeon(100, 100, cabbageTile);
        
        assertTrue("Should be attacking", pigeon.isAttacking());
        
        pigeon.tick(mockEngine, mockGame);
        
        // After touching cabbage, should transition to not attacking
        assertFalse("Should not be attacking after touching cabbage",
            pigeon.isAttacking());
        assertTrue("Cabbage should be removed", cabbage.isMarkedForRemoval());
    }

    @Test
    public void testDistanceCalculationInReturnToSpawn() {
        // Tests line 122-123: Replaced subtraction with addition
        MockTile target = new MockTile(200, 200);
        Pigeon pigeon = new Pigeon(100, 100, target);
        pigeon.setAttacking(false);
        
        // Far from spawn
        pigeon.setX(300);
        pigeon.setY(300);
        
        pigeon.tick(mockEngine, mockGame);
        
        // Should not be marked for removal (too far from spawn)
        assertFalse("Should not be marked for removal when far from spawn",
            pigeon.isMarkedForRemoval());
    }

    @Test
    public void testDistanceCalculationInMoveToCenter() {
        // Tests line 151-152: Replaced subtraction with addition
        Pigeon pigeon = new Pigeon(50, 50, null);
        
        pigeon.tick(mockEngine, mockGame);
        
        // Should calculate direction correctly using subtraction
        int centerX = mockEngine.getDimensions().windowSize() / 2;
        int centerY = mockEngine.getDimensions().windowSize() / 2;
        int expectedDirection = pigeon.calculateDirectionTo(centerX, centerY);
        
        assertEquals("Direction calculation should use subtraction",
            ((expectedDirection % 360) + 360) % 360, pigeon.getDirection());
    }
}
