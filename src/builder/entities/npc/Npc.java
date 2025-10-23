package builder.entities.npc;

import builder.GameState;
import builder.Tickable;
import builder.entities.Interactable;

import engine.EngineState;
import engine.game.Entity;
import engine.game.HasPosition;

/**
 * Base class for all non-player characters (NPCs).
 *
 * <p>Provides simple directional movement in degrees (0-359), a speed value, and helpers such as
 * distance calculations. Subclasses can override interact/tick to implement behavior but should
 * prefer calling super where appropriate to preserve movement.
 */
public class Npc extends Entity implements Interactable, Tickable, Directable {

    /** Current movement direction in degrees (0 is to the right, increases counter-clockwise). */
    private int direction = 0;
    /** Movement speed in pixels per tick. */
    private double speed = 1;

    public Npc(int x, int y) {
        super(x, y);
    }

    /**
     * Current movement speed in pixels per tick.
     */
    public double getSpeed() {
        return speed;
    }

    /**
     * Set movement speed in pixels per tick.
     */
    public void setSpeed(int speed) {
        this.speed = speed;
    }

    /**
     * Get current direction in degrees.
     */
    public int getDirection() {
        return this.direction;
    }

    /**
     * Set current direction in degrees (0-359). Values are not clamped here to preserve behavior.
     */
    public void setDirection(int direction) {
        this.direction = direction;
    }

    /** Adjust the X and Y of {@link Npc} based on direction and speed. */
    public void move() {
        final int deltaX = (int) Math.round(Math.cos(Math.toRadians(this.direction)) * this.speed);
        final int deltaY = (int) Math.round(Math.sin(Math.toRadians(this.direction)) * this.speed);
        this.setX(this.getX() + deltaX);
        this.setY(this.getY() + deltaY);
    }

    @Override
    public void tick(EngineState state) {
        this.move();
    }

    @Override
    public void tick(EngineState state, GameState game) {
        this.move();
    }

    @Override
    public void interact(EngineState state, GameState game) {}

    /**
     * Return how far away this npc is from the given position
     *
     * @param position the position we are measuring to from this npcs position!
     * @return integer representation for how far apart they are
     */
    public int distanceFrom(HasPosition position) {
        int deltaX = position.getX() - this.getX();
        int deltaY = position.getY() - this.getY();
        return (int) Math.sqrt(deltaX * deltaX + deltaY * deltaY);
    }

    /**
     * Return how far away this npc is from the given position
     *
     * @param xCoordinate - x coordinate
     * @param yCoordinate - y coordinate
     * @return integer representation for how far apart they are
     */
    public int distanceFrom(int xCoordinate, int yCoordinate) {
        int deltaX = xCoordinate - this.getX();
        int deltaY = yCoordinate - this.getY();
        return (int) Math.sqrt(deltaX * deltaX + deltaY * deltaY);
    }
}
