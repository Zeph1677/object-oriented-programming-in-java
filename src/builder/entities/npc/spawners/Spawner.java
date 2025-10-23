package builder.entities.npc.spawners;

import builder.GameState;
import builder.Tickable;

import engine.EngineState;
import engine.game.HasPosition;
import engine.timing.TickTimer;

/**
 * A spawner is responsible for spawning specific types of {@link builder.entities.npc.Npc}s or
 * {@link builder.entities.npc.enemies.Enemy}s.
 * <p>Implementations must provide timer, position, and tick logic.
 * <p>Precondition: getX()/getY() must return valid world coordinates.
 * <p>Postcondition: tick() may spawn NPCs if conditions are met.
 * <p>Invariant: Timer state must be consistent with spawn logic.
 */
public interface Spawner extends HasPosition, Tickable {
    /** Returns the timer controlling spawn intervals. */
    public TickTimer getTimer();

    /** Advances the spawner state and may spawn NPCs. */
    public void tick(EngineState state, GameState game);

    /** Returns the X coordinate of the spawner. */
    public int getX();

    /** Sets the X coordinate of the spawner. */
    public void setX(int x);

    /** Returns the Y coordinate of the spawner. */
    public int getY();

    /** Sets the Y coordinate of the spawner. */
    public void setY(int y);
}
