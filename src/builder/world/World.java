package builder.world;

import engine.renderer.Dimensions;

public interface World {
    List<Tile> tilesAtPosition(int x, int y, Dimensions dimensions)
    public void place(Tile);
    List<Tile>allTiles();
}
