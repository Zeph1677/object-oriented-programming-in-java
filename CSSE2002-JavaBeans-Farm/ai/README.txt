==============================
AI Usage Report for CSSE2002-JavaBeans-Farm Project
==============================

Purpose
-------
This report documents the use of GitHub Copilot AI in the CSSE2002-JavaBeans-Farm Java project. The AI was used to:
- Standardize code style and structure
- Resolve Checkstyle warnings
- Add and improve Javadoc comments
- Clarify extends vs implements usage
- Annotate code with targeted REF comments

Actions Taken
-------------
- Identified and listed Checkstyle issues (missing Javadoc, naming violations, etc.)
- Added Javadoc comments to classes, constructors, and methods
- Renamed variables to camelCase for Checkstyle compliance
- Inserted context-specific REF annotations, specifying which tool (GitHub Copilot) performed the annotation and what aspect was clarified
- Provided step-by-step file change descriptions for user review and merging
- Preserved original business logic and structure

Typical Scenarios
-----------------
- Batch addition of Javadoc comments to interfaces, classes, and methods
- Automatic conversion of variable and method names to camelCase
- Generation of context-aware code change suggestions for efficient code review and merging
- Clarification of extends vs implements usage and file/package structure for onboarding

Outcomes
--------
- Improved code standardization, readability, and maintainability
- Reduced manual effort required to resolve Checkstyle warnings
- Ensured consistent code style, aiding team collaboration and future maintenance
- Provided clear documentation and AI traceability for all changes

Recommendations
---------------
- Integrate AI-driven code standardization and fixes into CI pipelines for ongoing quality assurance
- For complex business logic changes, manual review of AI suggestions is recommended to ensure correctness
- Use AI-generated documentation and annotations to accelerate onboarding and code review

Conversation Log
----------------
Below is a record of the AI-assisted conversation and actions taken, including Checkstyle findings, code change requests, and project setup guidance:

1. Main Purpose
This AI was used to assist with Java project code standardization, especially in response to Checkstyle static code analysis feedback, such as auto-completing Javadoc comments and correcting variable naming conventions.

2. Main Actions
- Automatically identified issues reported by Checkstyle (e.g., missing Javadoc, naming violations).
- Made minimal and precise code modifications to specified files as requested by the user, avoiding unrelated changes.
- Used a per-file, step-by-step description format to help the user understand and merge code.
- Preserved original business logic and structure, focusing only on standardization.

3. Typical Scenarios
- Batch addition of Javadoc comments to interfaces, classes, and methods.
- Automatic conversion of variable and method names to camelCase.
- Generation of concise code change suggestions for efficient code review and merging.

4. Outcomes
- Significantly improved code standardization and readability.
- Reduced manual effort required to resolve Checkstyle warnings.
- Ensured consistent code style, aiding team collaboration and future maintenance.

5. Recommendations
- Consider integrating AI-driven code standardization and fixes into CI pipelines.
- For complex business logic changes, manual review of AI suggestions is recommended to ensure correctness.

— This report was generated automatically by GitHub Copilot AI for the CSSE2002-JavaBeans-Farm project.

Checkstyle Findings and Code Change Log
---------------------------------------
Checkstyle found issues in the following files:

Cabbage.java : 5 item(s)
- Missing a Javadoc comment. (12:1) [MissingJavadocType]
- Member name 'ticks_per_stage' must match pattern '^[a-z][a-z0-9][a-zA-Z0-9]$'. (14:17) [MemberName]
- Member name 'growth_state' must match pattern '^[a-z][a-z0-9][a-zA-Z0-9]$'. (16:32) [MemberName]
- Missing a Javadoc comment. (19:5) [MissingJavadocMethod]
- Local variable name 'current_sprite' must match pattern '^a-z?$'. (26:16) [LocalVariableName]

Ore.java : 2 item(s)
- Missing a Javadoc comment. (13:1) [MissingJavadocType]
- Missing a Javadoc comment. (19:5) [MissingJavadocMethod]

Dirt.java : 5 item(s)
- Missing a Javadoc comment. (13:1) [MissingJavadocType]
- Missing a Javadoc comment. (17:5) [MissingJavadocMethod]
- Missing a Javadoc comment. (23:5) [MissingJavadocMethod]
- Missing a Javadoc comment. (27:5) [MissingJavadocMethod]
- Missing a Javadoc comment. (33:5) [MissingJavadocMethod]

Grass.java : 3 item(s)
- Missing a Javadoc comment. (10:1) [MissingJavadocType]
- Missing a Javadoc comment. (11:5) [MissingJavadocMethod]
- Missing a Javadoc comment. (16:5) [MissingJavadocMethod]

OreVein.java : 3 item(s)
- Missing a Javadoc comment. (7:1) [MissingJavadocType]
- Missing a Javadoc comment. (10:5) [MissingJavadocMethod]
- Missing a Javadoc comment. (16:5) [MissingJavadocMethod]

Tile.java : 3 item(s)
- Missing a Javadoc comment. (19:1) [MissingJavadocType]
- Missing a Javadoc comment. (46:5) [MissingJavadocMethod]
- Missing a Javadoc comment. (105:5) [MissingJavadocMethod]

