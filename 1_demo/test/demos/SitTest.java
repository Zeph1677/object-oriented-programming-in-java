package demos;

import builder.player.ChickenFarmer;
import builder.ui.SpriteGallery;
import engine.game.Direction;
import engine.util.MockEngineState;
import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class SitTest {
    @Test
    public void faceUp() {
        ChickenFarmer farmer = new ChickenFarmer(4, 4);

        farmer.tick(new MockEngineState());

        assertEquals(SpriteGallery.activities.getSprite("sit"),
                farmer.getSprite());
    }

    @Test
    public void faceUpAfterWalking() {
        ChickenFarmer farmer = new ChickenFarmer(20, 20);

        for (int i = 0; i < 10; i++) {
            farmer.tick(new MockEngineState());
            farmer.move(Direction.EAST, 1);
        }

        farmer.tick(new MockEngineState());
        assertEquals(SpriteGallery.activities.getSprite("sit"),  farmer.getSprite());

    }
}
