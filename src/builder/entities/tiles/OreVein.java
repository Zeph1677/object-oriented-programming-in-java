package builder.entities.tiles;

import builder.entities.resources.Ore;
import builder.ui.SpriteGallery;
import engine.game.Entity;

public class OreVein extends Tile {
    private Ore ore;

    public OreVein(int x, int y) {
        super(x, y, SpriteGallery.field);
        ore = new Ore(x, y);
        placeOn(ore);
    }

    public Ore getOre() {
//        for (Entity e : getStackedEntities()) {
//            if (e instanceof Ore) {
////                return e = new Ore(x, y);
//            }
//        }
//        return null;
        return ore;
    }
}
