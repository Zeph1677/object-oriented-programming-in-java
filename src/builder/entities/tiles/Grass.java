package builder.entities.tiles;

import builder.GameState;
import builder.inventory.Inventory;
import builder.inventory.items.Hoe;
import builder.inventory.items.Item;
import builder.ui.SpriteGallery;
import engine.EngineState;

/**
 * Represents a grass tile that can be converted to dirt using a hoe.
 */
public class Grass extends Tile {
    /**
     * Constructs a Grass tile at the given coordinates.
     * @param x the x coordinate
     * @param y the y coordinate
     */
    public Grass(int x, int y) {
        super(x, y, SpriteGallery.grass);
        updateSprite("default");
    }

    /**
     * Uses the held item on this grass tile, allowing conversion to dirt.
     * @param state the engine state
     * @param game the game state
     */
    public void use(EngineState state, GameState game) {
        Item heldItem = game.getInventory().getHolding();
        if (heldItem instanceof Hoe) {
            markForRemoval();
            Dirt dirt = new Dirt(getX(), getY());
            game.getWorld().place(dirt);
        }
    }
}
