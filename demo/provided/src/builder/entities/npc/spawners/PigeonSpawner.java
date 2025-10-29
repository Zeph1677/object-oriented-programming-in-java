package builder.entities.npc.spawners;

import builder.GameState;
import builder.entities.resources.Cabbage;
import builder.entities.tiles.Tile;
import engine.EngineState;
import engine.game.Entity;
import engine.game.HasPosition;
import engine.timing.RepeatingTimer;
import engine.timing.TickTimer;

import java.util.List;

/**
 * Spawner for Pigeon entities. Handles pigeon spawning logic and timer management.
 */
public class PigeonSpawner implements Spawner {

    private static final int DEFAULT_TIMER_INTERVAL = 100;
    private final RepeatingTimer timer;
    private int xcoord;
    private int ycoord;

    /**
     * Constructs a PigeonSpawner at the given coordinates with a specified timer interval.
     *
     * @param xcoord  X coordinate of the spawner
     * @param ycoord  Y Coordinate of the spawner
     * @param duration Timer interval for spawning
     */
    public PigeonSpawner(int xcoord, int ycoord, int duration) {
        this.xcoord = xcoord;
        this.ycoord = ycoord;
        this.timer = new RepeatingTimer(duration > 0 ? duration : DEFAULT_TIMER_INTERVAL);
    }

    @Override
    public TickTimer getTimer() {
        return timer;
    }

    /**
     * Finds the closest tile containing a Cabbage entity.
     *
     * @param game The current game state
     * @return The closest tile with a Cabbage, or null if none found
     */
    private Tile findClosestCabbageTile(GameState game) {
        List<Tile> tiles = game.getWorld().tileSelector(
                tile -> tile.getStackedEntities().stream().anyMatch(e -> e instanceof Cabbage)
        );
        Tile closest = null;
        int minDistance = Integer.MAX_VALUE;
        for (Tile tile : tiles) {
            int dist = distanceFrom(tile);
            if (dist < minDistance) {
                minDistance = dist;
                closest = tile;
            }
        }
        return closest;
    }

    /**
     * Attempts to spawn a Pigeon if timer is finished and a cabbage exists.
     */
    private void trySpawnPigeon(GameState game) {
        Tile closest = findClosestCabbageTile(game);
        if (closest != null && timer.isFinished()) {
            game.getEnemies().setSpawnX(this.xcoord);
            game.getEnemies().setSpawnY(this.ycoord);
            game.getEnemies().getBirds().add(game.getEnemies().mkP(closest));
        }
    }

    @Override
    public void tick(EngineState state, GameState game) {
        timer.tick();
        trySpawnPigeon(game);
    }

    /**
     * Return how far away this npc is from the given position
     *
     * @param position the position we are measuring to from this npcs position
     * @return integer representation for how far apart they are
     */
    public int distanceFrom(HasPosition position) {
        int deltaX = position.getX() - getX();
        int deltaY = position.getY() - getY();
        return (int) Math.sqrt(deltaX * deltaX + deltaY * deltaY);
    }

    @Override
    public int getX() {
        return xcoord;
    }

    @Override
    public void setX(int xcoord) {
        this.xcoord = xcoord;
    }

    @Override
    public int getY() {
        return ycoord;
    }

    @Override
    public void setY(int ycoord) {
        this.ycoord = ycoord;
    }
}
