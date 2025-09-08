package builder.player;

import engine.EngineState;

public class ChickenFarmer implements Player {
    private int x, y;
    private static final int DAMAGE = 2;

    public ChickenFarmer(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public void tick(EngineState state) {

    }

    @Override
    public int getDamage() { return DAMAGE; }
}
