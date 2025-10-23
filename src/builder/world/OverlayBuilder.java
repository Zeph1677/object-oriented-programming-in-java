package builder.world;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

/**
 * Utility class for extracting and parsing overlay details from .details files.
 * <p>Handles loading file contents, extracting sections, and parsing spawn/player/cabbage details.
 */
public class OverlayBuilder {
    /**
     * Loads the contents of a .details file as a String.
     *
     * @param filepath location of the text file to load
     * @return String representation of the file contents
     * @throws IOException if the file cannot be read
     */
    private static String load(String filepath) throws IOException {
        if (filepath == null || !filepath.toLowerCase().endsWith(".details")) {
            throw new IllegalArgumentException("File name must end with .details!");
        }
        return Files.readString(Path.of(filepath));
    }

    /**
     * Searches the given string for a section labeled by :label: and collects lines until 'end;'.
     *
     * @param label label to search for
     * @param contents file contents to search through
     * @return a list of lines within the section
     * @throws IOException if the section is not found
     */
    public static List<String> getSection(String label, String contents) throws IOException {
        final String[] lines = contents.split("\\r?\\n|\\r");
        boolean collectingLines = false;
        final List<String> section = new ArrayList<>();
        for (int i = 0; i < lines.length; i++) {
            String line = lines[i].trim();
            String lowerLine = line.toLowerCase();
            if (collectingLines && lowerLine.equals("end;")) {
                return section;
            }
            if (collectingLines) {
                section.add(line);
            }
            if (lowerLine.equals(":" + label.toLowerCase().trim() + ":")) {
                collectingLines = true;
            }
        }
        throw new IOException("Section not Found!");
    }

    /**
     * Extracts spawn details from a line in the format 'x:val y:val duration:val'.
     *
     * @param line line to process
     * @return a new SpawnerDetails holding the extracted information
     */
    public static SpawnerDetails extractSpawnDetailsFromLine(String line) {
        String[] chunks = line.split(" ");
        if (chunks.length != 3) {
            throw new IllegalArgumentException(
                "Line must have 3 space-separated chunks: x:val y:val duration:val");
        }
        String[] xchunk = chunks[0].split(":");
        String[] ychunk = chunks[1].split(":");
        String[] durationChunk = chunks[2].split(":");
        if (xchunk.length != 2 || ychunk.length != 2 || durationChunk.length != 2) {
            throw new IllegalArgumentException("Each chunk must be in the format key:value");
        }
        final int x = Integer.parseInt(xchunk[1]);
        final int y = Integer.parseInt(ychunk[1]);
        final int duration = Integer.parseInt(durationChunk[1]);
        return new SpawnerDetails() {
            @Override
            public int getX() {
                return x;
            }

            @Override
            public int getY() {
                return y;
            }

            @Override
            public void setX(int x) {}

            @Override
            public void setY(int y) {}

            @Override
            public int getDuration() {
                return duration;
            }

            @Override
            public String toString() {
                return "OverlayBuilder["
                        + "x:" + x + ","
                        + "y:" + y
                        + ",duration:" + duration + "]";
            }
        };
    }

    /**
     * Gets eagle spawner details from a details file content string.
     *
     * @param detailsContent file contents to parse
     * @return list of SpawnerDetails for eagle spawners
     * @throws IOException if section is not found
     */
    public static List<SpawnerDetails> getEagleSpawnDetailsFromString(String detailsContent)
            throws IOException {
        List<String> section = OverlayBuilder.getSection("eaglespawner", detailsContent);
        final List<SpawnerDetails> list = new ArrayList<>();
        for (String entry : section) {
            list.add(extractSpawnDetailsFromLine(entry));
        }
        return list;
    }

    /**
     * Gets pigeon spawner details from a details file content string.
     *
     * @param detailsContent file contents to parse
     * @return list of SpawnerDetails for pigeon spawners
     * @throws IOException if section is not found
     */
    public static List<SpawnerDetails> getPigeonSpawnDetailsFromString(String detailsContent)
            throws IOException {
        List<String> section = OverlayBuilder.getSection("pigeonspawner", detailsContent);
        final List<SpawnerDetails> list = new ArrayList<>();
        for (String entry : section) {
            list.add(extractSpawnDetailsFromLine(entry));
        }
        return list;
    }

