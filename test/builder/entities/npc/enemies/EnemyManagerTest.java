package builder.entities.npc.enemies;

import builder.GameState;
import builder.entities.npc.NpcManager;
import builder.entities.npc.spawners.Spawner;
import builder.inventory.Inventory;
import builder.player.Player;
import builder.world.World;
import engine.EngineState;
import engine.game.HasPosition;
import engine.renderer.Dimensions;
import engine.renderer.TileGrid;
import engine.timing.TickTimer;
import org.junit.Before;
import org.junit.Test;
import scenarios.mocks.MockEngineState;

import java.util.ArrayList;
import java.util.List;

import static org.junit.Assert.*;

/**
 * Tests for EnemyManager to cover construction, getters, factory methods, cleanup,
 * ticking behavior, interaction routing, and rendering.
 */
public class EnemyManagerTest {

    private static final int TILES_PER_ROW = 25;
    private static final int SIZE = 2000;

    private EngineState engine;
    private GameState game;

    @Before
    public void setUp() {
        Dimensions dims = new TileGrid(TILES_PER_ROW, SIZE);
        this.engine = new MockEngineState(dims);
        this.game = new MockGameState();
    }

    // -------------------- Basic getters/setters and lists --------------------

    @Test
    public void testSpawnGettersAndSetters() {
        EnemyManager mgr = new EnemyManager(engine.getDimensions());
        mgr.setSpawnX(123);
        mgr.setSpawnY(456);
        assertEquals(123, mgr.getSpawnX()); // kills: getSpawnX -> 0 or wrong math
        assertEquals(456, mgr.getSpawnY()); // kills: getSpawnY -> 0 or wrong math
    }

    @Test
    public void testGetSpawnersAndBirdsNotNullAndLive() {
        EnemyManager mgr = new EnemyManager(engine.getDimensions());
        assertNotNull(mgr.getSpawners());   // kills: getSpawners -> null
        assertNotNull(mgr.getBirds());      // kills: getBirds -> null
        assertTrue(mgr.getSpawners().isEmpty());
        assertTrue(mgr.getBirds().isEmpty());

        // add a spawner and verify it appears
        RecordingSpawner sp = new RecordingSpawner(10, 20);
        mgr.add(sp);
        assertEquals(1, mgr.getSpawners().size());
        assertSame(sp, mgr.getSpawners().get(0));
    }

    // -------------------- Factory methods and filters --------------------

    @Test
    public void testMkMAddsMagpieAndGetMagpiesFilters() {
        EnemyManager mgr = new EnemyManager(engine.getDimensions());
        mgr.setSpawnX(11);
        mgr.setSpawnY(22);
        MockPlayer player = new MockPlayer(100, 100);

        Magpie m = mgr.mkM(player);
        assertNotNull(m); // kills: mkM -> null
        assertEquals(1, mgr.getBirds().size());
        assertSame(m, mgr.getBirds().get(0));

        // add a pigeon too; ensure filter returns only magpies
        mgr.mkP(new HasPosition() {
            private int x = 5, y = 6;
            @Override public int getX() { return x; }
            @Override public int getY() { return y; }
            @Override public void setX(int x) { this.x = x; }
            @Override public void setY(int y) { this.y = y; }
        });
        ArrayList<Magpie> magpies = mgr.getMagpies();
        assertNotNull(magpies); // kills: getMagpies -> null
        assertEquals(1, magpies.size());   // kills: getMagpies condition mutations
        assertSame(m, magpies.get(0));
    }

    @Test
    public void testMkPAddsPigeon() {
        EnemyManager mgr = new EnemyManager(engine.getDimensions());
        mgr.setSpawnX(33);
        mgr.setSpawnY(44);
        Pigeon p = mgr.mkP(new HasPosition() {
            private int x = 1, y = 2;
            @Override public int getX() { return x; }
            @Override public int getY() { return y; }
            @Override public void setX(int x) { this.x = x; }
            @Override public void setY(int y) { this.y = y; }
        });
        assertNotNull(p); // kills: mkP -> null
        assertEquals(1, mgr.getBirds().size());
        assertSame(p, mgr.getBirds().get(0));
    }

    @Test
    public void testMkEReturnsEagleNotAddedToBirds() {
        EnemyManager mgr = new EnemyManager(engine.getDimensions());
        mgr.setSpawnX(7);
        mgr.setSpawnY(8);
        MockPlayer player = new MockPlayer(10, 10);
        Eagle e = mgr.mkE(player);
        assertNotNull(e); // kills: mkE -> null
        assertTrue("mkE should not add to birds list", mgr.getBirds().isEmpty());
    }

    @Test
    public void testGetAllEnemiesReturnsList() {
        EnemyManager mgr = new EnemyManager(engine.getDimensions());
        mgr.setSpawnX(1);
        mgr.setSpawnY(2);
        mgr.mkM(new MockPlayer(0, 0));
        ArrayList<Enemy> all = mgr.getAllEnemies();
        assertNotNull(all); // kills: getAllEnemies -> null
        assertEquals(1, all.size());
        // Should be the same underlying list reference (implementation returns field)
        assertSame(mgr.getBirds(), all);
    }

    // -------------------- Cleanup and tick behavior --------------------

