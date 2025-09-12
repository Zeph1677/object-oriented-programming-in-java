package builder.world;

import builder.GameState;
import builder.Tickable;
import builder.entities.tiles.Tile;
import builder.ui.RenderableGroup;
import engine.EngineState;
import engine.game.Entity;
import engine.renderer.Dimensions;
import engine.renderer.Renderable;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


/**
 * Implementation of the World interface representing a collection of tiles.
 * Supports placing, ticking, and rendering tiles.
 */
public class BeanWorld implements RenderableGroup, Tickable, World {

    /**
     * List of all tiles in the world.
     */
    private final List<Tile> tiles;

    /**
     * Construct a new empty world with no tiles.
     * This constructor should be avoided, prefer WorldBuilder instead.
     * Used mainly for testing.
     */
    public BeanWorld() {
        this.tiles = new ArrayList<>();
    }

    /**
     * Returns a copy of all tiles in the world.
     *
     * @return Unmodifiable list of all tiles.
     */
    @Override
    public List<Tile> allTiles() {
        // Return an unmodifiable copy to ensure external code cannot modify the world.
        return new ArrayList<>(tiles);
    }

    /**
     * Places a tile in the world, replacing any tile at the same position.
     *
     * @param tile The tile to place.
     * @throws IllegalArgumentException if tile is null.
     */
    @Override
    public void place(Tile tile) {
        if (tile == null) {
            throw new IllegalArgumentException("Cannot place null tile.");
        }
        // Remove any existing tile at the same position
        for (int i = 0; i < tiles.size(); i++) {
            Tile remove = tiles.get(i);
            if (remove.getX() == tile.getX() && remove.getY() == tile.getY()) {
                tiles.remove(remove);
                break;
            }
        }
        tiles.add(tile);
    }

    /**
     * Returns all tiles at the given pixel position.
     *
     * @param x X pixel coordinate.
     * @param y Y pixel coordinate.
     * @param dimensions Grid dimensions for conversion.
     * @return List of tiles at the specified position.
     */
    @Override
    public List<Tile> tilesAtPosition(int x, int y, Dimensions dimensions) {
        List<Tile> result = new ArrayList<>();
        int tileX = dimensions.pixelToTile(x);
        int tileY = dimensions.pixelToTile(y);

        for (Tile tile : tiles) {
            if (dimensions.pixelToTile(tile.getX()) == tileX
                    && dimensions.pixelToTile(tile.getY()) == tileY) {
                result.add(tile);
            }
        }
        return result;
    }

    /**
     * Ticks all tiles in the world, removing any marked for removal.
     *
     * @param state The current engine state.
     * @param game The current game state.
     */
    @Override
    public void tick(EngineState state, GameState game) {
        List<Tile> allTiles = new ArrayList<>(tiles);

        tiles.removeIf(Entity::isMarkedForRemoval);

        // Tick each remaining tile
        for (Tile tile : tiles) {
            tile.tick(state);
        }
    }

    /**
     * Renders all tiles in the world.
     *
     * @return List of renderable objects for all tiles.
     */
    @Override
    public List<Renderable> render() {
        List<Renderable> renderables = new ArrayList<>();

        for (Tile tile : tiles) {
            renderables.addAll(tile.render());
        }
        return renderables;
    }
}