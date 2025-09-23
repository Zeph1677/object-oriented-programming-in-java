package demos;

import builder.entities.tiles.Tile;
import builder.inventory.Inventory;
import builder.player.PlayerManager;
import builder.ui.SpriteGallery;
import builder.util.GameStateBuilder;
import builder.util.MockInventory;
import builder.util.MockWorld;
import builder.world.World;
import builder.world.WorldBuilder;
import builder.world.WorldLoadException;
import engine.core.headless.MockKeys;
import engine.renderer.Dimensions;
import engine.renderer.Renderable;
import engine.renderer.TileGrid;
import engine.util.MockEngineState;
import org.junit.Test;

import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class ChestTest {
    private void simulatePressAndTick(char key, int frame, World world, PlayerManager playerManager, Inventory inventory) {
        final MockKeys mockKeys = new MockKeys(List.of(key));
        playerManager.tick(
                new MockEngineState(mockKeys, frame),
                GameStateBuilder.from(world, playerManager.getPlayer(), inventory));
    }

    @Test
    public void createsChest() throws WorldLoadException {
        Dimensions dimensions = new TileGrid(2, 80);
        List<Tile> tiles = WorldBuilder.fromString(dimensions, "do\ndo");
        MockWorld world = new MockWorld();
        for (Tile tile : tiles) {
            world.place(tile);
        }

        boolean hasChest = false;
        List<Tile> chest = world.tilesAtPosition(dimensions.tileToPixel(1), dimensions.tileToPixel(1), dimensions);
        for (Tile tile : chest) {
            for (Renderable renderable : tile.render()) {
                if (renderable.getSprite().equals(SpriteGallery.chest.getSprite("default"))) {
                    hasChest = true;
                }
            }
        }
        assertTrue(hasChest);
    }

    @Test
    public void interactWithChest() throws WorldLoadException {
        Dimensions dimensions = new TileGrid(3, 120);
        List<Tile> tiles = WorldBuilder.fromString(dimensions, "dod\nddd\ndod");
        MockWorld world = new MockWorld();
        for (Tile tile : tiles) {
            world.place(tile);
        }

        PlayerManager manager = new PlayerManager(dimensions.tileToPixel(1), dimensions.tileToPixel(1));
        Inventory inventory = new MockInventory();
        assertEquals(0, inventory.getCoins());

        for (int i = 0; i < 2; i++) {
            simulatePressAndTick('s', 1, world, manager, inventory);
        }

        assertEquals(40, inventory.getCoins());
    }
}
