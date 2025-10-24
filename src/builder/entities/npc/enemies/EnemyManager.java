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

    private final ArrayList<Spawner> spawners = new ArrayList<>();
    private final ArrayList<Enemy> birds = new ArrayList<>();
    private int spawnX;
    private int spawnY;

    /**
     * Constructs an EnemyManager to coordinate enemy spawners and active enemies.
     *
     * @param dimensions the dimensions of the game world
     */
    public EnemyManager(Dimensions dimensions) {}

    /**
     * Removes enemies marked for removal from the birds list.
     * Iterates from the end to avoid index shifting.
     */
    public void cleanup() {
        for (int i = this.birds.size() - 1; i >= 0; i -= 1) {
            if (this.birds.get(i).isMarkedForRemoval()) {
                this.birds.remove(i);
            }
        }
    }

    /**
     * Adds a spawner to the manager.
     *
     * @param spawner the spawner to add
     */
    public void add(Spawner spawner) {
        this.spawners.add(spawner);
    }

    /**
     * Gets the list of spawners.
     *
     * @return the list of spawners.
     */
    public ArrayList<Spawner> getSpawners() {
        return spawners;
    }

    /**
     * Gets the list of birds.
     *
     * @return the list of birds.
     */
    public ArrayList<Enemy> getBirds() {
        return birds;
    }

    /**
     * Gets the spawn X coordinate.
     *
     * @return the spawn X coordinate.
     */
    public int getSpawnX() {
        return spawnX;
    }

    /**
     * Sets the spawn X coordinate.
     *
     * @param spawnX the spawn X coordinate to set.
     */
    public void setSpawnX(int spawnX) {
        this.spawnX = spawnX;
    }

    /**
     * Gets the spawn Y coordinate.
     *
     * @return the spawn Y coordinate.
     */
    public int getSpawnY() {
        return spawnY;
    }

    /**
     * Sets the spawn Y coordinate.
     *
     * @param spawnY the spawn Y coordinate to set.
     */
    public void setSpawnY(int spawnY) {
        this.spawnY = spawnY;
    }

    /**
     * REF: ChatGPT generate this Javadoc
     * Creates a new Magpie and adds it to the list of birds.
     *
     * @param player the player associated with the Magpie.
     * @return the created Magpie.
     */
    public Magpie mkM(Player player) {
        final Magpie magpie = new Magpie(this.spawnX, this.spawnY, player);
        this.birds.add(magpie);
        return magpie;
    }

    /**
     * REF: ChatGPT generate this Javadoc
     * REF: Copilot help me write this method
     * Creates a new Pigeon and adds it to the list of birds.
     *
     * @param hasPosition the position associated with the Pigeon.
     * @return the created Pigeon.
     */
    public Pigeon mkP(HasPosition hasPosition) {
        final Pigeon pigeon = new Pigeon(this.spawnX, this.spawnY, hasPosition);
        this.birds.add(pigeon);
        return pigeon;
    }

    /**
     * REF: ChatGPT generate this Javadoc
     * REF: Copilot help me write this method
     * Creates a new Eagle.
     *
     * @param player the player associated with the Eagle.
     * @return the created Eagle.
     */
    public Eagle mkE(Player player) {
        return new Eagle(this.spawnX, this.spawnY, player);
    }

    /**
     * Gets all Magpies from the list of birds.
     *
     * @return a list of all Magpies.
     */
    public ArrayList<Magpie> getMagpies() {
        final ArrayList<Magpie> magpies = new ArrayList<>();
        for (Enemy bird : birds) {
            if (bird instanceof Magpie temp) {
                magpies.add(temp);
            }
        }
        return magpies;
    }

    /**
     * Gets all enemies from the list of birds.
     *
     * @return a list of all enemies.
     */
    public ArrayList<Enemy> getAllEnemies() {
        return this.birds;
    }

    /**
     * Returns the number of active enemies managed by this EnemyManager.
     *
     */

    @Override
    public void tick(EngineState state, GameState game) {
        this.cleanup();
        for (Spawner spawner : this.spawners) {
            spawner.tick(state, game);
        }
        for (Enemy bird : birds) {
            // All enemies implement a suitable tick; no need for instanceof branching.
            bird.tick(state, game);
        }
    }

    /**
     * Handles interactions for all active enemies managed by this EnemyManager.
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
        for (Enemy bird : birds) {
            if (bird instanceof Interactable interactable) {
                interactable.interact(state, game);
            }
        }
    }

    /**
     * Renders all active enemies managed by this EnemyManager.
     *
     * @return a list of renderable enemies
     */
    @Override
    public List<Renderable> render() {
        return new ArrayList<>(this.birds);
    }
}
