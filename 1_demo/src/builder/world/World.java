package builder.world;

import builder.entities.tiles.Tile;
import engine.renderer.Dimensions;

import java.util.List;

/**
 * Interface for a world containing tiles and supporting tile operations.
 */
public interface World {
    /**
     * Gets the list of tiles at the specified position.
     * @param x the x coordinate
     * @param y the y coordinate
     * @param dimensions the dimensions for pixel-to-tile conversion
     * @return the list of tiles at the position
     */
    List<Tile> tilesAtPosition(int x, int y, Dimensions dimensions);

    /**
     * Places a tile in the world.
     * @param tile the tile to place
     */
    void place(Tile tile);

    /**
     * Gets all tiles in the world.
     * @return a list of all tiles
     */
    List<Tile> allTiles();
}

