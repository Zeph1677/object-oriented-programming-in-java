package builder.entities;

import builder.GameState;
import engine.EngineState;

/**
 * Interface for entities that can be interacted with in the game.
 */
public interface Interactable {
    /**
     * Defines the interaction behavior for the entity.
     * @param state the engine state
     * @param game the game state
     */
    void interact(EngineState state, GameState game);
}