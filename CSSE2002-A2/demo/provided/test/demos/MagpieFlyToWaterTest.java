package demos;

import builder.JavaBeanFarm;
import builder.world.WorldLoadException;
import engine.Engine;
import engine.game.Game;
import engine.renderer.Dimensions;
import engine.renderer.TileGrid;
import org.junit.Before;
import org.junit.Test;
import scenarios.analysers.*;
import scenarios.details.ScenarioDetails;
import scenarios.mocks.MockEngineState;

import java.io.FileReader;
import java.io.IOException;

import static org.junit.Assert.*;

public class MagpieFlyToWaterTest {
    private static final int SIZE = 400;
    private static final int TILES_PER_ROW = 5;
    private static final int TICKS = 100;
    private static final Dimensions dimensions = new TileGrid(TILES_PER_ROW, SIZE);
    private AnalyserManager data;

    @Before
    public void setUp() throws IOException, WorldLoadException {
        ScenarioDetails details = new ScenarioDetails(
                dimensions.tileToPixel(0),
                dimensions.tileToPixel(3),
                20, 20);
        details.addMagpieSpawner(dimensions.tileToPixel(0), dimensions.tileToPixel(0), 20);
        final Game game =
                new JavaBeanFarm(
                        dimensions,
                        new FileReader("resources/testmaps/waterTargets.map"),
                        details.toReader());

        data = new AnalyserManager();
        final ScenarioViewer core = new ScenarioViewer(50, data, dimensions);
        // Uncomment the below line to see the test scenario run
        core.renderTest();

        final Engine engine = new Engine(game, dimensions, core);
        MockEngineState state = new MockEngineState(dimensions);
        for (int i = 0; i < TICKS; i += 1) {
            state = state.withFrame(i);
            core.setState(state);
            engine.tick();
        }
    }

    @Test
    public void magpiesReachWater() {
        FrameRecord foundWaterFrame = null;
        for (RenderableAnalyser analyser : data.getBySpriteGroup("magpie")) {
            FrameRecord record = analyser.getFrames().getLast();
            int lastXLocation = record.getX();
            int lastYLocation = record.getY();

            if (lastXLocation > dimensions.tileToPixel(2)) {
                if (lastYLocation > dimensions.tileToPixel(0)) {
                    foundWaterFrame = record;
                }
            }
        }

        assertNotNull("Should find magpie in last frame near water", foundWaterFrame);
        assertTrue("A magpies location should be past x=2,y=0",
                foundWaterFrame.getX() > dimensions.tileToPixel(2));
        assertTrue("A magpies location should be past x=2,y=0",
                foundWaterFrame.getY() > dimensions.tileToPixel(0));
        assertTrue("A magpies location should not pass x=4,y=2",
                foundWaterFrame.getX() < dimensions.tileToPixel(4));
        assertTrue("A magpies location should be past x=4,y=2",
                foundWaterFrame.getY() < dimensions.tileToPixel(2));
    }
}
