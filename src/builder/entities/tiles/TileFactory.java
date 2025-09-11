package builder.entities.tiles;

import com.sun.jdi.Field;

public class TileFactory extends Object{
    public static Tile fromSymbol(int x, int y, char symbol){
        switch (symbol){
            case 'd':
                return new Dirt(x, y);

            case 't':
                Dirt tillDirt = new Dirt(x, y);
                tillDirt.till();
                return tillDirt;

            case 'w':
                return new Water(x, y);

            case 'g':
                return new Grass(x, y);

            case 'o':
                return new OreVein(x, y);

            default:
                throw new IllegalArgumentException();
        }
    }
}

