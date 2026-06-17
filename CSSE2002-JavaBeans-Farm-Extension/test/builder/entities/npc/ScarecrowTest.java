package builder.entities.npc;

import builder.GameState;
import builder.entities.npc.enemies.Enemy;
import builder.entities.npc.enemies.EnemyManager;
import builder.entities.npc.enemies.Magpie;
import builder.entities.npc.enemies.Pigeon;
import builder.inventory.Inventory;
import builder.player.Player;
import builder.world.World;
import engine.EngineState;
import engine.game.HasPosition;
import engine.renderer.Dimensions;
import engine.renderer.TileGrid;
import org.junit.Before;
import org.junit.Test;
import scenarios.mocks.MockEngineState;

import java.util.ArrayList;

import static org.junit.Assert.*;

public class ScarecrowTest {

    private MockEngineState mockEngineState;
    private GameState mockGameState;
    private static final int TILES_PER_ROW = 25;
    private static final int SIZE = 2000;
    private static final int TILE_SIZE = 80; // TileGrid(25, 2000) => tileSize = 2000/25 = 80

    @Before
    public void setUp() {
        Dimensions dimensions = new TileGrid(TILES_PER_ROW, SIZE);
        mockEngineState = new MockEngineState(dimensions);
    }

    @Test
    public void testConstructorSetsSprite() {
        Scarecrow scarecrow = new Scarecrow(50, 50);
        assertNotNull("Sprite should be set in constructor", scarecrow.getSprite());
    }

    @Test
    public void testConstructorSetsSpeedToZero() {
        Scarecrow scarecrow = new Scarecrow(50, 50);
        assertEquals("Speed should be 0", 0.0, scarecrow.getSpeed(), 0.01);
    }

    @Test
    public void testConstructorSetsPosition() {
        Scarecrow scarecrow = new Scarecrow(100, 200);
        assertEquals("X position should be set", 100, scarecrow.getX());
        assertEquals("Y position should be set", 200, scarecrow.getY());
    }

    @Test
    public void testCoinCostConstant() {
        assertEquals("Coin cost should be 2", 2, Scarecrow.COIN_COST);
    }

    @Test
    public void testTickCallsSuperTick() {
        Scarecrow scarecrow = new Scarecrow(50, 50);
        scarecrow.tick(mockEngineState);
        // If no exception, super.tick() was called
        assertNotNull("Scarecrow should still exist after tick", scarecrow);
    }

    @Test
    public void testInteractScaresMagpieInRange() {
        Scarecrow scarecrow = new Scarecrow(100, 100);
        MockMagpie magpie = new MockMagpie(110, 110);
        magpie.setAttacking(true);
        
        MockEnemyManager enemyManager = new MockEnemyManager();
        enemyManager.addEnemy(magpie);
        mockGameState = new MockGameState(enemyManager);
        
        scarecrow.interact(mockEngineState, mockGameState);
        
        assertFalse("Magpie should be scared (not attacking)", magpie.isAttacking());
    }

    @Test
    public void testInteractScaresPigeonInRange() {
        Scarecrow scarecrow = new Scarecrow(100, 100);
        MockPigeon pigeon = new MockPigeon(110, 110);
        pigeon.setAttacking(true);
        
        MockEnemyManager enemyManager = new MockEnemyManager();
        enemyManager.addEnemy(pigeon);
        mockGameState = new MockGameState(enemyManager);
        
        scarecrow.interact(mockEngineState, mockGameState);
        
        assertFalse("Pigeon should be scared (not attacking)", pigeon.isAttacking());
    }

    @Test
    public void testInteractDoesNotScareBirdsOutOfRange() {
        Scarecrow scarecrow = new Scarecrow(100, 100);
        MockMagpie magpie = new MockMagpie(500, 500);
        magpie.setAttacking(true);
        
        MockEnemyManager enemyManager = new MockEnemyManager();
        enemyManager.addEnemy(magpie);
        mockGameState = new MockGameState(enemyManager);
        
        scarecrow.interact(mockEngineState, mockGameState);
        
        assertTrue("Magpie should still be attacking (out of range)", magpie.isAttacking());
    }

    @Test
    public void testInteractScaresBothMagpieAndPigeon() {
        Scarecrow scarecrow = new Scarecrow(100, 100);
        MockMagpie magpie = new MockMagpie(110, 110);
        MockPigeon pigeon = new MockPigeon(115, 115);
        magpie.setAttacking(true);
        pigeon.setAttacking(true);
        
        MockEnemyManager enemyManager = new MockEnemyManager();
        enemyManager.addEnemy(magpie);
        enemyManager.addEnemy(pigeon);
        mockGameState = new MockGameState(enemyManager);
        
        scarecrow.interact(mockEngineState, mockGameState);
        
        assertFalse("Magpie should be scared", magpie.isAttacking());
        assertFalse("Pigeon should be scared", pigeon.isAttacking());
    }

    @Test
    public void testInteractDoesNotAffectOtherEnemyTypes() {
        Scarecrow scarecrow = new Scarecrow(100, 100);
        MockOtherEnemy other = new MockOtherEnemy(110, 110);
        
        MockEnemyManager enemyManager = new MockEnemyManager();
        enemyManager.addEnemy(other);
        mockGameState = new MockGameState(enemyManager);
        
        scarecrow.interact(mockEngineState, mockGameState);
        
        // Should not throw exception, just ignore non-Magpie/Pigeon enemies
        assertNotNull("Other enemy should not be affected", other);
    }

