package builder.entities.tiles;

import builder.GameState;
import builder.entities.resources.Cabbage;
import builder.inventory.Inventory;
import builder.inventory.items.Bucket;
import builder.inventory.items.Hoe;
import builder.inventory.items.Item;
import builder.ui.SpriteGallery;
import engine.EngineState;
import engine.art.sprites.SpriteGroup;

/**
 * Represents a dirt tile that can be tilled and used for planting crops.
 * REF: Annotated by GitHub Copilot AI to clarify crop planting and tilling logic in a farm simulation context.
 */
public class Dirt extends Tile {
    private boolean till;
    private SpriteGroup sprite = SpriteGallery.field;

    /**
     * Constructs a Dirt tile at the given coordinates.
     * @param x the x coordinate
     * @param y the y coordinate
     */
    public Dirt(int x, int y) {
        super(x, y, SpriteGallery.field);
        this.till = false;
        updateSprite("default");
    }

    /**
     * Checks if the dirt tile is tilled.
     * @return true if tilled, false otherwise
     */
    public boolean isTilled() {
        return till;
    }

    /**
     * Tills the dirt tile, updating its appearance.
     */
    public void till() {
        this.till = true;
        setArt(SpriteGallery.tilled);
        updateSprite("default");
    }

    /**
     * Uses the held item on this dirt tile, allowing tilling or planting.
     * @param state the engine state
     * @param game the game state
     */
    public void use(EngineState state, GameState game) {
        Item heldItem = game.getInventory().getHolding();
        // REF: Hoe usage for tilling annotated by GitHub Copilot AI.
        if (heldItem instanceof Hoe) {
            if (!isTilled()) {
                till();
            }
            return;
        }

        // REF: Bucket usage for planting Cabbage annotated by GitHub Copilot AI.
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
