package builder;

import builder.inventory.Inventory;
import builder.player.Player;
import builder.world.World;

/**
 * Implementation of GameState using JavaBeans-style getters for player, inventory, and world.
 */
public class JavaBeanGameState implements GameState {
    private final Player player;
    private final Inventory inventory;
    private final World world;

    /**
     * Constructs a JavaBeanGameState with the given world, player, and inventory.
     * @param world the world
     * @param player the player
     * @param inventory the inventory
     */
    public JavaBeanGameState(World world, Player player, Inventory inventory) {
        this.player = player;
        this.world = world;
        this.inventory = inventory;
    }

    /**
     * Returns the current player.
     * @return the player
     */
    public Player getPlayer() {
        return this.player;
    }

    /**
     * Returns the current inventory.
     * @return the inventory
     */
    public Inventory getInventory() {
        return this.inventory;
    }

    /**
     * Returns the current world.
     * @return the world
     */
    public World getWorld() {
        return this.world;
    }
}
