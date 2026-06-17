package builder.entities.npc;

import builder.GameState;
import builder.entities.npc.enemies.Enemy;
import builder.entities.npc.enemies.EnemyManager;
import builder.entities.npc.enemies.Magpie;
import builder.entities.npc.enemies.Pigeon;
import builder.ui.SpriteGallery;

import engine.EngineState;
import engine.art.sprites.SpriteGroup;

import java.util.ArrayList;

/**
 * Represents a Scarecrow NPC that can scare away Magpie and Pigeon enemies within a certain radius.
 * The Scarecrow sets the attacking flag of nearby birds to false, effectively neutralizing them.
 */
public class Scarecrow extends Npc {

    public static final int COIN_COST = 1;
    private static final SpriteGroup art = SpriteGallery.scarecrow;
    private static final int SCARE_RADIUS_TILES = 4;

    /**
     * Constructs a Scarecrow at the specified coordinates.
     *
     * @param x the x coordinate
     * @param y the y coordinate
     */
    public Scarecrow(int x, int y) {
        super(x, y);
        this.setSprite(art.getSprite("default"));
        this.setSpeed(0);
    }

    @Override
    public void tick(EngineState state) {
        super.tick(state);
    }

    @Override
    public void interact(EngineState state, GameState game) {
        super.interact(state, game);
        int scareRadius = state.getDimensions().tileSize() * SCARE_RADIUS_TILES;
        ArrayList<Enemy> nearbyBirds = getNearbyBirds(game.getEnemies(), scareRadius);
        scareBirds(nearbyBirds);
    }

    /**
     * Returns a list of Magpie and Pigeon enemies within the scare radius.
     */
    private ArrayList<Enemy> getNearbyBirds(EnemyManager enemies, int scareRadius) {
        ArrayList<Enemy> result = new ArrayList<>();
        for (Enemy bird : enemies.getBirds()) {
            if ((bird instanceof Magpie || bird instanceof Pigeon)
                    && this.distanceFrom(bird) < scareRadius) {
                result.add(bird);
            }
        }
        return result;
    }

    /**
     * Scares the given birds by setting their attacking flag to false.
     */
    private void scareBirds(ArrayList<Enemy> birds) {
        for (Enemy bird : birds) {
            if (bird instanceof Magpie) {
                ((Magpie) bird).setAttacking(false);
                // trigger the scare animation
            } else if (bird instanceof Pigeon) {
                ((Pigeon) bird).setAttacking(false);
                // trigger the scare animation
            }
        }
    }
}
