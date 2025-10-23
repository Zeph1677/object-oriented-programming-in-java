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
     * @param speed movement speed (must be non-negative)
     * @throws IllegalArgumentException if speed is negative
     */
    public void setSpeed(double speed) {
        if (speed < 0) throw new IllegalArgumentException("Speed must be non-negative");
        this.speed = speed;
    }

    /**
     * Get current direction in degrees.
     */
    public int getDirection() {
        return this.direction;
    }

    /**
     * Set current direction in degrees (0-359). Values outside this range are clamped.
     * @param direction direction in degrees
     */
    public void setDirection(int direction) {
        this.direction = ((direction % 360) + 360) % 360;
    }

    /**
     * Adjust the X and Y of {@link Npc} based on direction and speed.
     * Protected for subclass extension.
     */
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
     * Return how far away this npc is from the given position.
     * Protected for subclass/package use.
     */
    protected int distanceFrom(HasPosition position) {
        int deltaX = position.getX() - this.getX();
        int deltaY = position.getY() - this.getY();
        return (int) Math.sqrt(deltaX * deltaX + deltaY * deltaY);
    }

    /**
     * Return how far away this npc is from the given coordinates.
     * Protected for subclass/package use.
     */
    protected int distanceFrom(int xCoordinate, int yCoordinate) {
        int deltaX = xCoordinate - this.getX();
        int deltaY = yCoordinate - this.getY();
        return (int) Math.sqrt(deltaX * deltaX + deltaY * deltaY);
    }
}
