package builder.world;

import builder.entities.tiles.Tile;
import builder.entities.tiles.TileFactory;
import engine.renderer.Dimensions;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class WorldBuilder extends Object {

    public static List<Tile> fromString(Dimensions dimensions, String text)
            throws WorldLoadException {
        List<Tile> tiles = new ArrayList<>();

        int size = dimensions.windowSize() / dimensions.tileSize();

        String[] lines = text.split(System.lineSeparator());

        for (int i = 0; i < lines.length; i++) {
            String lineCheck = lines[i];
            if (lineCheck.length() != size) {
                throw new WorldLoadException(
                        "length of line doesn't match the required "
                                +
                                "amount according to the dimensions.");
            }
            for (int j = 0; j < lineCheck.length(); j++) {
                char character = lineCheck.charAt(j);
                int x = dimensions.tileToPixel(j);
                int y = dimensions.tileToPixel(i);
                try {
                    Tile tile = TileFactory.fromSymbol(x, y, character);
                    //System.out.println(tile);
                    tiles.add(tile);
                } catch (Exception e) {
                    throw new WorldLoadException("Invalid character");
                }
            }
        }
        if (lines.length != size) {
            throw new WorldLoadException("lines doesn't match the required "
                    +
                    "amount according to the dimensions.");
        }
        return  tiles;
    }

    public static BeanWorld fromFile(Dimensions dimensions, String filepath)
            throws IOException, WorldLoadException {
        String text = Files.readString(Path.of(filepath)); //get path of world
        List<Tile> tiles = fromString(dimensions, text);
        return WorldBuilder.fromTiles(tiles);
    }

    public static BeanWorld empty() {
        return new BeanWorld();
    }

    public static BeanWorld fromTiles(List<Tile> tiles) {
        BeanWorld world = new BeanWorld();
        for (Tile tile : tiles) {
            world.place(tile);
        }
        return world;
    }
}
