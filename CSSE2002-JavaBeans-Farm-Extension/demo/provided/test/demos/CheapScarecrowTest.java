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
import java.util.HashSet;
import java.util.Set;

import static org.junit.Assert.assertEquals;

public class CheapScarecrowTest {
    private static final int SIZE = 400;
    private static final int TILES_PER_ROW = 5;
    private static final int TICKS = 100;
    private static final Dimensions dimensions = new TileGrid(TILES_PER_ROW, SIZE);
    private AnalyserManager data;

    @Before
    public void setUp() throws IOException, WorldLoadException {
        ScenarioDetails details = new ScenarioDetails(
                dimensions.tileToPixel(2),
                dimensions.tileToPixel(2),
                20, 20);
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
            MockEngineState localState = state;

            if (i == 1) {
                localState = state.press('2');
            }
            if (i == 2) {
                localState = state.leftClick();
            }
            if (i == 4) {
                localState = state.press('5');
            }

            if (i == 40) {
                localState = state.leftClick();
            }
            if (i > 40) {
                localState = state.press('d');
            }
            localState = localState.withFrame(i);
            core.setState(localState);
            engine.tick();
        }
    }

    @Test
    public void startOnTwenty() {
        Set<String> seenLetters = new HashSet<>();
        for (final RenderableAnalyser renderableAnalyzer : data.getBySpriteGroup("letter")) {
            LetterAnalyser digit = new LetterAnalyser(renderableAnalyzer);
            for (FrameRecord record : digit.getFramesBetween(0, 39)) {
                seenLetters.add(record.getSprite().getLabel());
            }
        }
        assertEquals("Before frame 40, only the letters 2 and 0 (20) should be rendered",
                Set.of("letter:2", "letter:0"), seenLetters);
    }

    @Test
    public void decreaseTo19() {
        Set<String> seenLetters = new HashSet<>();
        for (final RenderableAnalyser renderableAnalyzer : data.getBySpriteGroup("letter")) {
            LetterAnalyser digit = new LetterAnalyser(renderableAnalyzer);
            for (FrameRecord record : digit.getFramesBetween(41, 99)) {
                seenLetters.add(record.getSprite().getLabel());
            }
        }
        assertEquals("After frame 40, only the letters 1 and 9 (19) and 2 and 0 (20) should be rendered",
                Set.of("letter:1", "letter:9", "letter:2", "letter:0"), seenLetters);
    }
}
