package builder.world;

import engine.game.ImmutablePosition;

/**
 * Represents the details of a player, including immutable position and starting resources.
 * Extends {@link engine.game.ImmutablePosition} to provide position information.
 */
public interface PlayerDetails extends ImmutablePosition {
    /**
     * Gets the starting amount of food for the player.
     * @return the starting food value
     */
    int getStartingFood();

    /**
     * Gets the starting amount of coins for the player.
     * @return the starting coins value
     */
    int getStartingCoins();
}
