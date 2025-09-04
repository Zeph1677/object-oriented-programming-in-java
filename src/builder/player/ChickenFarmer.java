package builder.player;

import builder.ui.SpriteGallery;
import engine.EngineState;
import engine.art.sprites.Sprite;
import engine.art.sprites.SpriteGroup;
import engine.game.Direction;
import engine.game.Entity;
import engine.timing.*;

import java.util.Random;

public class ChickenFarmer extends Entity implements Player {
    private static final int DAMAGE = 2;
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

    private Direction travelling = Direction.SOUTH;

    public ChickenFarmer(int x, int y) {
        super(x, y);
    }

    @Override
    public int getX() { return super.getX(); }

    @Override
    public int getY() { return super.getY(); }

    @Override
    public int getDamage() { return DAMAGE; }

    @Override
    public void tick(EngineState state) {
        // Stage 1: No additional logic required
        // always progress animation
        setSprite(SpriteGallery.chickenFarmer.getSprite("down"));
        leftWalking.tick(state);
        rightWalking.tick(state);
        downWalking.tick(state);

        // set the sprites appropriately
        switch (travelling) {
            case EAST -> setSprite(rightWalking);
            case WEST -> setSprite(leftWalking);
            case SOUTH -> setSprite(downWalking);
        }

        // move player in direction
//        switch (travelling) {
//            case NORTH -> setY(getY() - 1);
//            case SOUTH -> setY(getY() + 1);
//            case EAST -> setX(getX() + 1);
//            case WEST -> setX(getX() - 1);
//
//        }
    }

    public void move(Direction direction, int amount){

        // move player in direction
        switch (direction) {
            case NORTH -> {
                setY(getY() - 1);
                setSprite(SpriteGallery.chickenFarmer.getSprite("up"));
            }
            case SOUTH -> {
                setY(getY() + 1);
                setSprite(downWalking);
            }
            case EAST -> setX(getX() + 1);
            case WEST -> setX(getX() - 1);
        }
    }
}