package builder.entities.npc;

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 * Test suite for the Npc abstract class.
 */
public class NpcTest {

    private TestNpc npc;

    @Before
    public void setUp() {
        npc = new TestNpc(100, 150);
    }

    @Test
    public void testConstructorPosition() {
        assertEquals("X position should be set correctly", 100, npc.getX());
        assertEquals("Y position should be set correctly", 150, npc.getY());
    }

    @Test
    public void testSpeedGetterSetter() {
        npc.setSpeed(3.5);
        assertEquals("Speed should be set correctly", 3.5, npc.getSpeed(), 0.01);
        
        npc.setSpeed(0.0);
        assertEquals("Zero speed should be allowed", 0.0, npc.getSpeed(), 0.01);
    }

    @Test
    public void testDirectionGetterSetter() {
        npc.setDirection(45);
        assertEquals("Direction should be set correctly", 45, npc.getDirection());
        
        npc.setDirection(360);
        assertEquals("Direction should normalize to 0", 0, npc.getDirection());
        
        npc.setDirection(450);
        assertEquals("Direction should normalize", 90, npc.getDirection());
    }

    @Test
    public void testDistanceCalculation() {
        // Distance from (100, 150) to (103, 154) should be 5 (3-4-5 triangle)
        int distance = npc.testDistanceFrom(103, 154);
        assertEquals("Distance calculation should be correct", 5, distance);
        
        // Distance to same point should be 0
        int sameDistance = npc.testDistanceFrom(100, 150);
        assertEquals("Distance to same point should be 0", 0, sameDistance);
    }

    @Test
    public void testDistanceFromEntity() {
        TestNpc otherNpc = new TestNpc(103, 154);
        int distance = npc.testDistanceFrom(otherNpc);
        assertEquals("Distance between NPCs should be correct", 5, distance);
    }

    @Test
    public void testMovement() {
        npc.setDirection(0); // East
        npc.setSpeed(2.0);
        npc.move();
        
        assertEquals("X should increase when moving east", 102, npc.getX());
        assertEquals("Y should remain same when moving east", 150, npc.getY());
    }

    @Test
    public void testMovementSouth() {
        npc.setDirection(90); // South
        npc.setSpeed(3.0);
        npc.move();
        
        assertEquals("X should remain same when moving south", 100, npc.getX());
        assertEquals("Y should increase when moving south", 153, npc.getY());
    }

    // Test implementation of abstract Npc class
    private static class TestNpc extends Npc {
        public TestNpc(int x, int y) {
            super(x, y);
        }
        
        // Access protected methods for testing
        public int testDistanceFrom(int x, int y) {
            return super.distanceFrom(x, y);
        }
        
        public int testDistanceFrom(TestNpc other) {
            return super.distanceFrom(other);
        }
    }
}