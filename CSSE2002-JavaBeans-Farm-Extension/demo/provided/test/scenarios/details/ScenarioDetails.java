package scenarios.details;

import java.io.Reader;
import java.io.StringReader;
import java.util.*;

/** Simulate a .details file. Useful for describing the test scenario in the code. */
public class ScenarioDetails {
    private final String farmerSpec;
    private final Map<String, List<String>> sections = new HashMap<>();
    private final Map<String, List<String>> spawners = new HashMap<>();

    /**
     * Construct a new scenario with a chicken farmer at the given location with the given coin and
     * food.
     */
    public ScenarioDetails(int x, int y, int coin, int food) {
        farmerSpec = "|x:" + x + " y:" + y + " coins:" + coin + " food:" + food;
        for (String expectedSection : new String[]{"magpiespawner", "eaglespawner", "pigeonspawner"}) {
            spawners.put(expectedSection, new ArrayList<>());
        }
        sections.put("cabbages", new ArrayList<>());
    }

    private void addSpawner(String spawner, int x, int y, int interval) {
        if (!spawners.containsKey(spawner)) {
            spawners.put(spawner, new ArrayList<>());
        }
        spawners.get(spawner).add("|x:" + x + " y:" + y + " duration:" + interval);
    }

    public void addMagpieSpawner(int x, int y, int interval) {
        addSpawner("magpiespawner", x, y, interval);
    }

    public void addEagleSpawner(int x, int y, int interval) {
        addSpawner("eaglespawner", x, y, interval);
    }

    public void addPigeonSpawner(int x, int y, int interval) {
        addSpawner("pigeonspawner", x, y, interval);
    }

    public void addGenericSpawner(String type, int x, int y, int interval) {
        addSpawner(type, x, y, interval);
    }

    public void addGenericSection(String label, int x, int y) {
        if (!sections.containsKey(label)) {
            sections.put(label, new ArrayList<>());
        }
        sections.get(label).add("|x:" + x + " y:" + y);
    }

    public void addCabbage(int x, int y) {
        addGenericSection("cabbages", x, y);
    }

    private void writeSection(StringJoiner joiner, String sectionName, List<String> contents) {
        joiner.add(":" + sectionName + ":");
        for (String content : contents) {
            joiner.add(content);
        }
        joiner.add("end;").add("");
    }

    public Reader toReader() {
        StringJoiner result = new StringJoiner("\n");
        writeSection(result, "chickenFarmer", List.of(farmerSpec));
        for (Map.Entry<String, List<String>> entry : sections.entrySet()) {
            writeSection(result, entry.getKey(), entry.getValue());
        }
        for (Map.Entry<String, List<String>> entry : spawners.entrySet()) {
            writeSection(result, entry.getKey(), entry.getValue());
        }

        return new StringReader(result.toString());
    }
}
