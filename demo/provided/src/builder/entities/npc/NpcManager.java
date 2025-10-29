package builder.entities.npc;

import builder.GameState;
import builder.Tickable;
import builder.entities.Interactable;
import builder.ui.RenderableGroup;

import engine.EngineState;
import engine.renderer.Renderable;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Manages lifecycle, ticking, and rendering of NPCs.
 */
public class NpcManager implements Interactable, Tickable, RenderableGroup {
    private final List<Npc> npcs = new ArrayList<>();

    /**
     * Constructs an NpcManager.
     */
    public NpcManager() {}

    /**
     * Remove NPCs marked for removal. Uses iterator to avoid index shifting.
     */
    public void cleanup() {
        npcs.removeIf(Npc::isMarkedForRemoval);
    }

    /**
     * Adds an NPC to the manager if not already present.
     * @param npc npc to add to the manager for it to well manage/track.
     */
    public void addNpc(Npc npc) {
        if (!npcs.contains(npc)) {
            npcs.add(npc);
        }
    }

    /**
     * Returns an unmodifiable view of managed NPCs.
     */
    public List<Npc> getNpcs() {
        return Collections.unmodifiableList(npcs);
    }

    @Override
    public void tick(EngineState state, GameState game) {
        this.cleanup();
        for (Npc npc : npcs) {
            npc.tick(state, game);
        }
    }

    @Override
    public void interact(EngineState state, GameState game) {
        for (Interactable interactable : getInteractables()) {
            interactable.interact(state, game);
        }
    }

    /**
     * Returns an unmodifiable list of interactable NPCs.
     */
    public List<Interactable> getInteractables() {
        List<Interactable> interactables = new ArrayList<>();
        for (Npc npc : npcs) {
            if (npc instanceof Interactable) {
                interactables.add(npc);
            }
        }
        return Collections.unmodifiableList(interactables);
    }

    @Override
    public List<Renderable> render() {
        return Collections.unmodifiableList(new ArrayList<>(npcs));
    }
}
