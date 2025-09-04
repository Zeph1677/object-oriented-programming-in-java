package builder.player;

import builder.EngineState;
import builder.GameState;
import engine.renderer.Renderable;

import java.util.List;

public class PlayerManager {
    private ChickenFarmer player;

    public PlayerManager(int x, int y) {
        player = new ChickenFarmer(x, y);
    }

    public Player getPlayer() {
        return player;
    }

    public List<Renderable> render() {
        return List.of(player);
    }

    public void tick(EngineState state, GameState game) {
        // Handle movement keys and progress player
    }
}