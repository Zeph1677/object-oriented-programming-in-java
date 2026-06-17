package demos;

import builder.JavaBeanFarm;
import builder.world.WorldLoadException;
import engine.Engine;
import engine.game.Game;
import engine.renderer.Dimensions;
import engine.renderer.TileGrid;
import org.junit.Before;
import org.junit.Test;
import scenarios.analysers.AnalyserManager;
import scenarios.analysers.FrameRecord;
import scenarios.analysers.RenderableAnalyser;
import scenarios.analysers.ScenarioViewer;
import scenarios.details.ScenarioDetails;
import scenarios.mocks.MockEngineState;

import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

import static org.junit.Assert.*;
import static org.junit.Assert.assertTrue;

public class WormTest {
    private static final int SIZE = 400;
    private static final int TILES_PER_ROW = 5;
    private static final int TICKS = 200;
    private static final Dimensions dimensions = new TileGrid(TILES_PER_ROW, SIZE);
    private AnalyserManager data;

    @Before
    public void setUp() throws IOException, WorldLoadException {
        ScenarioDetails details = new ScenarioDetails(
                dimensions.tileToPixel(2),
                dimensions.tileToPixel(3),
                3, 0);
        details.addCabbage(dimensions.tileToPixel(0), dimensions.tileToPixel(4));
        details.addGenericSection("worms", dimensions.tileToPixel(2), dimensions.tileToPixel(2));
        details.addPigeonSpawner(dimensions.tileToPixel(0), dimensions.tileToPixel(0), 40);
        final Game game =
                new JavaBeanFarm(
                        dimensions,
                        new FileReader("resources/testmaps/simple.map"),
                        details.toReader());

        data = new AnalyserManager();
        final ScenarioViewer core = new ScenarioViewer(50, data, dimensions);
        // Uncomment the below line to see the test scenario run
//        core.renderTest();

        final Engine engine = new Engine(game, dimensions, core);
        MockEngineState state = new MockEngineState(dimensions);
        for (int i = 0; i < TICKS; i += 1) {
            state = state.withFrame(i);
            core.setState(state);
            engine.tick();
        }
    }

    @Test
    public void createsWorm() {
        assertEquals(1, data.getBySpriteGroup("worm").size());
    }

    @Test
    public void pigeonsFlyToWorm() {
        FrameRecord foundWormFrame = null;
        for (RenderableAnalyser analyser : data.getBySpriteGroup("pigeon")) {
            FrameRecord record = analyser.getFrames().getLast();
            int lastXLocation = record.getX();
            int lastYLocation = record.getY();

            if (lastXLocation > dimensions.tileToPixel(1)) {
                if (lastYLocation > dimensions.tileToPixel(1)) {
                    foundWormFrame = record;
                }
            }
        }

        assertNotNull("Should find pigeon in last frame near the worm", foundWormFrame);
        assertTrue("A pigeons location should be past x=1,y=1",
                foundWormFrame.getX() > dimensions.tileToPixel(1));
        assertTrue("A pigeons location should be past x=1,y=1",
                foundWormFrame.getY() > dimensions.tileToPixel(1));
        assertTrue("A pigeons location should not pass x=3,y=3",
                foundWormFrame.getX() < dimensions.tileToPixel(3));
        assertTrue("A pigeons location should be past x=3,y=3",
                foundWormFrame.getY() < dimensions.tileToPixel(3));
    }
}
