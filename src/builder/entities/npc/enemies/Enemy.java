package builder.entities.npc.enemies;

import builder.GameState;
import builder.entities.npc.Npc;
import engine.EngineState;
import engine.game.HasPosition;

/**
 * Base class for all enemy entities in the game.
 * Provides common functionality for tracking targets, calculating directions,
 * and managing attack/return-to-spawn behavior.
 */
public abstract class Enemy extends Npc {
    
    /** The horizontal spawn position of this enemy. */
    protected final int spawnX;
    
    /** The vertical spawn position of this enemy. */
    protected final int spawnY;
    
    /**
     * Constructs a new enemy at the specified position.
     * 
     * @param x the initial horizontal position
     * @param y the initial vertical position
     */
    public Enemy(int x, int y) {
        super(x, y);
        this.spawnX = x;
        this.spawnY = y;
    }

    /**
     * Returns the horizontal spawn position of this enemy.
     * 
     * @return the spawn X coordinate
     */
    public int getSpawnX() {
        return spawnX;
    }

    /**
     * Returns the vertical spawn position of this enemy.
     * 
     * @return the spawn Y coordinate
     */
    public int getSpawnY() {
        return spawnY;
    }

    /**
     * Calculates the direction in degrees from this enemy to a target position.
     * 
     * @param target the target position to calculate direction towards
     * @return the direction in degrees
     */
    protected int calculateDirectionTo(HasPosition target) {
        double deltaX = target.getX() - this.getX();
        double deltaY = target.getY() - this.getY();
        return (int) Math.toDegrees(Math.atan2(deltaY, deltaX));
    }

    /**
     * Calculates the direction in degrees from this enemy to specific coordinates.
     * 
     * @param targetX the target X coordinate
     * @param targetY the target Y coordinate
     * @return the direction in degrees
     */
    protected int calculateDirectionTo(int targetX, int targetY) {
        double deltaX = targetX - this.getX();
        double deltaY = targetY - this.getY();
        return (int) Math.toDegrees(Math.atan2(deltaY, deltaX));
    }

    @Override
    public void tick(EngineState state, GameState game) {
        super.tick(state, game);
    }

    @Override
    public void interact(EngineState state, GameState game) {}
}
