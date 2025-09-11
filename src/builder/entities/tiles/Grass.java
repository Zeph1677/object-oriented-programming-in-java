package builder.entities.tiles;

import builder.GameState;
import builder.inventory.Inventory;
import builder.inventory.items.Hoe;
import builder.inventory.items.Item;
import builder.ui.SpriteGallery;
import engine.EngineState;

public class Grass extends Tile {
    public Grass(int x, int y) {
        super(x, y, SpriteGallery.grass);
        updateSprite("default");
    }

    public void use(EngineState state, GameState game) {
        Item heldItem = game.getInventory().getHolding();
        if (heldItem instanceof Hoe) {
            markForRemoval();
            Dirt dirt = new Dirt(getX(), getY());
            game.getWorld().place(dirt);
        }
    }
}
