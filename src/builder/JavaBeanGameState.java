package builder;

import builder.inventory.Inventory;
import builder.player.Player;

public class JavaBeanGameState implements GameState {
    private final Player player;
//    private final Inventory inventory;
//    private final World world;

    public Player getPlayer() {
        return this.player;
    }

    public Inventory getInventory() {
        return null;
    }
    public JavaBeanGameState(Player player) {
        this.player = player;
    }

}
