package builder.player;

/**
 * Interface for player entities in the game.
 */
public interface Player {
    /**
     * Gets the x coordinate of the player.
     * @return the x coordinate
     */
    int getX();

    /**
     * Gets the y coordinate of the player.
     * @return the y coordinate
     */
    int getY();

    /**
     * Gets the damage value dealt by the player.
     * @return the damage value
     */
    int getDamage();
}
