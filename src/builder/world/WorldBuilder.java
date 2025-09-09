package builder.world;

import engine.renderer.Dimensions;

import java.io.IOException;
import java.util.ArrayList;

public class WorldBuilder {
    public static List<Tile> fromString(Dimensions dimensions, String text) throws WorldLoadException{
        List<Tile> tiles = new ArrayList<>();
        int size = dimensions.windowSize() / dimensions.tileSize();
        String[] lines = text.split("\n");
        for (int i = 0; i < lines.length; i++){
            String lineCheck = lines[i];
            if (lineCheck.length() != size){
                throw new WorldLoadException("length of line doesn't match the required amount according to the dimensions.");
            }
            for (int j = 0; j < lineCheck.length(); j++){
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
        if (lines.length != size){
            throw new WorldLoadException("lines doesn't match the required amount according to the dimensions.");
        }
        return  tiles;
    }

    public static BeanWorld fromFile(Dimensions dimensions, String filepath) throws IOException, WorldLoadException{
        return new BeanWorld();
    }

    public void place(Tile tile){

    }
}
