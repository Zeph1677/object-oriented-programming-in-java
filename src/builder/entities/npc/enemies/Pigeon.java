package builder.entities.npc.enemies;

import builder.GameState;
import builder.entities.npc.Expirable;
import builder.entities.resources.Cabbage;
import builder.entities.tiles.Tile;
import builder.ui.SpriteGallery;

import engine.EngineState;
import engine.art.sprites.SpriteGroup;
import engine.game.Entity;
import engine.game.HasPosition;
import engine.timing.FixedTimer;

import java.util.List;

/**
 * Represents a pigeon enemy that targets cabbages and returns to its spawn point after attacking.
 * The pigeon tracks cabbages, removes them upon contact, and transitions between attacking and returning states.
 */
public class Pigeon extends Enemy implements Expirable {

    private static final SpriteGroup art = SpriteGallery.pigeon;
    private FixedTimer lifespan = new FixedTimer(3000);
    private HasPosition trackedTarget;
    /**
     * True if the pigeon is in attacking state, false otherwise.
     */
    private Boolean attacking = true;
    private int spawnX = 0;
    private int spawnY = 0;

    /**
     * Constructs a new pigeon at the specified spawn position, tracking the given target.
     * @param x the horizontal spawn position
     * @param y the vertical spawn position
     * @param trackedTarget the entity to track and attack
     */
    public Pigeon(int x, int y, HasPosition trackedTarget) {
        super(x, y);
        this.spawnX = x;
        this.spawnY = y;
        this.trackedTarget = trackedTarget;
        this.setSprite(art.getSprite("default"));
        this.setSpeed(1);
    }

    /**
     * Returns true if the pigeon is in attacking state.
     * @return true if attacking, false otherwise
     */
    public boolean isAttacking() {
        return Boolean.TRUE.equals(attacking);
    }

    /**
     * Sets the attacking state of the pigeon.
     * @param attacking true if the pigeon should attack, false otherwise
     */
    public void setAttacking(boolean attacking) {
        this.attacking = attacking;
    }

    @Override
    public FixedTimer getLifespan() {
        return lifespan;
    }

    @Override
    public void setLifespan(FixedTimer timer) {
        this.lifespan = timer;
    }

    @Override
    public void tick(EngineState engine, GameState game) {
        super.tick(engine, game);
        // 1. 处理非攻击状态，返回出生点
        if (!this.attacking) {
            returnToSpawn(engine);
        }

        this.move();

        // 2. 处理无目标时，前往屏幕中心
        if (this.attacking && this.trackedTarget == null) {
            moveToCenter(engine);
        }

        // 3. 处理有目标时，追踪目标
        if (this.attacking && this.trackedTarget != null) {
            trackTarget();
        }

        // 4. 寿命处理
        this.lifespan.tick();
        if (this.lifespan.isFinished()) {
            this.markForRemoval();
        }

        // 5. 寻找最近的Cabbage
        Tile closestCabbageTile = findClosestCabbageTile(game);
        if (closestCabbageTile != null) {
            this.trackedTarget = closestCabbageTile;
            // 如果靠近Cabbage则移除Cabbage并切换状态
            if (this.attacking && this.distanceFrom(this.trackedTarget)
                    < engine.getDimensions().tileSize()) {
                for (Entity entity : closestCabbageTile.getStackedEntities()) {
                    if (entity instanceof Cabbage cabbage) {
                        cabbage.markForRemoval();
                        this.attacking = false;
                    }
                }
            }
        } else {
            // 没有Cabbage可攻击
            this.attacking = false;
        }
    }

    // 辅助方法：返回出生点
    private void returnToSpawn(EngineState engine) {
        double deltaX = (this.spawnX - this.getX());
        double deltaY = (this.spawnY - this.getY());
        this.setDirection((int) Math.toDegrees(Math.atan2(deltaY, deltaX)));
        if (this.distanceFrom(this.spawnX, this.spawnY) < engine.getDimensions().tileSize()) {
            this.markForRemoval();
        }
        if (this.spawnY < this.getY()) {
            this.setSprite(art.getSprite("up"));
        } else {
            this.setSprite(art.getSprite("down"));
        }
    }

    // 辅助方法：前往屏幕中心
    private void moveToCenter(EngineState engine) {
        double centerX = (double) engine.getDimensions().windowSize() / 2;
        double centerY = (double) engine.getDimensions().windowSize() / 2;
        double deltaX = centerX - this.getX();
        double deltaY = centerY - this.getY();
        this.setDirection((int) Math.toDegrees(Math.atan2(deltaY, deltaX)));
        if (centerY > this.getY()) {
            this.setSprite(art.getSprite("down"));
        } else {
            this.setSprite(art.getSprite("up"));
        }
    }

    // 辅助方法：追踪目标
    private void trackTarget() {
        double deltaX = this.trackedTarget.getX() - this.getX();
        double deltaY = this.trackedTarget.getY() - this.getY();
        this.setDirection((int) Math.toDegrees(Math.atan2(deltaY, deltaX)));
    }

    // 辅助方法：寻找最近的Cabbage所在Tile
    private Tile findClosestCabbageTile(GameState game) {
        List<Tile> tiles = game.getWorld().tileSelector(
                tile -> tile.getStackedEntities().stream().anyMatch(e -> e instanceof Cabbage)
        );
        if (tiles.isEmpty()) {
            return null;
        }
        Tile closest = tiles.getFirst();
        int minDistance = this.distanceFrom(closest);
        for (Tile tile : tiles) {
            int dist = this.distanceFrom(tile);
            if (dist < minDistance) {
                closest = tile;
                minDistance = dist;
            }
        }
        return closest;
    }
}
