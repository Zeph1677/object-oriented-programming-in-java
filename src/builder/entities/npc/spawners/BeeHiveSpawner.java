package builder.entities.npc.spawners;

import builder.GameState;
import builder.entities.npc.BeeHive;
import engine.EngineState;
import engine.timing.RepeatingTimer;
import engine.timing.TickTimer;

/**
 * Spawner for BeeHive entities. Handles spawning logic and resource management.
 */
public class BeeHiveSpawner implements Spawner {
    private static final int DEFAULT_TIMER_INTERVAL = 300;
    private static final int FOOD_COST = 3;
    private static final int COIN_COST = 3;

    private final RepeatingTimer timer;
    private int xcoord;
    private int ycoord;

    /**
     * REF: ChatGPT generate this Javadoc
     *
     * Constructs a BeeHiveSpawner at the given coordinates with a specified timer interval.
     * @param xcoord X coordinate of the spawner
     * @param ycoord Y coordinate of the spawner
     * @param duration Timer interval for spawning
     */
    public BeeHiveSpawner(int xcoord, int ycoord, int duration) {
        this.xcoord = xcoord;
        this.ycoord = ycoord;
        this.timer = new RepeatingTimer(duration > 0 ? duration : DEFAULT_TIMER_INTERVAL);
    }

    @Override
    public TickTimer getTimer() {
        return timer;
    }

    /**
     * REF: ChatGPT implement a method to check if a tile is grass.
     * Checks if the specified position is a grass tile.
     */
    private boolean isGrassTile(int x, int y, GameState game, EngineState state) {
        return game.getWorld().tilesAtPosition(x, y, state.getDimensions())
                .stream()
                .anyMatch(tile -> tile instanceof builder.entities.tiles.Grass);
    }

    /**
     * REF: ChatGPT guide me to refactor spawning logic into its own method.
     * Attempts to spawn a BeeHive at the player's position if conditions are met.
     */
    private void trySpawnBeeHive(GameState game, EngineState state) {
        int playerX = game.getPlayer().getX();
        int playerY = game.getPlayer().getY();
        boolean canAfford = game.getInventory().getFood() >= FOOD_COST
                && game.getInventory().getCoins() >= COIN_COST;
        boolean onGrass = isGrassTile(playerX, playerY, game, state);
        boolean spawnKeyPressed = state.getKeys().isDown('h');
        if (canAfford && spawnKeyPressed && onGrass) {
            game.getInventory().addFood(-FOOD_COST);
            game.getInventory().addCoins(-COIN_COST);
            game.getNpcs().addNpc(new BeeHive(playerX, playerY));
        }
    }

    // REF: ChatGPT guide me to implement Spawner interface methods.
    @Override
    public void tick(EngineState state, GameState game) {
        timer.tick();
        trySpawnBeeHive(game, state);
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
