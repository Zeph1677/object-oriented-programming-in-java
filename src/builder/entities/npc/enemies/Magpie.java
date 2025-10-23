package builder.entities.npc.enemies;

import builder.GameState;
import builder.entities.npc.Expirable;
import builder.player.Player;
import builder.ui.SpriteGallery;

import engine.EngineState;
import engine.art.sprites.SpriteGroup;
import engine.game.HasPosition;
import engine.timing.FixedTimer;
import engine.timing.RepeatingTimer;

/**
 * Magpie attempts to steal a single coin from the player, then flees back to spawn.
 */
public class Magpie extends Enemy implements Expirable {

    private static final SpriteGroup art = SpriteGallery.magpie;
    private FixedTimer lifespan = new FixedTimer(10000);
    public HasPosition trackedTarget;
    public Boolean attacking;
    public int coins = 0;

    private RepeatingTimer directionalUpdateTimer = new RepeatingTimer(30);

    private final int spawnX;
    private final int spawnY;

    public Magpie(int xCoordinate, int yCoordinate, HasPosition trackedTarget) {
        super(xCoordinate, yCoordinate);
        this.spawnX = xCoordinate;
        this.spawnY = yCoordinate;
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
        if (attacking) {
            performAttackPhase(game);
        } else {
            performReturnPhase();
        }
        this.move();
        this.directionalUpdateTimer.tick();
        handlePlayerCollision(engine, game);
        handleReturnToSpawn(engine);
        handlePrematureRemoval(game);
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
     * Handles collision with player and coin stealing.
     */
    private void handlePlayerCollision(EngineState engine, GameState game) {
        Player player = game.getPlayer();
        boolean hasHitPlayer = this.distanceFrom(player.getX(), player.getY()) < engine.getDimensions().tileSize();
        if (hasHitPlayer && game.getInventory().getCoins() > 0 && this.attacking) {
            game.getInventory().addCoins(-1);
            this.coins += 1;
            this.attacking = false;
            this.setSpeed(2); // book it
        }
    }

    /**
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
