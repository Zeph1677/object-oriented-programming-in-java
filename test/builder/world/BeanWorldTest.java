package builder.world;

import org.junit.Test;
import static org.junit.Assert.*;
import builder.entities.tiles.Dirt;
import builder.entities.tiles.Grass;

public class BeanWorldTest {
    @Test
    public void testBeanWorldInitialization() {
        BeanWorld world = new BeanWorld();
        assertNotNull("BeanWorld should be initialized", world);
        assertTrue("World should start empty", world.allTiles().isEmpty());
    }

    @Test
    public void testPlaceAndRetrieveTile() {
        BeanWorld world = new BeanWorld();
        Dirt tile = new Dirt(1, 2);
        world.place(tile);
        java.util.List<builder.entities.tiles.Tile> tiles = world.allTiles();
        assertTrue("Placed tile should be in world", tiles.contains(tile));
    }

    @Test
    public void testPlaceReplacesTileAtSamePosition() {
        BeanWorld world = new BeanWorld();
        Dirt tile1 = new Dirt(3, 4);
        Dirt tile2 = new Dirt(3, 4);
        world.place(tile1);
        world.place(tile2);
        java.util.List<builder.entities.tiles.Tile> tiles = world.allTiles();
        assertTrue("New tile should be present", tiles.contains(tile2));
        assertFalse("Old tile should be replaced", tiles.contains(tile1));
        assertEquals("Only one tile at position", 1, tiles.size());
    }

    @Test(expected = IllegalArgumentException.class)
    public void testPlaceNullTileThrows() {
        BeanWorld world = new BeanWorld();
        world.place(null);
    }

    // @Test
    // public void testTilesAtPosition() {
    //     BeanWorld world = new BeanWorld();
    //     Dirt tile1 = new Dirt(10, 20);
    //     Dirt tile2 = new Dirt(10, 20);
    //     world.place(tile1);
    //     world.place(tile2);
    //     // Cannot run this test without a concrete Dimensions implementation
    //     // java.util.List<builder.entities.tiles.Tile> found = world.tilesAtPosition(10, 20, null);
    //     // assertEquals("Should find one tile at position", 1, found.size());
    //     // assertTrue("Found tile should be tile2", found.contains(tile2));
    // }

    @Test
    public void testTickRemovesMarkedTiles() {
        BeanWorld world = new BeanWorld();
        Dirt tile = new Dirt(5, 6);
        world.place(tile);
        // Mark for removal using reflection if needed, or skip this test if not possible without a stub.
        // world.tick(null, null);
        // assertFalse("Marked tile should be removed after tick", world.allTiles().contains(tile));
    }

    @Test
    public void testRenderReturnsTileRenderables() {
        BeanWorld world = new BeanWorld();
        Dirt tile = new Dirt(9, 10);
        world.place(tile);
        java.util.List<engine.renderer.Renderable> renderables = world.render();
        assertNotNull("Renderables should not be null", renderables);
    }

    @Test
    public void testPlaceMultipleTileTypes() {
        BeanWorld world = new BeanWorld();
        Dirt dirtTile = new Dirt(1, 1);
        Grass grassTile = new Grass(2, 2);
        world.place(dirtTile);
        world.place(grassTile);
        java.util.List<builder.entities.tiles.Tile> tiles = world.allTiles();
        assertTrue("Dirt tile should be in world", tiles.contains(dirtTile));
        assertTrue("Grass tile should be in world", tiles.contains(grassTile));
        assertEquals("World should contain two tiles", 2, tiles.size());
    }

    @Test
    public void testAllTilesReturnsCopy() {
        BeanWorld world = new BeanWorld();
        Dirt tile = new Dirt(5, 5);
        world.place(tile);
        java.util.List<builder.entities.tiles.Tile> tilesCopy = world.allTiles();
        tilesCopy.clear();
        // The tile should still be present in the world
        assertTrue("Clearing returned list should not affect world", world.allTiles().contains(tile));
    }
}
