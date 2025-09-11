package builder.entities.resources;

import builder.GameState;
import builder.entities.Interactable;
import builder.ui.SpriteGallery;
import engine.EngineState;
import engine.game.Entity;
import java.util.List;



public class Cabbage extends Entity implements Interactable {
    private int status = 0;
    private int ticks_per_stage = 0;
    public static final int COST = 2;
    private final List<String> growth_state = List.of(
            "default", "budding", "growing", "grown", "collectable");

    public Cabbage(int x, int y) {
        super(x, y);
        setSprite(SpriteGallery.cabbage.getSprite("default"));
    }

    @Override
    public void tick(EngineState state) {
        String current_sprite = this.growth_state.get(status);
        if (!current_sprite.equals("collectable")) {
            this.ticks_per_stage++;
            if (this.ticks_per_stage >= 100 && this.status < growth_state.size() - 1) {
                this.ticks_per_stage = 0;
                this.status++;
            }
            setSprite(SpriteGallery.cabbage.getSprite(growth_state.get(status)));
        }
    }

    @Override
    public void interact(EngineState state, GameState game) {
        if (status == growth_state.size() - 1) {
            game.getInventory().addFood(COST);
            game.getInventory().addCoins(3);
            this.markForRemoval();
        }
    }
}
