package builder.world;

import builder.GameState;
import builder.Tickable;
import builder.entities.tiles.Tile;
import builder.ui.RenderableGroup;

import engine.EngineState;
import engine.renderer.Dimensions;
import engine.renderer.Renderable;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.function.Predicate;

/**
 * A world instance for the JavaBeans game.
 *
 * <p>A world consists of a grid of tiles. The tiles must be updated by the world each tick and
 * appropriately rendered via the render method.
 *
 * @test
 * @stage2
 */
public class BeanWorld implements RenderableGroup, Tickable, World {

    private final List<Tile> tiles = new ArrayList<>();

    /**
     * Construct a new empty world with no tiles.
     *
     * <p>This constructor should be avoided and {@link WorldBuilder} methods should be preferred.
     *
     * <p>This constructor should be used when testing the class.
     */
    BeanWorld() {}

    /**
     * Finds all tiles that contain the given pixel coordinates.
     *
     * @param x The x-axis (horizontal) coordinate in pixels.
     * @param y The y-axis (vertical) coordinate in pixels.
     * @param dimensions The dimensions of the world.
     * @return all tiles that contain the given pixel coordinates.
     */
    @Override
    public List<Tile> tilesAtPosition(int x, int y, Dimensions dimensions) {
        int gridX = dimensions.pixelToTile(x);
        int gridY = dimensions.pixelToTile(y);
        return tiles.stream()
                .filter(tile
                        -> dimensions.pixelToTile(tile.getX())
                        == gridX && dimensions.pixelToTile(tile.getY()) == gridY)
                .toList();
    }

    @Override
    public List<Tile> allTiles() {
        return Collections.unmodifiableList(new ArrayList<>(tiles));
    }

    @Override
    public void place(Tile tile) {
        if (tile == null) {
            throw new IllegalArgumentException("Cannot place null tile");
        }
        if (tiles.contains(tile)) {
            throw new IllegalArgumentException("Tile already exists in world");
        }
        this.tiles.add(tile);
    }

    /**
     * Flexible selector for tiles meeting specific conditions.
     */
    public List<Tile> tileSelector(Predicate<Tile> filter) {
        return tiles.stream().filter(filter).toList();
    }

    /**
     * Progress the state of the world. The world is progressed by calling the {@link
     * Tile#tick(EngineState)} method on every world tile.
     *
     * @param state The state of the engine, including the mouse, keyboard information and
     *     dimension. Useful for processing keyboard presses or mouse movement.
     * @param game The state of the game, including the player and world. Can be used to query or
     *     update the game state.
     */
    @Override
    public void tick(EngineState state, GameState game) {
        for (Tile tile : this.tiles) {
            tile.tick(state);
        }
    }

    /**
     * A collection of items to render, including every tile and stacked entity in the world.
     *
     * <p>The order of the list must be consistent with {@link Tile#render()}; that is, a tile must
     * occur in the list before any of its stacked entities and the stacked entities order must
     * match {@link Tile#getStackedEntities()}.
     *
     * <p>Otherwise, any ordering is appropriate.
     *
     * @return The list of renderables required to draw the world to the screen.
     */
    @Override
    public List<Renderable> render() {
        List<Renderable> result = new ArrayList<>();
        for (Tile tile : tiles) {
            result.addAll(tile.render());
        }
        return result;
    }
}
