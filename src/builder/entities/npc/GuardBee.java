package builder.entities.npc;

import builder.GameState;
import builder.entities.npc.enemies.Enemy;
import builder.ui.SpriteGallery;

import engine.EngineState;
import engine.art.sprites.SpriteGroup;
import engine.game.HasPosition;
import engine.timing.FixedTimer;

/**
 * A highly trained Guard Bee projectile class that tracks and attacks enemies.
 * Moves towards a target, updates its sprite based on direction, and expires after a set time or upon collision.
 */
public class GuardBee extends Npc implements Expirable {

    private final int spawnX;
    private final int spawnY;
    private static final int SPEED = 2;
    private static final SpriteGroup art = SpriteGallery.bee;
    private FixedTimer lifespan = new FixedTimer(300);
    private final HasPosition trackedTarget;

    /**
     * Constructs a GuardBee at the specified coordinates, tracking a target.
     *
     * @param x horizontal spawning position
     * @param y vertical spawning position
     * @param trackedTarget target with a position to track
     */
    public GuardBee(int x, int y, HasPosition trackedTarget) {
        super(x, y);
        this.setSprite(art.getSprite("default"));
        this.trackedTarget = trackedTarget;

        this.spawnX = x;
        this.spawnY = y;

        double deltaX = trackedTarget.getX() - this.getX();
        double deltaY = trackedTarget.getY() - this.getY();
        this.setDirection((int) Math.toDegrees(Math.atan2(deltaY, deltaX)));
        this.setSpeed(GuardBee.SPEED);
    }

    @Override
    public FixedTimer getLifespan() {
        return lifespan;
    }

    @Override
    public void setLifespan(FixedTimer timer) {
        this.lifespan = timer;
    }

    /**
     * Updates the sprite art based on the current movement direction.
     */
    public void updateArtBasedOnDirection() {
        boolean goingUp = (this.getDirection() >= 230 && this.getDirection() < 310);
        boolean goingDown = (this.getDirection() >= 40 && this.getDirection() < 140);
        boolean goingRight = (this.getDirection() >= 310 && this.getDirection() < 40);
        if (goingDown) {
            this.setSprite(art.getSprite("down"));
        } else if (goingUp) {
            this.setSprite(art.getSprite("up"));
        } else if (goingRight) {
            this.setSprite(art.getSprite("right"));
        } else {
            this.setSprite(art.getSprite("left"));
        }
    }

    @Override
    public void tick(EngineState state, GameState game) {
        super.tick(state);
        if (this.trackedTarget != null) {
            handleTrackedTarget(state, game);
        } else {
            returnToSpawn();
        }
        this.move();
        this.updateArtBasedOnDirection();
        lifespan.tick();
        if (lifespan.isFinished()) {
            this.markForRemoval();
        }
    }

    /**
     * Handles logic when GuardBee is tracking a target.
     */
    private void handleTrackedTarget(EngineState state, GameState game) {
        double deltaX = this.trackedTarget.getX() - this.getX();
        double deltaY = this.trackedTarget.getY() - this.getY();
        double distance = Math.hypot(deltaX, deltaY);
        boolean locked = false;
        // Target birds within 300 units
        for (Enemy bird : game.getEnemies().getBirds()) {
            if (this.distanceFrom(bird) < 300) {
                setDirectionTo(bird.getX(), bird.getY());
                locked = true;
                break;
            }
        }
        // Collide with any enemy within tile size
        for (Enemy enemy : game.getEnemies().getAllEnemies()) {
            if (this.distanceFrom(enemy) < state.getDimensions().tileSize()) {
                enemy.markForRemoval();
                this.markForRemoval();
            }
        }
        // If not locked onto a bird, track the original target
        if (!locked) {
            if (distance < GuardBee.SPEED) {
                this.markForRemoval();
            } else {
                setDirectionTo(this.trackedTarget.getX(), this.trackedTarget.getY());
            }
        }
    }

    /**
     * Handles logic when GuardBee returns to spawn point.
     */
    private void returnToSpawn() {
        double deltaX = this.spawnX - this.getX();
        double deltaY = this.spawnY - this.getY();
        double distance = Math.hypot(deltaX, deltaY);
        if (distance < GuardBee.SPEED) {
            this.markForRemoval();
        } else {
            setDirectionTo(this.spawnX, this.spawnY);
        }
    }

    /**
     * Sets direction towards a given (x, y) coordinate.
     */
    private void setDirectionTo(double x, double y) {
        double deltaX = x - this.getX();
        double deltaY = y - this.getY();
        this.setDirection((int) Math.toDegrees(Math.atan2(deltaY, deltaX)));
    }
}