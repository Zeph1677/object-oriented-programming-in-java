package builder.entities.npc.spawners;

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 * Test suite for the PigeonSpawner class.
 */
public class PigeonSpawnerTest {

    private PigeonSpawner spawner;

    @Before
    public void setUp() {
        spawner = new PigeonSpawner(100, 200, 500);
    }

    @Test
    public void testConstructorInitialization() {
        assertNotNull("Timer should be initialized", spawner.getTimer());
        assertEquals("X position should be set correctly", 100, spawner.getX());
        assertEquals("Y position should be set correctly", 200, spawner.getY());
    }

    @Test
    public void testPositionGetters() {
        assertEquals("X getter should return correct position", 100, spawner.getX());
        assertEquals("Y getter should return correct position", 200, spawner.getY());
    }

    @Test
    public void testTimerNotNull() {
        assertNotNull("Timer should never be null", spawner.getTimer());
    }

    @Test
    public void testMultipleInstances() {
        PigeonSpawner spawner2 = new PigeonSpawner(300, 400, 1000);
        
        assertEquals("First spawner X should be correct", 100, spawner.getX());
        assertEquals("Second spawner X should be correct", 300, spawner2.getX());
        assertEquals("First spawner Y should be correct", 200, spawner.getY());
        assertEquals("Second spawner Y should be correct", 400, spawner2.getY());
    }

    @Test
    public void testTimerUniqueness() {
        PigeonSpawner spawner2 = new PigeonSpawner(300, 400, 1000);
        
        assertNotSame("Each spawner should have its own timer", 
                      spawner.getTimer(), spawner2.getTimer());
    }

    @Test
    public void testDefaultDuration() {
        PigeonSpawner spawnerWithZeroDuration = new PigeonSpawner(50, 75, 0);
        assertNotNull("Timer should be created even with zero duration", 
                      spawnerWithZeroDuration.getTimer());
    }

    @Test
    public void testNegativeDuration() {
        PigeonSpawner spawnerWithNegativeDuration = new PigeonSpawner(50, 75, -100);
        assertNotNull("Timer should be created even with negative duration", 
                      spawnerWithNegativeDuration.getTimer());
    }
}