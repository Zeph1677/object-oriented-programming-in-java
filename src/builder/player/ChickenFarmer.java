package builder.player;

import engine.EngineState;
import engine.game.Entity;

public class ChickenFarmer extends Entity implements Player {
    private static final int DAMAGE = 2;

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
    public void tick(EngineState engineState) {
        // Stage 1: No additional logic required
    }
}