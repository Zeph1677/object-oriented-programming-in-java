package builder.entities.npc.enemies;

import builder.GameState;
import builder.entities.npc.Expirable;
import builder.entities.resources.Cabbage;
import builder.entities.tiles.Tile;
import builder.entities.tiles.Water;
import builder.player.Player;
import builder.ui.SpriteGallery;

import engine.EngineState;
import engine.art.sprites.SpriteGroup;
import engine.game.Entity;
import engine.game.HasPosition;
import engine.timing.FixedTimer;
import engine.timing.RepeatingTimer;

import java.util.List;

/**
 * Magpie attempts to steal a single coin from the player, then flees back to spawn.
 */
public class Magpie extends Enemy implements Expirable {

    private static final SpriteGroup art = SpriteGallery.magpie;
    private FixedTimer lifespan = new FixedTimer(10000);
    private HasPosition trackedTarget;
    private Boolean attacking;
    private int coins = 0;

    private RepeatingTimer directionalUpdateTimer = new RepeatingTimer(30);

    private final int spawnX;
    private final int spawnY;

    /**
     * REF: ChatGPT generate this Javadoc
     * Constructs a Magpie at the specified coordinates, tracking a target.
     *
     * @param x the x coordinate
     * @param y the y coordinate
     * @param trackedTarget the target to track
     */
    public Magpie(int x, int y, HasPosition trackedTarget) {
        super(x, y);
        this.spawnX = x;
        this.spawnY = y;
        this.trackedTarget = trackedTarget;
        this.setSprite(art.getSprite("down"));
        this.attacking = true;
        double deltaX = trackedTarget.getX() - this.getX();
        double deltaY = trackedTarget.getY() - this.getY();
        this.setDirection((int) Math.toDegrees(Math.atan2(deltaY, deltaX)));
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

        this.lifespan.tick();
        if (this.lifespan.isFinished()) {
            this.markForRemoval();
            return;
        }

        Tile closestWaterTile = findClosestWaterTile(game);
        if (closestWaterTile != null) {
            this.trackedTarget = closestWaterTile;
        } else {
            this.attacking = false;
        }

        if (attacking) {
            performAttackPhase(game);
        } else {
            performReturnPhase();
//            performStay();
        }

        this.move();
        this.directionalUpdateTimer.tick();
//        handlePlayerCollision(engine, game);
//        handleReturnToSpawn(engine);
//        handlePrematureRemoval(game);
    }

    private Tile findClosestWaterTile(GameState game) {
        List<Tile> tiles = game.getWorld().tileSelector(
                tile -> tile.getStackedEntities().stream().anyMatch(e -> e instanceof Water)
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

    private void performStay() {
        setDirectionTo(trackedTarget.getX(), trackedTarget.getY());
        this.setSprite(art.getSprite("default"));
    }

    /**
     * Handles the attack phase: tracks target and updates sprite.
     */
    private void performAttackPhase(GameState game) {
        setDirectionTo(trackedTarget.getX(), trackedTarget.getY());
        updateSpriteDirection(trackedTarget.getY() > this.getY());
    }

    /**
     * Handles the return phase: heads to spawn and updates sprite.
     */
    private void performReturnPhase() {
        setDirectionTo(spawnX, spawnY);
        updateSpriteDirection(spawnY < this.getY());
    }

    /**
     * Updates sprite based on direction.
     */
    private void updateSpriteDirection(boolean down) {
        this.setSprite(art.getSprite(down ? "down" : "up"));
    }

    /**
     * Sets direction towards a coordinate.
     */
    private void setDirectionTo(double x, double y) {
        double deltaX = x - this.getX();
        double deltaY = y - this.getY();
        this.setDirection((int) Math.toDegrees(Math.atan2(deltaY, deltaX)));
    }

    /**
     * Gets the tracked target.
     * @return the tracked target
     */
    public HasPosition getTrackedTarget() {
        return trackedTarget;
    }

    /**
     * Sets the tracked target.
     * @param trackedTarget the target to track
     */
    public void setTrackedTarget(HasPosition trackedTarget) {
        this.trackedTarget = trackedTarget;
    }

    /**
     * Returns whether the Magpie is attacking.
     * @return true if attacking, false otherwise
     */
    public Boolean isAttacking() {
        return attacking;
    }

    /**
     * Sets the attacking state.
     * @param attacking true if attacking, false otherwise
     */
    public void setAttacking(Boolean attacking) {
        this.attacking = attacking;
    }

    /**
     * Gets the number of coins stolen.
     * @return the number of coins
     */
    public int getCoins() {
        return coins;
    }

    /**
     * Sets the number of coins stolen.
     * @param coins the number of coins
     */
    public void setCoins(int coins) {
        this.coins = coins;
    }

    /**
     * Handles collision with player and coin stealing.
     */
    private void handlePlayerCollision(EngineState engine, GameState game) {
        Player player = game.getPlayer();
        boolean hasHitPlayer = this.distanceFrom(player.getX(), player.getY())
                < engine.getDimensions().tileSize();
        if (hasHitPlayer && game.getInventory().getCoins() > 0 && this.attacking) {
            game.getInventory().addCoins(-1);
            this.coins += 1;
            this.attacking = false;
            this.setSpeed(2); // book it
        }
    }

    /**
     * REF: ChatGPT help me write this comparing method
     * Handles removal when Magpie reaches spawn after stealing.
     */
    private void handleReturnToSpawn(EngineState engine) {
        if (!attacking && this.distanceFrom(spawnX, spawnY) < engine.getDimensions().tileSize()) {
            this.markForRemoval();
        }
    }

    /**
     * Returns coins to player if Magpie is removed before reaching spawn.
     */
    private void handlePrematureRemoval(GameState game) {
        if (this.isMarkedForRemoval() && attacking) {
            game.getInventory().addCoins(this.coins);
        }
    }

    @Override
    public void interact(EngineState engine, GameState game) {}
}