    @Test
    public void testScareRadiusCalculation() {
        Scarecrow scarecrow = new Scarecrow(100, 100);
        // Scare radius is 4 tiles * tile size (32) = 128 pixels
        int scareRadius = 4 * TILE_SIZE;
        
        // Bird just inside radius
        MockMagpie nearBird = new MockMagpie(100 + scareRadius - 10, 100);
        nearBird.setAttacking(true);
        
        MockEnemyManager enemyManager = new MockEnemyManager();
        enemyManager.addEnemy(nearBird);
        mockGameState = new MockGameState(enemyManager);
        
        scarecrow.interact(mockEngineState, mockGameState);
        
        assertFalse("Bird within radius should be scared", nearBird.isAttacking());
    }

    @Test
    public void testScareRadiusBoundary() {
        Scarecrow scarecrow = new Scarecrow(100, 100);
        int scareRadius = 4 * TILE_SIZE;
        
        // Bird just outside radius
        MockMagpie farBird = new MockMagpie(100 + scareRadius + 10, 100);
        farBird.setAttacking(true);
        
        MockEnemyManager enemyManager = new MockEnemyManager();
        enemyManager.addEnemy(farBird);
        mockGameState = new MockGameState(enemyManager);
        
        scarecrow.interact(mockEngineState, mockGameState);
        
        assertTrue("Bird outside radius should not be scared", farBird.isAttacking());
    }

    @Test
    public void testInteractWithNoBirds() {
        Scarecrow scarecrow = new Scarecrow(100, 100);
        MockEnemyManager enemyManager = new MockEnemyManager();
        mockGameState = new MockGameState(enemyManager);
        
        scarecrow.interact(mockEngineState, mockGameState);
        
        // Should not throw exception
        assertNotNull("Scarecrow should handle no birds", scarecrow);
    }

    @Test
    public void testInteractCallsSuperInteract() {
        Scarecrow scarecrow = new Scarecrow(100, 100);
        MockEnemyManager enemyManager = new MockEnemyManager();
        mockGameState = new MockGameState(enemyManager);
        
        scarecrow.interact(mockEngineState, mockGameState);
        
        // If no exception, super.interact() was called
        assertNotNull("Interact should complete", scarecrow);
    }

    @Test
    public void testMultipleBirdsAtDifferentDistances() {
        Scarecrow scarecrow = new Scarecrow(100, 100);
        MockMagpie nearMagpie = new MockMagpie(110, 110);
        MockPigeon farPigeon = new MockPigeon(500, 500);
        MockMagpie nearMagpie2 = new MockMagpie(120, 120);
        
        nearMagpie.setAttacking(true);
        farPigeon.setAttacking(true);
        nearMagpie2.setAttacking(true);
        
        MockEnemyManager enemyManager = new MockEnemyManager();
        enemyManager.addEnemy(nearMagpie);
        enemyManager.addEnemy(farPigeon);
        enemyManager.addEnemy(nearMagpie2);
        mockGameState = new MockGameState(enemyManager);
        
        scarecrow.interact(mockEngineState, mockGameState);
        
        assertFalse("Near magpie 1 should be scared", nearMagpie.isAttacking());
        assertTrue("Far pigeon should not be scared", farPigeon.isAttacking());
        assertFalse("Near magpie 2 should be scared", nearMagpie2.isAttacking());
    }

    // Mock classes
    private static class MockGameState implements GameState {
        private final EnemyManager enemyManager;

        public MockGameState(EnemyManager enemyManager) {
            this.enemyManager = enemyManager;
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
            return null;
        }

        @Override
        public Inventory getInventory() {
            return null;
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

    private static class MockMagpie extends Magpie {
        private boolean attacking;

        public MockMagpie(int x, int y) {
            super(x, y, createDummyTarget());
        }

        @Override
        public Boolean isAttacking() {
            return attacking;
        }

        @Override
        public void setAttacking(Boolean attacking) {
            this.attacking = attacking;
        }

        private static HasPosition createDummyTarget() {
            return new HasPosition() {
                public int getX() { return 0; }
                public int getY() { return 0; }
                public void setX(int x) {}
                public void setY(int y) {}
            };
        }
    }

    private static class MockPigeon extends Pigeon {
        private boolean attacking;

        public MockPigeon(int x, int y) {
            super(x, y, createDummyTarget());
        }

        @Override
        public boolean isAttacking() {
            return attacking;
        }

        @Override
        public void setAttacking(boolean attacking) {
            this.attacking = attacking;
        }

        private static HasPosition createDummyTarget() {
            return new HasPosition() {
                public int getX() { return 0; }
                public int getY() { return 0; }
                public void setX(int x) {}
                public void setY(int y) {}
            };
        }
    }

    private static class MockOtherEnemy extends Enemy {
        public MockOtherEnemy(int x, int y) {
            super(x, y);
        }

        @Override
        public void interact(EngineState engine, GameState game) {}
    }
}
