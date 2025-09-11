# JavaBeans Farm

JavaBeans Farm is a pixel-art farming and mining game I developed for self-study and experimentation as part of the CSSE2002 course at The University of Queensland. The player controls a chicken farmer, interacts with a tile-based world, grows crops, mines ores, and manages an inventory. This project is not an official submission, but a personal learning project.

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

## License

This is a personal coursework project for self-study only.

---
For any issues or questions, feel free to open an issue or discuss.
