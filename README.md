# Object-Oriented Programming in Java

This repository contains CSSE2002 assignment work organised by assignment number.  
Assignment folders follow the `CSSE2002-A<number>` naming format.  
The recommended reading and exploration order is **A1 -> A2**.

## Assignment Roadmap (A1 to A2)

### A1 - JavaBeans Farm

Directory: [CSSE2002-A1/](CSSE2002-A1/)

Main program:
- `src/Main.java` - entry point for the JavaBeans Farm game.

Main implementation areas:
- `src/` - Java source code for game state, world, player, inventory, entities, and UI.
- `test/` - JUnit 4 tests for assignment components.
- `resources/` - map and pixel-art resources used by the provided engine.
- `lib/engine.jar` - provided game engine library.

Assignment materials:
- `0_AsmFile/ass1.txt` - assignment specification text.
- `0_AsmFile/ass1.pdf` - assignment specification PDF.

Start here for:
- Java package structure and assignment-style project layout
- tile-based world modelling
- inventory and resource interaction logic
- JUnit 4 tests around core game behaviour

More details:
- [CSSE2002-A1/README.md](CSSE2002-A1/README.md)
- [CSSE2002-A1/0_AsmFile/ass1.txt](CSSE2002-A1/0_AsmFile/ass1.txt)

Build inside the folder:

```sh
javac -cp "lib/engine.jar;lib/junit-4.13.1.jar;lib/hamcrest-core-1.3.jar" -d out src/**/*.java
```

Run inside the folder:

```sh
java -cp "out;lib/engine.jar" Main
```

### A2 - JavaBeanFarm Extension and Refactoring

Directory: [CSSE2002-A2/](CSSE2002-A2/)

Main program:
- `src/Main.java` - entry point for the extended JavaBeans Farm project.

Main implementation areas:
- `src/` - Java source code for the extended game implementation.
- `test/` - unit and scenario tests for entities, spawners, world loading, and simulations.
- `resources/` - art files and test maps used by the assignment.
- `lib/engine.jar` - provided game engine library.

Assignment materials:
- `demo/` - provided demo materials, including `task.pdf` and `provided.zip`.
- `ai/README.txt` - generative AI usage notes.

Start here for:
- NPC and enemy behaviour
- spawner and entity management
- scenario-driven testing
- refactoring and maintainability improvements

More details:
- [CSSE2002-A2/README.md](CSSE2002-A2/README.md)
- [CSSE2002-A2/demo/task.pdf](CSSE2002-A2/demo/task.pdf)

Build inside the folder:

```sh
javac -cp "lib/engine.jar" -d out src/**/*.java
```

Run inside the folder:

```sh
java -cp "out;lib/engine.jar" Main
```

## Repository Notes

- Each assignment is self-contained and should be built/tested in its own directory.
- There is currently no single root-level build target.
- The Git history from both original assignment repositories has been imported.
- Generated output, IDE metadata, and submission archives are not kept in the current tree.
- The current `main` branch is ready to connect to a new GitHub remote and push.
