package builder.world;

import engine.game.HasPosition;

/**
 * Represents the details of a spawner, including its position and spawn duration.
 * Extends {@link engine.game.HasPosition} to provide position information.
 */
public interface SpawnerDetails extends HasPosition {
    /**
     * Gets the X coordinate of the spawner.
     * @return the X coordinate
     */
    int getX();

    /**
     * Gets the Y coordinate of the spawner.
     * @return the Y coordinate
     */
    int getY();

    /**
     * Sets the X coordinate of the spawner.
     * @param x the X coordinate to set
     */
    void setX(int x);

    /**
     * Sets the Y coordinate of the spawner.
     * @param y the Y coordinate to set
     */
    void setY(int y);

    /**
     * Gets the spawn duration for the spawner.
     * @return the spawn duration
     */
    int getDuration();
}
