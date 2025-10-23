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

        handleAttackBehavior(engine, game);
        handleReturnBehavior(engine);
        
        this.move();
        updateSpriteDirection();
        
        // Return stolen food if removed prematurely
        if (this.isMarkedForRemoval() 
                && this.distanceFrom(this.spawnX, this.spawnY) > engine.getDimensions().tileSize()) {
            game.getInventory().addFood(this.foodHeld);
        }
    }

    /**
     * Handles behavior during the attack phase: approaches target and steals food on contact.
     */
    private void handleAttackBehavior(EngineState engine, GameState game) {
        if (!attacking) {
            return;
        }
        
        this.setDirection(calculateDirectionTo(trackedTarget));
        
        if (this.distanceFrom(game.getPlayer().getX(), game.getPlayer().getY())
                < engine.getDimensions().tileSize()) {
            // Steal food only once
            if (this.foodHeld == 0) {
                game.getInventory().addFood(-FOOD_STOLEN);
                this.foodHeld = FOOD_STOLEN;
            }
            this.attacking = false;
            this.setSpeed(RETURN_SPEED);
        }
    }

    /**
     * Handles behavior during the return phase: flies back to spawn and removes itself.
     */
    private void handleReturnBehavior(EngineState engine) {
        if (attacking) {
            return;
        }
        
        this.setDirection(calculateDirectionTo(this.spawnX, this.spawnY));
        
        if (this.distanceFrom(this.spawnX, this.spawnY) < engine.getDimensions().tileSize()) {
            this.markForRemoval();
        }
    }

    /**
     * Updates the sprite direction based on current target and movement phase.
     */
    private void updateSpriteDirection() {
        if (attacking) {
            if (trackedTarget.getY() > this.getY()) {
                this.setSprite(ART.getSprite("down"));
            } else {
                this.setSprite(ART.getSprite("up"));
            }
        } else {
            if (this.spawnY < this.getY()) {
                this.setSprite(ART.getSprite("up"));
            } else {
                this.setSprite(ART.getSprite("down"));
            }
        }
    }
}
