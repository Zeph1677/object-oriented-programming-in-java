package builder.entities.npc.spawners;

import builder.GameState;
import engine.EngineState;
import engine.timing.RepeatingTimer;
import engine.timing.TickTimer;

/**
 * Spawner for Magpie entities. Handles magpie spawning logic and timer management.
 */
public class MagpieSpawner implements Spawner {
    private static final int DEFAULT_TIMER_INTERVAL = 360;
    private final TickTimer timer;
    private int xcoord;
    private int ycoord;

    /**
     * Constructs a MagpieSpawner at the given coordinates with a specified timer interval.
     * @param xcoord X coordinate of the spawner
     * @param ycoord Y coordinate of the spawner
     * @param duration Timer interval for spawning
     */
    public MagpieSpawner(int xcoord, int ycoord, int duration) {
        this.xcoord = xcoord;
        this.ycoord = ycoord;
        this.timer = new RepeatingTimer(duration > 0 ? duration : DEFAULT_TIMER_INTERVAL);
    }

    @Override
    public TickTimer getTimer() {
        return timer;
    }

    /**
     * REF: ChatGPT implement a method to spawn Magpie.
     * Attempts to spawn a Magpie if timer is finished.
     */
    private void trySpawnMagpie(GameState game) {
        game.getEnemies().setSpawnX(this.xcoord);
        game.getEnemies().setSpawnY(this.ycoord);
        game.getEnemies().getBirds().add(game.getEnemies().mkM(game.getPlayer()));
    }

    @Override
    public void tick(EngineState state, GameState game) {
        timer.tick();
        if (timer.isFinished()) {
            trySpawnMagpie(game);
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
