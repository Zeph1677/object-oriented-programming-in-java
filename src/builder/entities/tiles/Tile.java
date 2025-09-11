package builder.entities.tiles;

import builder.GameState;
//import builder.entities.Interactable;
//import builder.entities.Usable;
import builder.entities.Interactable;
import builder.ui.RenderableGroup;
import engine.EngineState;
import engine.art.ArtNotFoundException;
import engine.game.Entity;
import engine.game.HasPosition;
import engine.game.HasTick;
import engine.renderer.Renderable;
import engine.art.sprites.Sprite;
import engine.art.sprites.SpriteGroup;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

public abstract class Tile extends Entity
        implements RenderableGroup, HasPosition, HasTick, Renderable {

    private SpriteGroup art;
    private final List<Entity> stackedEntities = new ArrayList<>();

    /**
     * Constructor for Tile.
     * @param x The x-axis position (pixels).
     * @param y The y-axis position (pixels).
     * @param art The sprite group art to use.
     */
    public Tile(int x, int y, SpriteGroup art) {
        super(x, y);
        this.art = art;
    }

    /** Place an entity on top of this tile. */
    public void placeOn(Entity entity) {
        if (entity == null) {
            return;
        }
        stackedEntities.add(entity);
    }

    public void interact(EngineState state, GameState game) {
        // Default implementation does nothing.
        // Subclasses can override this method to provide specific interaction behavior.
        for (Entity entity : stackedEntities) {
            if (entity instanceof Interactable) {
                ((Interactable) entity).interact(state, game);
            }
        }
    }

    /** Change current sprite based on name. */
    public void updateSprite(String artName) throws ArtNotFoundException {
        Sprite newSprite = art.getSprite(artName);
        setSprite(newSprite);
    }

    /** Can this tile be walked through? Default false, can be overridden in subclasses. */
    public boolean canWalkThrough() {
        return true;
    }

    /** Render tile first, then stacked entities. */
    @Override
    public List<Renderable> render() {
        List<Renderable> renderables = new ArrayList<>();
        renderables.add(this);  // Tile itself goes first
        renderables.addAll(stackedEntities); // Then entities stacked on it
        return renderables;
    }

    /** Get entities stacked on this tile. */
    public List<Entity> getStackedEntities() {
        // Return an unmodifiable list to prevent external modifications
        return Collections.unmodifiableList(stackedEntities);
    }

    /** Progress tile state and its stacked entities. */
    @Override
    public void tick(EngineState engine) {
        // Remove entities marked for deletion safely
        Iterator<Entity> iterator = stackedEntities.iterator();
        while (iterator.hasNext()) {
            Entity e = iterator.next();
            if (e.isMarkedForRemoval()) {
                iterator.remove();
            } else if (e instanceof HasTick) {
                // Update entity if it supports ticking
                (e).tick(engine);
            }
        }
    }

    /** Update sprite art and reset to default. */
    public void setArt(SpriteGroup art) {
        this.art = art;
        updateSprite("default");
    }

    public void use(EngineState state, GameState game) {
        // Default implementation does nothing.
        // Subclasses can override this method to provide specific use behavior.
        for (Entity entity : stackedEntities) {
            if (entity instanceof Interactable) {
                ((Interactable) entity).interact(state, game);
            }
            if (entity instanceof builder.entities.Usable) {
                ((builder.entities.Usable) entity).use(state, game);
            }
        }
    }
}