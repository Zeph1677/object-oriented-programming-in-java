package builder.entities.resources;

import builder.GameState;
import builder.entities.Interactable;
import builder.ui.SpriteGallery;
import engine.EngineState;
import engine.game.Entity;
import java.util.List;

/**
 * Represents a cabbage resource entity that can grow and be interacted with.
 */
public class Cabbage extends Entity implements Interactable {
    private int status = 0;
    private int ticksPerStage = 0;
    public static final int COST = 2;
    private final List<String> growthState = List.of(
            "default", "budding", "growing", "grown", "collectable");

    /**
     * Constructs a Cabbage entity at the given coordinates.
     * @param x the x coordinate
     * @param y the y coordinate
     */
    public Cabbage(int x, int y) {
        super(x, y);
        setSprite(SpriteGallery.cabbage.getSprite("default"));
    }

    @Override
    public void tick(EngineState state) {
        String currentSprite = this.growthState.get(status);
        if (!currentSprite.equals("collectable")) {
            this.ticksPerStage++;
            if (this.ticksPerStage >= 100 && this.status < growthState.size() - 1) {
                this.ticksPerStage = 0;
                this.status++;
            }
            setSprite(SpriteGallery.cabbage.getSprite(growthState.get(status)));
        }
    }

    @Override
    public void interact(EngineState state, GameState game) {
        if (status == growthState.size() - 1) {
            game.getInventory().addFood(COST);
            game.getInventory().addCoins(3);
            this.markForRemoval();
        }
    }
}
