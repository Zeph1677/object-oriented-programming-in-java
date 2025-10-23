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
    private int xCoord;
    private int yCoord;

    /**
     * Constructs a BeeHiveSpawner at the given coordinates with a specified timer interval.
     * @param xCoord X coordinate of the spawner
     * @param yCoord Y coordinate of the spawner
     * @param duration Timer interval for spawning
     */
    public BeeHiveSpawner(int xCoord, int yCoord, int duration) {
        this.xCoord = xCoord;
        this.yCoord = yCoord;
        this.timer = new RepeatingTimer(duration > 0 ? duration : DEFAULT_TIMER_INTERVAL);
    }

    @Override
    public TickTimer getTimer() {
        return timer;
    }

    /**
     * Checks if the specified position is a grass tile.
     */
    private boolean isGrassTile(int x, int y, GameState game, EngineState state) {
        return game.getWorld().tilesAtPosition(x, y, state.getDimensions())
                .stream()
                .anyMatch(tile -> tile instanceof builder.entities.tiles.Grass);
    }

    /**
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
            game.getNpcs().npcs.add(new BeeHive(playerX, playerY));
        }
    }

    @Override
    public void tick(EngineState state, GameState game) {
        timer.tick();
        trySpawnBeeHive(game, state);
    }

    @Override
    public int getX() {
        return xCoord;
    }

    @Override
    public void setX(int xCoord) {
        this.xCoord = xCoord;
    }

    @Override
    public int getY() {
        return yCoord;
    }

    @Override
    public void setY(int yCoord) {
        this.yCoord = yCoord;
    }
}
