package builder.world;

import builder.entities.tiles.Tile;
import builder.entities.tiles.TileFactory;
import engine.renderer.Dimensions;
import engine.renderer.TileGrid;
import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.TemporaryFolder;

import java.io.File;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;

import static org.junit.Assert.*;

/**
 * Tests for WorldBuilder covering parsing, validation, construction, and ordering semantics.
 */
public class WorldBuilderTest {

    @Rule
    public TemporaryFolder temp = new TemporaryFolder();

    private Dimensions dims(int tilesPerRow, int windowSize) {
        // TileGrid expects (tilesPerRow, windowSize). tileSize will be derived as windowSize/tilesPerRow.
        return new TileGrid(tilesPerRow, windowSize);
    }

    private String grid4x4() {
        // 4x4 using valid symbols (g/d/o/w)
        return String.join("\n",
                "gggg",
                "gddg",
                "gowg",
                "gggg");
    }

    @Test
    public void testFromStringValidGridReturnsTilesCount() throws Exception {
    Dimensions d = dims(4, 100); // 4x4 grid (tileSize = 100/4 = 25)
        List<Tile> tiles = WorldBuilder.fromString(d, grid4x4());
        assertNotNull("fromString must return non-null list", tiles); // kills empty/null returns
        assertEquals("4x4 grid must produce 16 tiles", 16, tiles.size()); // kills emptyList mutation
    }

    @Test(expected = WorldLoadException.class)
    public void testFromStringLineCountMismatchThrows() throws Exception {
    Dimensions d = dims(4, 100); // expects 4 lines
        String text = String.join("\n", "gggg", "gddg", "gowg"); // only 3 lines
        WorldBuilder.fromString(d, text); // kills equality check mutation for line count
    }

    @Test(expected = WorldLoadException.class)
    public void testFromStringLineLengthMismatchThrows() throws Exception {
    Dimensions d = dims(4, 100); // expects each line length 4
        String text = String.join("\n", "ggg", "gddg", "gowg", "gggg"); // first line length 3
        WorldBuilder.fromString(d, text); // kills validateLineLengths removal
    }

    @Test
    public void testFromStringSupportsCRLFAndCR() throws Exception {
    Dimensions d = dims(4, 100); // 4x4
        String crlf = "gggg\r\ngddg\r\ngowg\r\ngggg"; // Windows CRLF
        List<Tile> tilesCrlf = WorldBuilder.fromString(d, crlf);
        assertEquals(16, tilesCrlf.size());

        String cr = "gggg\rgddg\rgowg\rgggg"; // Old Mac CR
        List<Tile> tilesCr = WorldBuilder.fromString(d, cr);
        assertEquals(16, tilesCr.size());
    }

    @Test(expected = WorldLoadException.class)
    public void testFromStringUnknownSymbolThrows() throws Exception {
    Dimensions d = dims(4, 100); // 4x4
        String bad = String.join("\n", "gggg", "gddg", "goZg", "gggg"); // 'Z' unknown
        WorldBuilder.fromString(d, bad); // ensures parseTiles rethrows as WorldLoadException
    }

    @Test
    public void testFromFileLoadsBeanWorldWithTiles() throws Exception {
    Dimensions d = dims(4, 100); // 4x4
        File f = temp.newFile("world.txt");
        Files.writeString(f.toPath(), grid4x4(), StandardCharsets.UTF_8);

        BeanWorld world = WorldBuilder.fromFile(d, f.getAbsolutePath());
        assertNotNull("fromFile must return a world", world); // kills null return mutation
        assertEquals("World should contain 16 tiles", 16, world.allTiles().size());
    }

    @Test
    public void testEmptyReturnsNewEmptyWorld() {
        BeanWorld world = WorldBuilder.empty();
        assertNotNull("empty() must not return null", world); // kills null return mutation
        assertTrue("Empty world should have no tiles", world.allTiles().isEmpty());
    }

    @Test
    public void testFromTilesReversesAndPlacesTiles() {
        // Build three distinct tiles with easy-to-track positions
        Tile a = TileFactory.fromSymbol(0, 0, 'g');
        Tile b = TileFactory.fromSymbol(25, 0, 'd');
        Tile c = TileFactory.fromSymbol(50, 0, 'w');
        List<Tile> input = new ArrayList<>();
        input.add(a); input.add(b); input.add(c);

        BeanWorld world = WorldBuilder.fromTiles(input);
        List<Tile> placed = world.allTiles();

        // Should have all tiles placed (kills removed place call and null/empty returns)
        assertEquals(3, placed.size());
        // Ordering should be reversed due to Collections.reverse (kills removed reverse mutation)
        assertSame(c, placed.get(0));
        assertSame(b, placed.get(1));
        assertSame(a, placed.get(2));
    }
}
