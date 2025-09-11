# JavaBeans Farm

JavaBeans Farm is a pixel-style farming and mining game developed for the CSSE2002 Assignment 1 at The University of Queensland. The player controls a chicken farmer, interacts with a tile-based world, grows crops, mines ores, and manages an inventory.

## Features

- **Player Control**: Move the chicken farmer using WASD keys.
- **World System**: Tile-based world loaded from a map file, supporting grass, dirt, water, ore veins, and more.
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
├── ai/                 # AI usage declaration and logs
├── bundle.sh/bat       # Submission packaging scripts
├── README.md           # Project documentation
└── ...
```

## Getting Started

### Prerequisites

- Java 21
- [engine.jar](lib/engine.jar) (provided)
- JUnit 4.13.1 and Hamcrest 1.3 (provided for testing)

### Build & Run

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

Or use `bundle.sh` (Linux/macOS) or `bundle.bat` (Windows) to package for submission.

## Key Classes

- [`Main`](src/Main.java): Game entry point.
- [`JavaBeanFarm`](src/builder/JavaBeanFarm.java): Main game controller.
- [`BeanWorld`](src/builder/world/BeanWorld.java): Tile-based world implementation.
- [`PlayerManager`](src/builder/player/PlayerManager.java): Handles player movement and interaction.
- [`TinyInventory`](src/builder/inventory/TinyInventory.java): Inventory implementation.
- [`Dirt`](src/builder/entities/tiles/Dirt.java), [`Grass`](src/builder/entities/tiles/Grass.java), [`OreVein`](src/builder/entities/tiles/OreVein.java), [`Water`](src/builder/entities/tiles/Water.java): Tile types.
- [`Cabbage`](src/builder/entities/resources/Cabbage.java), [`Ore`](src/builder/entities/resources/Ore.java): Resource entities.

## Testing

JUnit 4 tests are provided for:
- [`TinyInventory`](test/builder/inventory/TinyInventoryTest.java)
- [`BeanWorld`](test/builder/world/BeanWorldTest.java)

These tests check for correct and incorrect implementations as required by the assignment.

## AI Usage

See [ai/README.txt](ai/README.txt) for the declaration and documentation of any generative AI usage, as required by the assignment specification.

## Submission

- Use `bundle.sh` or `bundle.bat` to create `submission.zip` for Gradescope.
- Ensure your submission includes only the required files and follows the directory structure.
- See [ass1.txt](ass1.txt) for full assignment details and requirements.

## License

This project is for educational purposes as part of CSSE2002 at UQ. Do not distribute.

---
For any issues or questions, please refer to the assignment specification or contact course staff.