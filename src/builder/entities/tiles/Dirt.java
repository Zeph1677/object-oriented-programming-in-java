package builder.entities.tiles;

import builder.GameState;
//import builder.entities.resources.Cabbage;
import builder.entities.resources.Cabbage;
import builder.inventory.Inventory;
import builder.inventory.items.Bucket;
import builder.inventory.items.Hoe;
import builder.inventory.items.Item;
import builder.ui.SpriteGallery;
import engine.EngineState;
import engine.art.sprites.SpriteGroup;
import engine.game.Entity;

public class Dirt extends Tile {
    private boolean till = false;
    private SpriteGroup sprite = SpriteGallery.field;

    public Dirt(int x, int y) {
        super(x, y, SpriteGallery.field);
        this.till = false;
        updateSprite("default");
    }

    public boolean isTilled() {
        return till;
    }

    public void till() {
        this.till = true;
        this.sprite = SpriteGallery.tilled;
        setArt(SpriteGallery.tilled);
    }

    public void use(EngineState state, GameState game) {
        Item heldItem = game.getInventory().getHolding();
        // 用锄头翻耕
        if (heldItem instanceof Hoe) {
            if (!isTilled()) {
                till();
            }
            return;
        }

        // 用水桶种植卷心菜
        if (heldItem instanceof Bucket && isTilled() && getStackedEntities().isEmpty()) {
            Inventory inventory = game.getInventory();
            if (inventory.getCoins() >= Cabbage.COST) {
                inventory.addCoins(-Cabbage.COST);
                Cabbage cabbage = new Cabbage(getX(), getY());
                placeOn(cabbage);
            }
        }
    }
}
