package builder.entities.npc.enemies;

import builder.GameState;
import builder.entities.npc.Expirable;
import builder.ui.SpriteGallery;
import engine.EngineState;
import engine.art.sprites.SpriteGroup;
import engine.game.HasPosition;
import engine.timing.FixedTimer;

/**
 * An eagle that targets the player, steals food on contact, then returns to its spawn point.
 * 
 * <p>The eagle follows a two-phase behavior pattern:
 * <ol>
 *   <li><b>Attack phase:</b> Flies toward the player at standard speed. When contact is made,
 *       steals 3 food units and transitions to return phase.</li>
 *   <li><b>Return phase:</b> Flies back to spawn at increased speed. Removes itself upon
 *       reaching spawn.</li>
 * </ol>
 * 
 * <p>If the eagle is removed before returning to spawn (e.g., attacked by a guard bee), 
 * it returns the stolen food to the player's inventory.
 */
public class Eagle extends Enemy implements Expirable {

    /** Default sprite artwork for eagles. */
    private static final SpriteGroup ART = SpriteGallery.eagle;
    
    /** Maximum lifespan of the eagle in ticks. */
    private static final int DEFAULT_LIFESPAN = 5000;
    
    /** Speed during attack phase. */
    private static final int ATTACK_SPEED = 2;
    
    /** Speed during return phase (faster to escape). */
    private static final int RETURN_SPEED = 4;
    
    /** Amount of food stolen from the player. */
    private static final int FOOD_STOLEN = 3;

    /** Timer controlling the eagle's lifespan. */
    private FixedTimer lifespan = new FixedTimer(DEFAULT_LIFESPAN);
    
    /** The target this eagle is tracking (typically the player). */
    private final HasPosition trackedTarget;
    
    /** Whether the eagle is currently in attack phase. */
    private boolean attacking = true;
    
    /** Amount of food currently held by this eagle. */
    private int foodHeld = 0;

    /**
     * Constructs a new eagle at the specified spawn position targeting the given entity.
     * 
     * @param x the horizontal spawn position
     * @param y the vertical spawn position
     * @param trackedTarget the entity to track and attack (typically the player)
     */
    public Eagle(int x, int y, HasPosition trackedTarget) {
        super(x, y);
        this.trackedTarget = trackedTarget;
        this.setSpeed(ATTACK_SPEED);
        this.setSprite(ART.getSprite("default"));
        this.setDirection(calculateDirectionTo(trackedTarget));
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
        super.tick(engine);
        this.lifespan.tick();
        if (this.lifespan.isFinished()) {
            this.markForRemoval();
            return;
        }
        if (attacking) {
            performAttackPhase(engine, game);
        } else {
            performReturnPhase(engine);
        }
        this.move();
        updateSpriteDirection();
        handlePrematureRemoval(engine, game);
    }

    /**
     * Performs the attack phase: approach target and steal food on contact.
     */
    private void performAttackPhase(EngineState engine, GameState game) {
        setDirectionTo(trackedTarget);
        if (isTouchingPlayer(engine, game)) {
            stealFood(game);
            transitionToReturnPhase();
        }
    }

    /**
     * Performs the return phase: fly back to spawn and remove self on arrival.
     */
    private void performReturnPhase(EngineState engine) {
        setDirectionTo(this.getSpawnX(), this.getSpawnY());
        if (isAtSpawn(engine)) {
            this.markForRemoval();
        }
    }

    /**
     * Updates the sprite direction based on current target and movement phase.
     */
    private void updateSpriteDirection() {
        if (attacking) {
            this.setSprite(trackedTarget.getY() > this.getY()
                    ? ART.getSprite("down")
                    : ART.getSprite("up"));
        } else {
            this.setSprite(this.getSpawnY() < this.getY()
                    ? ART.getSprite("up")
                    : ART.getSprite("down"));
        }
    }

    /**
     * Handles returning stolen food if removed before reaching spawn.
     */
    private void handlePrematureRemoval(EngineState engine, GameState game) {
        if (this.isMarkedForRemoval() && !isAtSpawn(engine)) {
            game.getInventory().addFood(this.foodHeld);
        }
    }

    /**
     * Checks if eagle is touching the player.
     */
    private boolean isTouchingPlayer(EngineState engine, GameState game) {
        return this.distanceFrom(
                game.getPlayer().getX(),
                game.getPlayer().getY()) < engine.getDimensions().tileSize();
    }

    /**
     * Checks if eagle is at its spawn point.
     */
    private boolean isAtSpawn(EngineState engine) {
        return this.distanceFrom(this.getSpawnX(), this.getSpawnY())
                < engine.getDimensions().tileSize();
    }

    /**
     * Steals food from the player (only once).
     */
    private void stealFood(GameState game) {
        if (this.foodHeld == 0) {
            game.getInventory().addFood(-FOOD_STOLEN);
            this.foodHeld = FOOD_STOLEN;
        }
    }

    /**
     * Transitions eagle to return phase.
     */
    private void transitionToReturnPhase() {
        this.attacking = false;
        this.setSpeed(RETURN_SPEED);
    }

    /**
     * Sets direction towards a HasPosition target.
     */
    private void setDirectionTo(HasPosition target) {
        this.setDirection(calculateDirectionTo(target));
    }

    /**
     * Sets direction towards a coordinate.
     */
    private void setDirectionTo(double x, double y) {
        this.setDirection(calculateDirectionTo((int) x, (int) y));
    }
}