TileFactory.java : 2 item(s)
- Missing a Javadoc comment. (3:1) [MissingJavadocType]
- Missing a Javadoc comment. (4:5) [MissingJavadocMethod]

Water.java : 2 item(s)
- Missing a Javadoc comment. (5:1) [MissingJavadocType]
- Missing a Javadoc comment. (6:5) [MissingJavadocMethod]

Interactable.java : 2 item(s)
- Missing a Javadoc comment. (6:1) [MissingJavadocType]
- Missing a Javadoc comment. (7:5) [MissingJavadocMethod]

Usable.java : 2 item(s)
- Missing a Javadoc comment. (6:1) [MissingJavadocType]
- Missing a Javadoc comment. (7:5) [MissingJavadocMethod]

ChickenFarmer.java : 3 item(s)
- Missing a Javadoc comment. (60:5) [MissingJavadocMethod]
- Missing a Javadoc comment. (86:5) [MissingJavadocMethod]
- Missing a Javadoc comment. (90:5) [MissingJavadocMethod]

Player.java : 4 item(s)
- Missing a Javadoc comment. (3:1) [MissingJavadocType]
- Missing a Javadoc comment. (4:5) [MissingJavadocMethod]
- Missing a Javadoc comment. (6:5) [MissingJavadocMethod]
- Missing a Javadoc comment. (8:5) [MissingJavadocMethod]

PlayerManager.java : 5 item(s)
- Missing a Javadoc comment. (17:1) [MissingJavadocType]
- Missing a Javadoc comment. (37:5) [MissingJavadocMethod]
- Missing a Javadoc comment. (41:5) [MissingJavadocMethod]
- Missing a Javadoc comment. (45:5) [MissingJavadocMethod]
- Missing a Javadoc comment. (83:5) [MissingJavadocMethod]

BeanWorld.java : 1 item(s)
- Missing a Javadoc comment. (18:1) [MissingJavadocType]

World.java : 4 item(s)
- Missing a Javadoc comment. (8:1) [MissingJavadocType]
- Missing a Javadoc comment. (9:5) [MissingJavadocMethod]
- Missing a Javadoc comment. (11:5) [MissingJavadocMethod]
- Missing a Javadoc comment. (13:5) [MissingJavadocMethod]

WorldBuilder.java : 5 item(s)
- Missing a Javadoc comment. (13:1) [MissingJavadocType]
- Missing a Javadoc comment. (15:5) [MissingJavadocMethod]
- Missing a Javadoc comment. (52:5) [MissingJavadocMethod]
- Missing a Javadoc comment. (59:5) [MissingJavadocMethod]
- Missing a Javadoc comment. (63:5) [MissingJavadocMethod]

GameState.java : 2 item(s)
- Missing a Javadoc comment. (25:5) [MissingJavadocMethod]
- Missing a Javadoc comment. (27:5) [MissingJavadocMethod]

JavaBeanGameState.java : 5 item(s)
- Missing a Javadoc comment. (7:1) [MissingJavadocType]
- Missing a Javadoc comment. (12:5) [MissingJavadocMethod]
- Missing a Javadoc comment. (18:5) [MissingJavadocMethod]
- Missing a Javadoc comment. (22:5) [MissingJavadocMethod]
- Missing a Javadoc comment. (26:5) [MissingJavadocMethod]

Project Setup Guidance
---------------------
The following guidance was provided for project setup, file structure, and extends vs implements usage:

Step 1: Create Project
- Create a new Java project in IntelliJ (Java 21)
- Import provided.zip as a project
- Add lib/engine.jar to Project Structure → Libraries
- Run Main.java to verify setup

Step 2: Setup Package Structure
- Ensure all files are in correct folders and have correct package declarations
- Example structure:
  src/
   └── builder/
        ├── JavaBeanFarm.java
        ├── GameState.java
        ├── JavaBeanGameState.java
        ├── player/
        │    ├── Player.java
        │    ├── PlayerManager.java
        │    └── ChickenFarmer.java
        ├── world/
        │    ├── World.java
        │    └── BeanWorld.java
        ├── entities/
        │    ├── Interactable.java
        │    ├── Usable.java
        │    ├── Brutus.java
        │    ├── tiles/
        │    │    ├── Tile.java
        │    │    ├── Dirt.java
        │    │    ├── Grass.java
        │    │    ├── Water.java
        │    │    └── TileFactory.java
        │    └── resources/
        │         ├── Ore.java
        │         └── Cabbage.java
  test/
   └── builder/
        ├── inventory/
        │    └── TinyInventoryTest.java
        └── world/
             └── BeanWorldTest.java

Step 3: Write Classes & Interfaces
- Implement interfaces (Player, etc.) and classes (ChickenFarmer, etc.)
- Use Javadoc for documentation
- Understand extends (inheritance) vs implements (interface implementation)

Extends vs Implements Summary
----------------------------
extends → Inheritance (class-class or interface-interface)
- "is-a" relationship
- Only one class can be extended, multiple interfaces can be extended

implements → Interface implementation (class-interface)
- "must-do" relationship
- Class must implement all interface methods
- Multiple interfaces can be implemented

Testing & Best Practices
------------------------
- Run code after each change
- Write JUnit tests for verification
- Ensure package and file structure matches requirements
- Use AI-generated documentation and annotations for onboarding

— End of AI Usage Report —
