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
    
    /** Sprite names for different directions. */
    private static final String SPRITE_UP = "up";
    private static final String SPRITE_DOWN = "down"; 
    private static final String SPRITE_DEFAULT = "default";

    /** Timer controlling the eagle's lifespan. */
    private FixedTimer lifespan = new FixedTimer(DEFAULT_LIFESPAN);
    
    /** The target this eagle is tracking (typically the player). */
    private final HasPosition trackedTarget;
    
    /** Whether the eagle is currently in attack phase. */
    private boolean attacking = true;
    
    /** Amount of food currently held by this eagle. */
    private int foodHeld = 0;
    
    /** Whether food has been returned to prevent multiple returns. */
    private boolean foodReturned = false;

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
        this.setSprite(ART.getSprite(SPRITE_DEFAULT));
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
        
        if (checkLifespanExpired()) {
            return;
        }
        
        performBehavior(engine, game);
        updateMovementAndSprite();
        handlePrematureRemoval(engine, game);
    }

    /**
     * Checks if the eagle's lifespan has expired and marks for removal if so.
     * 
     * @return true if expired and marked for removal, false otherwise
     */
    private boolean checkLifespanExpired() {
        this.lifespan.tick();
        if (this.lifespan.isFinished()) {
            this.markForRemoval();
            return true;
        }
        return false;
    }

    /**
     * Performs the appropriate behavior based on current phase.
     */
    private void performBehavior(EngineState engine, GameState game) {
        if (attacking) {
            performAttackPhase(engine, game);
        } else {
            performReturnPhase(engine);
        }
    }

    /**
     * Updates movement and sprite direction.
     */
    private void updateMovementAndSprite() {
        this.move();
        updateSpriteDirection();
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
                    ? ART.getSprite(SPRITE_DOWN)
                    : ART.getSprite(SPRITE_UP));
        } else {
            this.setSprite(this.getSpawnY() < this.getY()
                    ? ART.getSprite(SPRITE_UP)
                    : ART.getSprite(SPRITE_DOWN));
        }
    }

    /**
     * Handles returning stolen food if removed before reaching spawn.
     */
    private void handlePrematureRemoval(EngineState engine, GameState game) {
        if (this.isMarkedForRemoval() && !isAtSpawn(engine) && !foodReturned) {
            game.getInventory().addFood(this.foodHeld);
            foodReturned = true;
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
            // Get current food and prevent negative values
            int currentFood = game.getInventory().getFood();
            if (currentFood >= 50) {
                int toSteal = Math.min(FOOD_STOLEN, Math.max(0, currentFood));
                game.getInventory().addFood(-toSteal);
                this.foodHeld = toSteal;
            }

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
    
    // Package-visible getters for testing
    
    /**
     * REF: ChatGPT generate this Javadoc
     * Returns whether the eagle is currently in attack phase.
     * Package-visible for testing purposes.
     * 
     * @return true if attacking, false if returning
     */
    boolean isAttacking() {
        return attacking;
    }
    
    /**
     * Returns the amount of food currently held by this eagle.
     * Package-visible for testing purposes.
     * 
     * @return the amount of food held
     */
    int getFoodHeld() {
        return foodHeld;
    }
    
    /**
     * Returns whether food has been returned.
     * Package-visible for testing purposes.
     * 
     * @return true if food has been returned
     */
    boolean isFoodReturned() {
        return foodReturned;
    }
}
