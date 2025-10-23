package builder.entities.npc.spawners;

import builder.GameState;
import builder.entities.npc.BeeHive;

import engine.EngineState;
import engine.timing.RepeatingTimer;
import engine.timing.TickTimer;

public class BeeHiveSpawner implements Spawner {

    RepeatingTimer timer;
    private int x = 0;
    private int y = 0;

    public BeeHiveSpawner(int x, int y, int duration) {
        this.x = x;
        this.y = y;
        this.timer = new RepeatingTimer(300);
    }

    @Override
    public TickTimer getTimer() {
        return this.timer;
    }

    /** 判断指定坐标是否为草地Tile */
    private boolean isGrassTile(int x, int y, GameState game, EngineState state) {
        var tiles = game.getWorld().tilesAtPosition(x, y, state.getDimensions());
        return tiles.stream().anyMatch(tile -> tile instanceof builder.entities.tiles.Grass);
    }

    @Override
    public void tick(EngineState state, GameState game) {
        timer.tick();
        final boolean canAfford =
                game.getInventory().getFood() >= 3 && game.getInventory().getCoins() >= 3;
        int playerX = game.getPlayer().getX();
        int playerY = game.getPlayer().getY();
        if (canAfford && state.getKeys().isDown('h') && isGrassTile(playerX, playerY, game, state)) {
            game.getInventory().addFood(-3);
            game.getInventory().addCoins(-3);
            game.getNpcs().npcs.add(new BeeHive(playerX, playerY));
        }
        // 只有在草地上且资源充足时才生成蜂巢
    }

    @Override
    public int getX() {
        return this.x;
    }

    @Override
    public void setX(int x) {
        this.x = x;
    }

    @Override
    public int getY() {
        return this.y;
    }

    @Override
    public void setY(int y) {
        this.y = y;
    }
}