    /**
     * Gets magpie spawner details from a details file content string.
     *
     * @param detailsContent file contents to parse
     * @return list of SpawnerDetails for magpie spawners
     * @throws IOException if section is not found
     */
    public static List<SpawnerDetails> getMagpieSpawnDetailsFromString(String detailsContent)
            throws IOException {
        List<String> section = OverlayBuilder.getSection("magpiespawner", detailsContent);
        final List<SpawnerDetails> list = new ArrayList<>();
        for (String entry : section) {
            list.add(extractSpawnDetailsFromLine(entry));
        }
        return list;
    }

    /**
     * Extracts player details from a line in the format 'x:val y:val coins:val food:val'.
     *
     * @param line line to process
     * @return a new PlayerDetails holding the extracted information
     */
    public static PlayerDetails extractPlayerDetailsFromLine(String line) {
        String[] chunks = line.split(" ");
        assert chunks.length == 4;
        String[] xchunk = chunks[0].split(":");
        String[] ychunk = chunks[1].split(":");
        String[] coinChunk = chunks[2].split(":");
        String[] foodChunk = chunks[3].split(":");
        final int x = Integer.parseInt(xchunk[1]);
        final int y = Integer.parseInt(ychunk[1]);
        final int coins = Integer.parseInt(coinChunk[1]);
        final int food = Integer.parseInt(foodChunk[1]);
        return new PlayerDetails() {
            @Override
            public int getStartingFood() {
                return food;
            }

            @Override
            public int getStartingCoins() {
                return coins;
            }

            @Override
            public int getX() {
                return x;
            }

            @Override
            public int getY() {
                return y;
            }

            @Override
            public String toString() {
                return "OverlayBuilder["
                        + "x:" + x + ","
                        + "y:" + y
                        + ",coins:" + coins
                        + ",food:" + food + "]";
            }
        };
    }

    /**
     * Gets player details from a details file content string.
     *
     * @param detailsContent file contents to parse
     * @return PlayerDetails for the chicken farmer
     * @throws IOException if section is not found
     */
    public static PlayerDetails getPlayerDetailsFromFile(String detailsContent) throws IOException {
        List<String> section = OverlayBuilder.getSection("chickenFarmer", detailsContent);
        assert section.size() == 1;
        String entry = section.get(0);
        return OverlayBuilder.extractPlayerDetailsFromLine(entry);
    }

    /**
     * Gets cabbage spawn details from a details file content string.
     *
     * @param detailsContent file contents to parse
     * @return list of CabbageDetails for cabbages
     * @throws IOException if section is not found
     */
    public static List<CabbageDetails> getCabbageSpawnDetailsFromString(String detailsContent)
            throws IOException {
        final List<String> section = OverlayBuilder.getSection("cabbages", detailsContent);
        final List<CabbageDetails> list = new ArrayList<>();
        for (String entry : section) {
            list.add(extractCabbageDetailsFromLine(entry));
        }
        return list;
    }

    /**
     * Extracts cabbage details from a line in the format 'x:val y:val'.
     *
     * @param line line to process
     * @return a new CabbageDetails holding the extracted information
     */
    static CabbageDetails extractCabbageDetailsFromLine(String line) {
        final String[] chunks = line.split(" ");
        String[] xchunk = chunks[0].split(":");
        String[] ychunk = chunks[1].split(":");
        final int x = Integer.parseInt(xchunk[1]);
        final int y = Integer.parseInt(ychunk[1]);
        return new CabbageDetails() {
            @Override
            public int getX() {
                return x;
            }

            @Override
            public int getY() {
                return y;
            }

            @Override
            public String toString() {
                return "OverlayBuilder[" + "x:" + x + "," + "y:" + y + "]";
            }
        };
    }
}
