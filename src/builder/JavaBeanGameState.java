package builder;

import builder.inventory.Inventory;
import builder.player.Player;
import builder.world.World;

public class JavaBeanGameState implements GameState {
    private final Player player;
//    private final Inventory inventory;
    private final World world;

    public JavaBeanGameState(World world, Player player) {
        this.player = player;
        this.world = world;
//        this.inventory = inventory;
    }

    public Player getPlayer() {
        return this.player;
    }

    public Inventory getInventory() {
//        return this.inventory;
        return null;
    }
    public World getWorld(){
        return this.world;
    }

}
