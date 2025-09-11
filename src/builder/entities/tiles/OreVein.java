package builder.entities.tiles;

//import builder.entities.resources.Ore;
import builder.ui.SpriteGallery;

public class OreVein extends Tile {
    public OreVein(int x, int y) {
        super(x, y, SpriteGallery.field);
        updateSprite("default");
//        this.placeOn(new Ore(x, y));
    }

    public boolean isWalkable() {
        return true;
    }
}
