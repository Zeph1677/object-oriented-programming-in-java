package builder.player;

import builder.GameState;
import builder.ui.SpriteGallery;
import engine.EngineState;
import engine.art.sprites.Sprite;
import engine.art.sprites.SpriteGroup;
import engine.game.Direction;
import engine.input.KeyState;
import engine.renderer.Renderable;
import engine.timing.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class PlayerManager {
    private ChickenFarmer player;

    public Player getPlayer(){
        return this.player;
    }

    public PlayerManager(int x, int y){
        this.player = new ChickenFarmer(x, y);
    }

    public void tick(EngineState state, GameState game) {
        KeyState style = state.getKeys();
        Direction direction = null;

        // set the sprites appropriately
        if (style.isDown('d') || style.isDown('D')){
            direction = Direction.EAST;
            player.move(direction, 1);
        } else if (style.isDown('a') || style.isDown('A')) {
            direction = Direction.WEST;
            player.move(direction, 1);
        } else if (style.isDown('w')|| style.isDown('W')) {
            direction = Direction.NORTH;
            player.move(direction, 1);
        } else if (style.isDown('s') || style.isDown('S')) {
            direction = Direction.SOUTH;
            player.move(direction, 1);
        }
    }
//test
    public List<Renderable> render(){
        List<Renderable> renderables = new ArrayList<>();
        renderables.add(player);
        return renderables;
    }
}