    @Test
    public void testCleanupRemovesMarkedEnemiesFromEndSafely() {
        EnemyManager mgr = new EnemyManager(engine.getDimensions());
        // Add three enemies, mark last two for removal to exercise reverse iteration
        RecordingEnemy keep = new RecordingEnemy(0, 0);
        RecordingEnemy remove1 = new RecordingEnemy(1, 1);
        RecordingEnemy remove2 = new RecordingEnemy(2, 2);
        mgr.getBirds().add(keep);
        mgr.getBirds().add(remove1);
        mgr.getBirds().add(remove2);
        remove1.markNow();
        remove2.markNow();

        mgr.cleanup(); // kills: loop direction/condition mutations and conditional removal

        assertEquals(1, mgr.getBirds().size());
        assertSame(keep, mgr.getBirds().get(0));
    }

    @Test
    public void testTickInvokesCleanupSpawnersAndBirds() {
        EnemyManager mgr = new EnemyManager(engine.getDimensions());
        RecordingSpawner sp1 = new RecordingSpawner(5, 5);
        RecordingSpawner sp2 = new RecordingSpawner(6, 6);
        mgr.add(sp1);
        mgr.add(sp2);

        RecordingEnemy alive = new RecordingEnemy(10, 10);
        RecordingEnemy doomed = new RecordingEnemy(11, 11);
        doomed.markNow(); // should be removed by initial cleanup and not ticked
        mgr.getBirds().add(alive);
        mgr.getBirds().add(doomed);

        mgr.tick(engine, game); // kills: removed calls to cleanup/spawner.tick/enemy.tick

        assertEquals("Doomed enemy should be removed before ticking", 1, mgr.getBirds().size());
        assertEquals(1, sp1.tickCalls);
        assertEquals(1, sp2.tickCalls);
        assertEquals(1, alive.tickCalls);
    }

    // -------------------- Interaction routing --------------------

    @Test
    public void testInteractCallsOnlyInteractableSpawnersAndAllBirds() {
        EnemyManager mgr = new EnemyManager(engine.getDimensions());
        RecordingSpawner nonInteractable = new RecordingSpawner(1, 1);
        InteractableSpawner interactable = new InteractableSpawner(2, 2);
        mgr.add(nonInteractable);
        mgr.add(interactable);

        RecordingEnemy bird = new RecordingEnemy(3, 3);
        mgr.getBirds().add(bird);

        mgr.interact(engine, game); // kills: instanceof condition mutations for both loops

        assertEquals("Interact should be called on interactable spawner only", 0, nonInteractable.interactCalls);
        assertEquals(1, interactable.interactCalls);
        assertEquals("Birds implement Interactable, so interact should be called", 1, bird.interactCalls);
    }

    // -------------------- Rendering --------------------

    @Test
    public void testRenderReturnsCopyContainingBirds() {
        EnemyManager mgr = new EnemyManager(engine.getDimensions());
        RecordingEnemy e1 = new RecordingEnemy(9, 9);
        RecordingEnemy e2 = new RecordingEnemy(10, 10);
        mgr.getBirds().add(e1);
        mgr.getBirds().add(e2);

        List<?> out = mgr.render(); // kills: render -> emptyList
        assertNotNull(out);
        assertEquals(2, out.size());
        assertTrue(out.contains(e1));
        assertTrue(out.contains(e2));
        // Ensure it's a copy, not the same list
        assertNotSame(mgr.getBirds(), out);
    }

    // -------------------- Test doubles --------------------

    private static class RecordingSpawner implements Spawner {
        int x, y;
        int tickCalls = 0;
        int interactCalls = 0; // will remain 0 as not Interactable

        RecordingSpawner(int x, int y) {
            this.x = x; this.y = y;
        }

        @Override public TickTimer getTimer() { return null; }
        @Override public void tick(EngineState state, GameState game) { tickCalls++; }
        @Override public int getX() { return x; }
        @Override public void setX(int x) { this.x = x; }
        @Override public int getY() { return y; }
        @Override public void setY(int y) { this.y = y; }
    }

    private static class InteractableSpawner extends RecordingSpawner implements builder.entities.Interactable {
        int interactCalls = 0;
        InteractableSpawner(int x, int y) { super(x, y); }
        @Override public void interact(EngineState state, GameState game) { interactCalls++; }
    }

    private static class RecordingEnemy extends Enemy {
        int tickCalls = 0;
        int interactCalls = 0;

        RecordingEnemy(int x, int y) { super(x, y); }

        @Override
        public void tick(EngineState state, GameState game) {
            tickCalls++;
            super.tick(state, game);
        }

        @Override
        public void interact(EngineState state, GameState game) {
            interactCalls++;
        }

        void markNow() { this.markForRemoval(); }
    }

    private static class MockPlayer implements Player {
        private int x, y;
        MockPlayer(int x, int y) { this.x = x; this.y = y; }
        @Override public int getX() { return x; }
        @Override public int getY() { return y; }
        @Override public void setX(int x) { this.x = x; }
        @Override public void setY(int y) { this.y = y; }
        @Override public int getDamage() { return 1; }
        @Override public String getID() { return "mock-player"; }
    }

    private static class MockGameState implements GameState {
        @Override public World getWorld() { return null; }
        @Override public NpcManager getNpcs() { return null; }
        @Override public EnemyManager getEnemies() { return null; }
        @Override public Player getPlayer() { return null; }
        @Override public Inventory getInventory() { return null; }
    }
}
