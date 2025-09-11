package builder.entities.tiles;

import builder.entities.resources.Ore;
import builder.ui.SpriteGallery;
import engine.game.Entity;

public class OreVein extends Tile {
    public OreVein(int x, int y) {
        super(x, y, SpriteGallery.field);
        Ore ore = new Ore(x, y);
        placeOn(ore);
    }

    public Ore getOre() {
        for (Entity e : getStackedEntities()) {
            if (e instanceof Ore) {
                return (Ore) e;
            }
        }

        return null;
    }
}
