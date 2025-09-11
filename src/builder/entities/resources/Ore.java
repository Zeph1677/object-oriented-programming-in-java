package builder.entities.resources;

import builder.GameState;
import builder.entities.Usable;
import builder.inventory.Inventory;
import builder.inventory.items.Item;
import builder.inventory.items.Jackhammer;
import builder.player.Player;
import builder.ui.SpriteGallery;
import engine.EngineState;
import engine.art.sprites.SpriteGroup;
import engine.game.Entity;

public class Ore extends Entity implements Usable {
    private SpriteGroup sprite = SpriteGallery.rock;
    private int original = 100;
    private int remain = this.original;
    private double percentage;

    public Ore(int x, int y) {
        super(x, y);
        setSprite(sprite.getSprite("default"));
    }

    @Override
    public void tick(EngineState state) {
        this.percentage = this.remain / this.original * 100;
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
        if (! (heldItem instanceof Jackhammer)) {
            return;
        }

        int tick = state.currentTick();
        if (tick % 5 != 0) {
            return;
        }

        int damage = player.getDamage();
        int harvested = Math.min(damage, this.remain);

        this.remain += harvested;
        game.getInventory().addCoins(harvested);

        if (this.remain <= 0) {
            this.markForRemoval();
        }
    }
}
