package builder.player;

import builder.entities.Entity;
import builder.world.Direction;
import builder.inventory.Item;
import builder.world.EngineState;

public class ChickenFarmer extends Entity implements Player {
    private int x, y;
    private static final int DAMAGE = 2;

    public ChickenFarmer(int x, int y) {
        this.x = x;
        this.y = y;
    }

    @Override
    public int getX() { return x; }
    //test comment

    @Override
    public int getY() { return y; }

    @Override
    public int getDamage() { return DAMAGE; }
}
