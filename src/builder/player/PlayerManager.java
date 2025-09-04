package builder.player;

import builder.GameState;
import engine.EngineState;
import engine.game.Direction;
import engine.input.KeyState;
import engine.renderer.Renderable;

import java.util.List;

public class PlayerManager {
    private final ChickenFarmer player;

    public PlayerManager(int x, int y) {
        player = new ChickenFarmer(x, y);
    }

    public Player getPlayer() {
        return this.player;
    }

    public List<Renderable> render() {
        return List.of(player);
    }


    public void tick(EngineState state, GameState game) {
        this.player.tick(state);
        // Handle movement keys and progress player
        KeyState key = state.getKeys();
        if(key.isDown('w' )|| key.isDown('W')){
            player.move(Direction.NORTH, 1);
        } else if (key.isDown('s')|| key.isDown('S')){
            player.move(Direction.SOUTH, 1);
        } else if (key.isDown('a')|| key.isDown('A')){
            player.move(Direction.WEST, 1);
        } else if (key.isDown('d')|| key.isDown('D')){
            player.move(Direction.EAST, 1);
        }

    }
}