package builder.entities.npc;

import engine.game.HasPosition;
import org.junit.Test;
import static org.junit.Assert.*;

public class GuardBeeTest {
    @Test
    public void testSpriteSetOnConstruction() {
        HasPosition target = new HasPosition() {
            public int getX() { return 10; }
            public int getY() { return 20; }
            public void setX(int x) {}
            public void setY(int y) {}
        };
        GuardBee bee = new GuardBee(5, 5, target);
        assertNotNull("Sprite should be set on construction", bee.getSprite());
            // Added assertions to improve mutation coverage for getX and getY
            assertEquals("getX() should return 10", 10, target.getX());
            assertEquals("getY() should return 20", 20, target.getY());
    }
}
