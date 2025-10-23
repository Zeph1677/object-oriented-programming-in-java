package builder.entities.npc.spawners;

import builder.GameState;
import builder.entities.npc.Scarecrow;

import engine.EngineState;
import engine.timing.RepeatingTimer;
import engine.timing.TickTimer;

/**
 * Spawner for Scarecrow entities. Handles scarecrow spawning logic and timer management.
 */
public class ScarecrowSpawner implements Spawner {

    private static final int DEFAULT_TIMER_INTERVAL = 300;
    private static final int COIN_COST = 2;
    private final RepeatingTimer timer;
    private int xcoord;
    private int ycoord;

    /**
     * Constructs a ScarecrowSpawner at the given coordinates with default timer interval.
     *
     * @param xcoord X coordinate of the spawner
     * @param ycoord Y coordinate of the spawner
     */
    public ScarecrowSpawner(int xcoord, int ycoord) {
        this.xcoord = xcoord;
        this.ycoord = ycoord;
        this.timer = new RepeatingTimer(DEFAULT_TIMER_INTERVAL);
    }

    @Override
    public TickTimer getTimer() {
        return timer;
    }

    /**
     * Attempts to spawn a Scarecrow if coins are sufficient and key is pressed.
     */
    private void trySpawnScarecrow(GameState game, EngineState state) {
        boolean canAfford = game.getInventory().getCoins() >= COIN_COST;
        boolean spawnKeyPressed = state.getKeys().isDown('c');
        if (canAfford && spawnKeyPressed) {
            game.getInventory().addCoins(-COIN_COST);
            game.getNpcs().addNpc(new Scarecrow(game.getPlayer().getX(), game.getPlayer().getY()));
        }
    }

    @Override
    public void tick(EngineState state, GameState game) {
        timer.tick();
        trySpawnScarecrow(game, state);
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
