package builder.entities.npc.enemies;

import builder.GameState;
import builder.Tickable;
import builder.entities.Interactable;
import builder.entities.npc.spawners.Spawner;
import builder.player.Player;
import builder.ui.RenderableGroup;

import engine.EngineState;
import engine.game.HasPosition;
import engine.renderer.Dimensions;
import engine.renderer.Renderable;

import java.util.ArrayList;
import java.util.List;

/**
 * Coordinates enemy spawners and active enemy entities.
 */
public class EnemyManager implements Tickable, Interactable, RenderableGroup {

    public final ArrayList<Spawner> spawners = new ArrayList<>();
    public final ArrayList<Enemy> Birds = new ArrayList<>();
    public int spawnX;
    public int spawnY;

    public EnemyManager(Dimensions dimensions) {}

    /**
     * Remove enemies marked for removal. Iterates from the end to avoid index shifting.
     */
    public void cleanup() {
        for (int i = this.Birds.size() - 1; i >= 0; i -= 1) {
            if (this.Birds.get(i).isMarkedForRemoval()) {
                this.Birds.remove(i);
            }
        }
    }

    /**
     * @param spawner
     */
    public void add(Spawner spawner) {
        this.spawners.add(spawner);
    }

    public Magpie mkM(Player player) {
        final Magpie magpie = new Magpie(this.spawnX, this.spawnY, player);
        this.Birds.add(magpie);
        return magpie;
    }

    public Pigeon mkP(HasPosition hasPosition) {
        final Pigeon pigeon = new Pigeon(this.spawnX, this.spawnY, hasPosition);
        this.Birds.add(pigeon);
        return pigeon;
    }

    public Eagle mkE(Player player) {
        final Eagle eagle = new Eagle(this.spawnX, this.spawnY, player);
        return eagle;
    }

    @Override
    public void tick(EngineState state, GameState game) {
        this.cleanup();
        for (Spawner spawner : this.spawners) {
            spawner.tick(state, game);
        }
        for (Enemy bird : Birds) {
            // All enemies implement a suitable tick; no need for instanceof branching.
            bird.tick(state, game);
        }
    }

    /**
     * Get all {@link Magpie}s positions from the enemy manager.
     *
     * @return all {@link Magpie}s positions from the enemy manager.
     */
    public ArrayList<Magpie> getMagpies() {
        final ArrayList<Magpie> magpies = new ArrayList<Magpie>();
        for (Enemy bird : Birds) {
            if (bird instanceof Magpie temp) {
                magpies.add(temp);
            }
        }
        return magpies;
    }

    public ArrayList<Enemy> getALl() {
        return this.Birds;
    }

    /**
     * Preferred accessor with corrected casing; retained alongside getALl for backward
     * compatibility.
     */
    public ArrayList<Enemy> getAll() {
        return this.Birds;
    }

    /**
     * @param state The state of the engine, including the mouse, keyboard information and
     *     dimension. Useful for processing keyboard presses or mouse movement.
     * @param game The state of the game, including the player and world. Can be used to query or
     *     update the game state.
     */
    @Override
    public void interact(EngineState state, GameState game) {
        for (Spawner spawner : this.spawners) {
            if (spawner instanceof Interactable interactable) {
                interactable.interact(state, game);
            }
        }
        for (Enemy bird : Birds) {
            if (bird instanceof Interactable interactable) {
                interactable.interact(state, game);
            }
        }
    }

    @Override
    public List<Renderable> render() {
        return new ArrayList<>(this.Birds);
    }
}
