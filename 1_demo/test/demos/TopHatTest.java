package demos;

import builder.player.PlayerManager;
import builder.ui.SpriteGallery;
import builder.util.GameStateBuilder;
import engine.core.headless.MockKeys;
import engine.renderer.Renderable;
import engine.util.MockEngineState;
import org.junit.Test;

import java.util.List;

import static org.junit.Assert.*;

public class TopHatTest {
    private void simulatePressAndTick(char key, int frame, PlayerManager playerManager) {
        final MockKeys mockKeys = new MockKeys(List.of(key));
        playerManager.tick(
                new MockEngineState(mockKeys, frame),
                GameStateBuilder.from(playerManager.getPlayer()));
    }

    @Test
    public void topHat() {
        PlayerManager manager = new PlayerManager(40, 20);

        boolean hasHat = false;
        for (Renderable renderable : manager.render()) {
            if (renderable.getSprite().equals(SpriteGallery.hats.getSprite("top"))) {
                hasHat = true;
                assertEquals("Hat at wrong location", 40, renderable.getX());
                assertEquals("Hat at wrong location", 16, renderable.getY());
            }
        }
        assertTrue(hasHat);
    }

    @Test
    public void topHatMoves() {
        PlayerManager manager = new PlayerManager(40, 20);

        for (int i = 0; i < 20; i++) {
            simulatePressAndTick('d', i, manager);
        }

        int playerX = manager.getPlayer().getX();
        int playerY = manager.getPlayer().getY();

        boolean hasHat = false;
        for (Renderable renderable : manager.render()) {
            if (renderable.getSprite().equals(SpriteGallery.hats.getSprite("top"))) {
                hasHat = true;
                assertEquals("Hat at wrong location", playerX, renderable.getX());
                assertEquals("Hat at wrong location", playerY - 4, renderable.getY());
            }
        }
        assertTrue(hasHat);
    }
}
