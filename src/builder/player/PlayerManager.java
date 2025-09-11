package builder.player;

import builder.GameState;
import builder.world.World;
import builder.entities.tiles.Tile;
import builder.entities.tiles.Water;
import engine.renderer.Dimensions;
import engine.EngineState;
import engine.game.Direction;
import engine.input.KeyState;
import engine.renderer.Renderable;
import engine.timing.*;

import java.util.ArrayList;
import java.util.List;

public class PlayerManager {
    private ChickenFarmer player;

    private boolean isWalkableTile(int x, int y, GameState game) {
        World world = game.getWorld();
        Dimensions dimensions = new Dimensions() {
            @Override
            public int tileSize() {
                return 32;
            }

            @Override
            public int windowSize() {
                return 32;
            }
        };
        return world.tilesAtPosition(x, y, dimensions).stream()
                .allMatch(tile -> tile.canWalkThrough());
    }

    public Player getPlayer() {
        return this.player;
    }

    public PlayerManager(int x, int y) {
        this.player = new ChickenFarmer(x, y);
    }

    public void tick(EngineState state, GameState game) {
        player.tick(state);
        KeyState style = state.getKeys();
        Dimensions dimensions = state.getDimensions();
        World world = game.getWorld();

        Direction direction = null;
        int nextX = player.getX();
        int nextY = player.getY();

        if (style.isDown('d') || style.isDown('D')) {
            direction = Direction.EAST;
            nextX += 1;
        } else if (style.isDown('a') || style.isDown('A')) {
            direction = Direction.WEST;
            nextX -= 1;
        } else if (style.isDown('w') || style.isDown('W')) {
            direction = Direction.NORTH;
            nextY -= 1;
        } else if (style.isDown('s') || style.isDown('S')) {
            direction = Direction.SOUTH;
            nextY += 1;
        }

        // Use walkable check instead of water check
        if (direction != null && isWalkableTile(nextX, nextY, game)) {
            player.move(direction, 1);
        }

        List<Tile> here = world.tilesAtPosition(player.getX(), player.getY(), dimensions);
        for (Tile tile : here) {
            tile.interact(state, game);
            if (state.getMouse().isLeftPressed()) {
                tile.use(state, game);
            }
        }
    }

    public List<Renderable> render() {
        List<Renderable> renderables = new ArrayList<>();
        renderables.add(player);
        return renderables;
    }
}
