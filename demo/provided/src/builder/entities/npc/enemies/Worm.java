package builder.entities.npc.enemies;

import builder.GameState;
import builder.entities.resources.Ore;
import builder.ui.SpriteGallery;

import engine.EngineState;
import engine.art.sprites.SpriteGroup;
import engine.game.Entity;

import static builder.ui.SpriteGallery.worm;

/**
 * An entity that is stacked on an {@link builder.entities.tiles.OreVein} and yields coins when
 * mined. The ore initially has 10 coins and can be mined by the player using the jackhammer. The
 * ore is initially rendered as 'default' within {@link SpriteGallery#rock}.
 *
 * @stage3
 */
public abstract class Worm extends Entity {

    private static final SpriteGroup art = worm;

    public Worm(int x, int y) {
        super(x, y);
        this.setSprite(art.getSprite("default"));
    }

    public void tick(EngineState engineState) {

    }

    public void WornSet(int x, int y) {
        Object Worms;
//        placeOn(Worms);
    }
}
