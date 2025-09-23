# JavaBeans Farm

JavaBeans Farm is a pixel-art farming and mining game I developed for self-study and experimentation as part of the CSSE2002 course at The University of Queensland. The player controls a chicken farmer, interacts with a tile-based world, grows crops, mines ores, and manages an inventory. This project is not an official submission, but a personal learning project.

## Assignment Context

This project is based on the official CSSE2002 Assignment 1 specification (see `ass1.txt` or `ass1.pdf` for full details). The assignment requires implementing a Java game according to a provided Javadoc specification, with staged development and JUnit 4 tests. All code, structure, and tests are for personal coursework and learning only.

**Important notes from the assignment:**
- File and folder structure must match the specification exactly.
- All Java files must declare the correct package at the top.
- Use only Java 21 and JUnit 4 (do not use JUnit 5).
- Do not distribute or use this code for commercial purposes.

## Provided Files and Project Structure

The following files and folders are provided or required by the assignment:

- `lib/engine.jar` — Game engine library (required for compilation and running)
- `lib/junit-4.13.1.jar`, `lib/hamcrest-core-1.3.jar` — JUnit 4 testing libraries
- `resources/` — Game art and map files
- `src/` — Java source code, organized by package as per the assignment spec
- `test/` — JUnit 4 test classes (e.g., `TinyInventoryTest`, `BeanWorldTest`)
- `ai/README.txt` — Declaration and documentation of any generative AI usage
- `bundle.sh`, `bundle.bat` — Scripts to bundle your submission for Gradescope
- `ass1.txt`, `ass1.pdf` — Assignment specification and instructions

**See the assignment specification for full details on required structure and submission.**

## Features

- **Player Control**: Move the chicken farmer using WASD keys.
- **World System**: Tile-based world with grass, dirt, water, ore veins, and more.
- **Tile Interactions**: Till dirt, plant and harvest cabbages, mine ores for coins, and convert grass to dirt.
- **Inventory System**: Manage tools (hoe, bucket, jackhammer), coins, and food. Switch active items with number keys.
- **Resource Management**: Spend coins to plant crops, harvest food and coins from crops and ores.
- **UI Overlays**: Visual inventory bar and resource indicators.
- **Brutus NPC**: A non-player character (Brutus) moves randomly for demonstration and testing.

## Project Structure

```
.
├── src/                # Java source code
│   ├── builder/        # Main game logic, world, player, inventory, UI
│   ├── Main.java       # Entry point
├── test/               # JUnit 4 test classes
│   └── builder/
│       ├── inventory/TinyInventoryTest.java
│       └── world/BeanWorldTest.java
├── resources/          # Game resources (art, maps)
├── lib/                # Provided libraries (engine.jar, junit, hamcrest)
├── ai/                 # AI usage declaration
├── README.md           # Project documentation
├── ass1.txt, ass1.pdf  # Assignment specification
└── ...
```

## Requirements

- Java 21
- [engine.jar](lib/engine.jar) (provided)
- JUnit 4.13.1 and Hamcrest 1.3 (provided for testing)

## Build & Run

**Compile:**
```sh
javac -cp "lib/engine.jar;lib/junit-4.13.1.jar;lib/hamcrest-core-1.3.jar" -d out src/**/*.java
```

**Run:**
```sh
java -cp "out;lib/engine.jar" Main
```

**Test:**
```sh
java -cp "out;lib/junit-4.13.1.jar;lib/hamcrest-core-1.3.jar" org.junit.runner.JUnitCore builder.inventory.TinyInventoryTest builder.world.BeanWorldTest
```

## Key Classes

- `Main`: Game entry point
- `JavaBeanFarm`: Main game controller
- `BeanWorld`: Tile-based world implementation
- `PlayerManager`: Handles player movement and interaction
- `TinyInventory`: Inventory implementation
- `Dirt`, `Grass`, `OreVein`, `Water`: Tile types
- `Cabbage`, `Ore`: Resource entities

## Testing

JUnit 4 tests are provided for:
- `TinyInventory`
- `BeanWorld`

## AI Usage Declaration

See [ai/README.txt](ai/README.txt) for the required declaration and documentation of any generative AI usage, as per the assignment instructions. If no AI was used, this must be stated explicitly.

## License[imp]

This is a personal coursework project for self-study only. Do not distribute, submit, or use for commercial purposes. This repository is not an official assignment submission.

---
For any issues or questions, feel free to open an issue or discuss.
