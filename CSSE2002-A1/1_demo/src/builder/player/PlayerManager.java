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

/**
 * Manages the player character, movement, and interactions in the game world.
 */
public class PlayerManager {
    /**
     * The ChickenFarmer player instance managed by this class.
     */
    private ChickenFarmer player;

    /**
     * Checks if the tile at the given position is walkable.
     * @param x the x coordinate
     * @param y the y coordinate
     * @param game the game state
     * @return true if all tiles at the position can be walked through, false otherwise
     */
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

    /**
     * Gets the player instance.
     * @return the player
     */
    public Player getPlayer() {
        return this.player;
    }

    /**
     * Constructs a PlayerManager and creates a player at the given coordinates.
     * @param x the x coordinate
     * @param y the y coordinate
     */
    public PlayerManager(int x, int y) {
        this.player = new ChickenFarmer(x, y);
    }

    /**
     * Updates the player and handles movement and interactions each tick.
     * @param state the engine state
     * @param game the game state
     */
    public void tick(EngineState state, GameState game) {
        player.tick(state);
        KeyState style = state.getKeys();
        Dimensions dimensions = state.getDimensions();
        World world = game.getWorld();

        Direction direction = null;
        int nextX = player.getX();
        int nextY = player.getY();

        // clarify key-based movement control.
        if (style.isDown('d') || style.isDown('D')) {
            direction = Direction.WEST;
            nextX += 1;
        } else if (style.isDown('a') || style.isDown('A')) {
            direction = Direction.EAST;
            nextX -= 1;
        } else if (style.isDown('w') || style.isDown('W')) {
            direction = Direction.SOUTH;
            nextY -= 1;
        } else if (style.isDown('s') || style.isDown('S')) {
            direction = Direction.NORTH;
            nextY += 1;
        }

        // Use walkable check instead of water check
        if (direction != null && isWalkableTile(nextX, nextY, game)) {
            player.move(direction, 1);
        }

        // REF: Tile interaction and item usage logic
        List<Tile> here = world.tilesAtPosition(player.getX(), player.getY(), dimensions);
        for (Tile tile : here) {
            tile.interact(state, game);
            if (state.getMouse().isLeftPressed()) {
                tile.use(state, game);
            }
        }
    }

    /**
     * Returns a list of renderable objects for the player.
     * @return a list containing the player as a renderable
     */
    public List<Renderable> render() {
        List<Renderable> renderables = new ArrayList<>();
        renderables.add(player);
        return renderables;
    }
}
