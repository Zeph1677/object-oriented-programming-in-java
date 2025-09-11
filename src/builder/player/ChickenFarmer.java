package builder.player;

import builder.inventory.items.Item;
import builder.ui.SpriteGallery;

import engine.EngineState;
import engine.art.sprites.Sprite;
import engine.art.sprites.SpriteGroup;
import engine.game.Direction;
import engine.game.Entity;
import engine.timing.*;

import java.util.Optional;

/**
 * Brutus is a character that runs randomly around the world. He is useful for testing that the game
 * can be run. Brutus is rendered using the {@link builder.ui.SpriteGallery#brutus} sprites.
 *
 * <p>Every 100 ticks, Brutus will pick a new direction to move in randomly and continue moving in
 * that direction until the next change of direction.
 */
public class ChickenFarmer extends Entity implements Player {
    private final int damage = 2;
    private final SpriteGroup art = SpriteGallery.chickenFarmer;

    private final Animation leftWalking =
            new Animation(
                    AnimationDuration.SLOW,
                    new Sprite[] {
                            art.getSprite("left"), art.getSprite("left1"), art.getSprite("left2")
                    });
    private final Animation rightWalking =
            new Animation(
                    AnimationDuration.SLOW,
                    new Sprite[] {
                            art.getSprite("right"), art.getSprite("right1"), art.getSprite("right2")
                    });
    private final Animation downWalking =
            new Animation(
                    AnimationDuration.SLOW,
                    new Sprite[] {
                            art.getSprite("down"), art.getSprite("down1"), art.getSprite("down2")
                    });

    /**
     * Construct a new Brutus at the given x, y position.
     *
     * @requires x >= 0, x is less than the window width
     * @requires y >= 0, y is less than the window height
     * @param x The x-axis (horizontal) coordinate.
     * @param y The y-axis (vertical) coordinate.
     */
    public ChickenFarmer(int x, int y) {
        super(x, y);
    }

    public void move(Direction direction, int amount) {
        if (direction == Direction.NORTH) {
            setSprite(art.getSprite("up"));
            setY(getY() - amount);
        } else if (direction == Direction.SOUTH) {
            setSprite(downWalking);
            setY(getY() + amount);
        } else if (direction == Direction.EAST) {
            setSprite(rightWalking);
            setX(getX() + amount);
        } else if (direction == Direction.WEST) {
            setSprite(leftWalking);
            setX(getX() - amount);
        }
    }

    @Override
    public void tick(EngineState state) {
        //System.out.println("tick 1");
        setSprite(art.getSprite("down")); // default sprite
        // always progress animation
        leftWalking.tick(state);
        rightWalking.tick(state);
        downWalking.tick(state);
    }

    public int getDamage() {
        return damage;
    }

    public void use(Item item) {
        if (item == null) {
            return;
        }
        Optional<Animation> animation = item.useAnimation();
        if (animation.isPresent()) {
            Animation use_animation = animation.get();
            setSprite(use_animation);
            use_animation.tick(null);
        }
    }
}
