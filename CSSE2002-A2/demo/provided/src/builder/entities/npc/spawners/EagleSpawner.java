package builder.entities.npc.spawners;

import builder.GameState;
import engine.EngineState;
import engine.timing.RepeatingTimer;
import engine.timing.TickTimer;

/**
 * REF: Copilot provide hints to create EagleSpawner similar to BeeHiveSpawner
 * Spawner for Eagle entities. Handles eagle spawning logic and timer management.
 */
public class EagleSpawner implements Spawner {
    private static final int DEFAULT_TIMER_INTERVAL = 1000;
    private final TickTimer timer;
    private int xcoord;
    private int ycoord;

    /**
     * REF: ChatGPT generate this Javadoc
     * REF: Copied structure from BeeHiveSpawner
     * Constructs an EagleSpawner at the given coordinates with a specified timer interval.
     * @param xcoord X coordinate of the spawner
     * @param ycoord Y coordinate of the spawner
     * @param duration Timer interval for spawning
     */
    public EagleSpawner(int xcoord, int ycoord, int duration) {
        this.xcoord = xcoord;
        this.ycoord = ycoord;
        this.timer = new RepeatingTimer(duration > 0 ? duration : DEFAULT_TIMER_INTERVAL);
    }

    @Override
    public TickTimer getTimer() {
        return timer;
    }

    /**
     * Attempts to spawn an Eagle if timer is finished.
     */
    private void trySpawnEagle(GameState game) {
        game.getEnemies().setSpawnX(this.xcoord);
        game.getEnemies().setSpawnY(this.ycoord);
        game.getEnemies().getBirds().add(game.getEnemies().mkE(game.getPlayer()));
    }

    @Override
    public void tick(EngineState state, GameState game) {
        timer.tick();
        if (timer.isFinished()) {
            trySpawnEagle(game);
        }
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
