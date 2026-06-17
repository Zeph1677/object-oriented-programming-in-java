package demos;

import builder.player.PlayerManager;
import builder.util.GameStateBuilder;
import engine.core.headless.MockKeys;
import engine.util.MockEngineState;
import org.junit.Test;

import java.util.List;

import static org.junit.Assert.assertEquals;

public class InvertTest {
    private void simulatePressAndTick(char key, int frame, PlayerManager playerManager) {
        final MockKeys mockKeys = new MockKeys(List.of(key));
        playerManager.tick(
                new MockEngineState(mockKeys, frame),
                GameStateBuilder.from(playerManager.getPlayer()));
    }

    @Test
    public void invertedControls() {
        int startX = 40;
        int startY = 40;
        PlayerManager manager = new PlayerManager(startX, startY);

        simulatePressAndTick('w', 1, manager);
        assertEquals(startY + 1, manager.getPlayer().getY());

        simulatePressAndTick('d', 2, manager);
        assertEquals(startX - 1, manager.getPlayer().getX());

        simulatePressAndTick('a', 3, manager);
        assertEquals(startX,  manager.getPlayer().getX());

        simulatePressAndTick('s', 4, manager);
        assertEquals(startY, manager.getPlayer().getY());
    }

    @Test
    public void invertedControlsLongerWalk() {
        int startX = 40;
        int startY = 40;
        PlayerManager manager = new PlayerManager(startX, startY);

        for (int i = 0; i < 30; i++) {
            simulatePressAndTick('a', 1, manager);
        }
        assertEquals(startX + 30, manager.getPlayer().getX());
    }
}
