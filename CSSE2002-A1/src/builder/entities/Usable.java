package builder.entities;

import builder.GameState;
import engine.EngineState;

/**
 * Interface for entities that can be used by the player or other entities.
 */
public interface Usable {
    /**
     * Defines the use behavior for the entity.
     * @param state the engine state
     * @param game the game state
     */
    void use(EngineState state, GameState game);
}
