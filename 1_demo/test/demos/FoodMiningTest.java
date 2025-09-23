package demos;

import builder.entities.resources.Ore;
import builder.inventory.items.Jackhammer;
import builder.util.GameStateBuilder;
import builder.util.MockInventory;
import builder.util.MockPlayer;
import engine.core.headless.MockKeys;
import engine.core.headless.MockMouse;
import engine.renderer.TileGrid;
import engine.util.MockEngineState;
import org.junit.Test;

import java.util.ArrayList;

import static org.junit.Assert.assertEquals;

public class FoodMiningTest {
    private final TileGrid tileGrid = new TileGrid(25, 800);
    private final MockMouse mockMouse = new MockMouse(2, 2, true, false, false);
    private final MockKeys mockKeys = new MockKeys(new ArrayList<>());
    private final MockEngineState baseEngineState =
            new MockEngineState(tileGrid, mockMouse, mockKeys);

    private final int USE_TICK_RATE = 5;

    private void simulateTick(Ore ore, int from, int to) {
        for (int i = from; i < to; i++) {
            ore.tick(baseEngineState.withFrame(i));
        }
    }

    @Test
    public void totalFoodCollectedCapped() {
        Ore ore = new Ore(0, 0);
        MockPlayer mockPlayer = new MockPlayer(2);
        MockInventory mockInventory = new MockInventory();
        mockInventory.hold(new Jackhammer());

        int tick = 0;
        for (int i = 0; i < 40; i++) {
            simulateTick(ore, tick, tick += USE_TICK_RATE);
            ore.use(
                    baseEngineState.withFrame(tick),
                    GameStateBuilder.from(mockPlayer, mockInventory));
        }
        assertEquals(10, mockInventory.getCoins());
        assertEquals(10, mockInventory.getFood());
    }


    @Test
    public void totalFoodCollected() {
        Ore ore = new Ore(0, 0);
        MockPlayer mockPlayer = new MockPlayer(2);
        MockInventory mockInventory = new MockInventory();
        mockInventory.hold(new Jackhammer());

        int tick = 0;
        for (int i = 0; i < 2; i++) {
            simulateTick(ore, tick, tick += USE_TICK_RATE);
            ore.use(
                    baseEngineState.withFrame(tick),
                    GameStateBuilder.from(mockPlayer, mockInventory));
        }
        assertEquals(4, mockInventory.getCoins());
        assertEquals(4, mockInventory.getFood());
    }
}
