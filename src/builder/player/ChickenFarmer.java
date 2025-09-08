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

    @Override
    public int getY() { return y; }

    @Override
    public int getDamage() { return DAMAGE; }

    public void move(Direction direction, int amount) {
        // Update x/y and sprite based on direction
    }

    public void tick(EngineState state) {
        // Progress animations and set sprite
    }

    public void use(Item item) {
        // Animate use if item is present
    }
