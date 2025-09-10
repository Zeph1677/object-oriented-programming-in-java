package builder.world;

import builder.entities.tiles.Tile;
import builder.GameState;
import builder.Tickable;
import builder.ui.RenderableGroup;
import engine.EngineState;
import engine.renderer.Dimensions;
import engine.renderer.Renderable;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;



public class BeanWorld implements RenderableGroup, Tickable, World {

    private final List<Tile> tiles;

    /**
     * Construct a new empty world with no tiles.
     * This constructor should be avoided, prefer WorldBuilder instead.
     * Used mainly for testing.
     */
    public BeanWorld() {
        this.tiles = new ArrayList<>();
    }

    @Override
    public List<Tile> allTiles() {
        // Return an unmodifiable copy to ensure external code cannot modify the world.
        return Collections.unmodifiableList(tiles);
    }

    @Override
    public void place(Tile tile) {
        if (tile == null) {
            throw new IllegalArgumentException("Cannot place null tile.");
        }
        for (int i = 0; i < tiles.size(); i++){
            Tile remove = tiles.get(i);
            if (remove.getX() == tile.getX() && remove.getY() == tile.getY()) {
                tiles.remove(remove);
                break;
            }
        }
        tiles.add(tile);
    }

    @Override
    public List<Tile> tilesAtPosition(int x, int y, Dimensions dimensions) {
        List<Tile> result = new ArrayList<>();
        int tileX = dimensions.pixelToTile(x);
        int tileY = dimensions.pixelToTile(y);

        for (Tile tile : tiles) {
            int tX = dimensions.pixelToTile(tile.getX());
            int tY = dimensions.pixelToTile(tile.getY());
            if (tX == tileX && tY == tileY) {
                result.add(tile);
            }
        }
        return result;
    }

    @Override
    public void tick(EngineState state, GameState game) {
        for (Tile tile : tiles) {
            tile.tick(state);
        }
    }

    @Override
    public List<Renderable> render() {
        List<Renderable> renderables = new ArrayList<>();

        for (Tile tile : tiles) {
            // Tile first
            renderables.add(tile);
            // Stacked entities after tile
            renderables.addAll(tile.getStackedEntities());
        }
        //System.out.println(renderables);
        return renderables;

    }
}