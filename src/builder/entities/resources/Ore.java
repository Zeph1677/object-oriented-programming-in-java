package builder.entities.resources;

import builder.GameState;
import builder.entities.Usable;
import builder.inventory.items.Item;
import builder.inventory.items.Jackhammer;
import builder.player.Player;
import builder.ui.SpriteGallery;
import engine.EngineState;
import engine.art.sprites.SpriteGroup;
import engine.game.Entity;

/**
 * Represents an ore resource entity that can be mined and used by the player.
 */
public class Ore extends Entity implements Usable {
    private SpriteGroup sprite = SpriteGallery.rock;
    private int original = 10;
    private int value;
    private double percentage;

    /**
     * Constructs an Ore entity at the given coordinates.
     * @param x the x coordinate
     * @param y the y coordinate
     */
    public Ore(int x, int y) {
        super(x, y);
        this.value = this.original;
        setSprite(sprite.getSprite("default"));
    }

    @Override
    public void tick(EngineState state) {
        this.percentage = this.value / this.original * 100;
        if (this.percentage > 90) {
            setSprite(sprite.getSprite("default"));
        } else if (this.percentage > 10) {
            setSprite(sprite.getSprite("damaged"));
        } else {
            setSprite(sprite.getSprite("depleted"));
        }
    }

    @Override
    public void use(EngineState state, GameState game) {
        Player player = game.getPlayer();

        Item heldItem = game.getInventory().getHolding();
        if (!(heldItem instanceof Jackhammer)) {
            return;
        }

        int tick = state.currentTick();
        if (tick % 5 != 0) {
            return;
        }

        int damage = player.getDamage();
        int harvested = Math.min(damage, this.value);

        this.value -= harvested;
        game.getInventory().addCoins(harvested);
        if (this.value <= 0) {
            this.markForRemoval();
        }
    }
}