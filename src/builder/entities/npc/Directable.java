package builder.entities.npc;

/**
 * An interface for entities that can be directed to move in a specific direction.
 * Provides methods for getting and setting direction, and moving the entity.
 */
public interface Directable {
    /**
     * Gets the current direction of the entity in degrees.
     * @return the current direction in degrees
     */
    int getDirection();

    /**
     * Sets the direction of the entity in degrees.
     * @param direction the direction in degrees
     */
    void setDirection(int direction);

    /**
     * Moves the entity according to its direction and speed.
     */
    void move();
}
