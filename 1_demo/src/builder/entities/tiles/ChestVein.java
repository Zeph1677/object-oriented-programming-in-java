package builder.entities.tiles;

import builder.entities.resources.Chest;
import builder.entities.resources.Ore;
import builder.ui.SpriteGallery;
import engine.game.Entity;

/**
 * Represents a tile containing an ore vein with an Ore resource.
 */
public class ChestVein extends Tile {
    private Chest chest;

    /**
     * Constructs an OreVein tile at the given coordinates and places an Ore on it.
     * @param x the x coordinate
     * @param y the y coordinate
     */
    public ChestVein(int x, int y) {
        super(x, y, SpriteGallery.field);
        chest = new Chest(x, y);
//        placeOn(chest);
    }

    /**
     * Gets the Ore resource on this tile.
     * @return the Ore entity
     */
    public Chest getChest() {
        return chest;
    }
}
