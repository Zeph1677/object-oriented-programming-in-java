package builder.entities.tiles;

import builder.ui.SpriteGallery;

/**
 * Represents a water tile that cannot be walked through.
 */
public class Water extends Tile {
    /**
     * Constructs a Water tile at the given coordinates.
     * @param x the x coordinate
     * @param y the y coordinate
     */
    public Water(int x, int y) {
        super(x, y, SpriteGallery.water);
        updateSprite("default");
    }

    @Override
    public boolean canWalkThrough() {
        return false;
    }
}
