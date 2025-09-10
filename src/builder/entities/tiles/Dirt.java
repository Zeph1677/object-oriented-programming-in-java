package builder.entities.tiles;

import builder.GameState;
//import builder.entities.resources.Cabbage;
import builder.inventory.Inventory;
import builder.inventory.items.Bucket;
import builder.inventory.items.Hoe;
import builder.inventory.items.Item;
import builder.ui.SpriteGallery;
import engine.EngineState;
import engine.art.sprites.SpriteGroup;

public class Dirt extends Tile {
    private boolean till = false;
    private SpriteGroup sprite = SpriteGallery.field;

    public Dirt(int x, int y){
        super(x , y, SpriteGallery.field);
        this.till = false;
        updateSprite("default");

    }

    public boolean isTilled(){
        return till;
    }

    public void till(){
        this.till = true;
        this.sprite = SpriteGallery.tilled;
        setArt(SpriteGallery.tilled);
    }

//    public void use(EngineState state, GameState game){
//        Inventory inventory = game.getInventory();
//        Item holding = inventory.getHolding();
//        if (holding instanceof Hoe && !isTilled()){
//            till();
//        }
//        if (holding instanceof Bucket && getStackedEntities().isEmpty()){
//            if (isTilled() && inventory.getCoins() >= Cabbage.COST) {
//                placeOn(new builder.entities.resources.Cabbage(getX(), getY()));
//                inventory.addCoins(-Cabbage.COST);
//            }
//        }
//    }
}
