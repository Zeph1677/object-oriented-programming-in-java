package builder.player;

import builder.GameState;
import engine.renderer.Renderable;

import java.util.List;

public class PlayerManager {

    public PlayerManager(int x, int y) {
        player = new ChickenFarmer(x, y);

    }

    public Player getPlayer() {
    }

    public List<Renderable> render() {
        return List.of(player);
    }

    public void tick(EngineState state, GameState game) {
        // Handle movement keys and progress player
    }
}