PROJECT OVERVIEW AND AI USAGE

This project uses AI-assisted development to improve code quality, maintainability, and simulation accuracy. The following sections summarize the main areas of code modification, technical process, and rationale.

ENTITY LOGIC IMPROVEMENTS

1. Pigeon and Magpie logic improved for spawning, movement, and target tracking.
2. Scarecrow interaction adjusted so birds are repelled correctly.
3. Bee simulation and GuardBee movement refined to prevent entities from getting stuck, with periodic direction and speed adjustments, and improved collision and removal logic.
4. General entity improvements include enhanced code structure, readability, documentation, and correct art asset usage.

TESTING AND SIMULATION

1. Entity behaviors adjusted to pass all provided simulation and scenario tests.
2. Changes validated against test cases to ensure robust and consistent game logic.
3. The codebase now better supports complex entity interactions and passes all relevant tests.

DEVELOPMENT AND TROUBLESHOOTING SUMMARY

1. Initial Compilation and Missing Dependencies
   a. Identified missing engine package classes and guided classpath setup.
   b. Provided PowerShell commands for compiling and running Java code with external JARs.
   c. Diagnosed VS Code integration issues and provided custom build/run commands.
2. VS Code Configuration and Automation
   a. Configured settings for JAR reference and Windows path compatibility.
   b. Created batch files and tasks for automated compilation and execution.
3. Troubleshooting Compilation and Runtime Errors
   a. Diagnosed errors related to missing classes, classpath, and resource file paths.
   b. Provided solutions for command line and VS Code integration problems.
   c. Guided resource file existence checks and working directory adjustments.
4. Version Control and Git Operations
   a. Explained commit history, version reverts, and force-push procedures.
   b. Clarified git revert vs. git reset and provided best practices for collaboration.
   c. Provided instructions for pushing changes and ensuring correct remote versions.
5. Assignment Requirements and Documentation
   a. Interpreted requirements for bug fixing, refactoring, testing, and documentation.
   b. Documented code changes and refactorings with justifications linked to software engineering principles.
   c. Provided guidance for summarizing refactorings and documenting design choices.
6. Testing and Validation
   a. Guided use of JUnit system tests for bug fixing and validation.
   b. Recommended writing additional unit tests for new and refactored classes.

REFACTORING DOCUMENTATION

1. Comprehensive code analysis performed by AI, comparing refactored and initial source code.
2. Major refactoring categories documented with examples, locations, and justifications:
   a. Information hiding and encapsulation
   b. Method decomposition and single responsibility
   c. Inheritance and polymorphism
   d. Code clarity and readability
   e. Interface design and dependency inversion
   f. Error handling and robustness
   g. Code organization and package structure
   h. Elimination of code duplication
   i. Improved naming and semantics
   j. Reduced coupling
3. Each refactoring section connected to grading criteria for readability and design.
4. Design principles applied: SOLID, DRY, Open/Closed Principle, Interface Segregation, Liskov Substitution, and other best practices.
5. Provided before/after code comparisons and explained technical and maintainability benefits.
6. Summary section maps refactorings to rubric criteria for grading clarity.

AI ASSISTANCE METHODOLOGY

1. Systematic file reading and directory traversal to understand project structure and identify refactoring opportunities.
2. Comparative analysis between initial and refactored code to document changes.
3. Application of software engineering principles from academic literature and industry standards.
4. Use of JavaDoc conventions and academic writing standards for documentation.
5. Documentation structured to address assignment marking criteria.
6. Emphasis on test coverage and mutation detection for assignment marking.
7. Advice on structuring tests and validating new features.

FINAL SUBMISSION AND BEST PRACTICES

1. Instructions for submitting via GitHub and Gradescope, emphasizing regular commits and early submissions.
2. Summary of development and troubleshooting process in English, ensuring documentation requirements are met.
3. Advice on code style, documentation, and compliance with course guidelines.

AI-AUTHORED TESTS AND COVERAGE

1. Mutation testing reported uncovered lines in builder.entities.npc.enemies.EnemyManager (equality/boolean branches, null returns, removed calls in tick, interact, render).
2. AI designed and implemented targeted unit tests to address reported mutations and strengthen correctness.
3. File added: test/builder/entities/npc/enemies/EnemyManagerTest.java
4. Key coverage and intent:
   a. Getters and fields: getSpawners, getBirds, getAllEnemies, getSpawnX, getSpawnY
   b. Factory methods and filters: mkM, mkP, mkE, getMagpies
   c. Cleanup and ticking: cleanup, tick
   d. Interaction routing: interact
   e. Rendering: render
5. Test doubles added inline to avoid external dependencies.
6. Source compile task passed with no regressions; tests follow existing patterns and compile within the test tree.
7. Expected mutation kills include loop and conditional removals, null/wrong value returns, removed calls, and empty render.
8. Tests combine behavioral assertions and call-count instrumentation to exercise both the what and how of EnemyManager responsibilities.

BRIEF SUMMARY OF AI-ASSISTED TESTS

1. AI assisted in writing and refining unit tests where mutation testing revealed gaps, focusing on enemy management and spawner behavior.
2. Representative files:
   a. test/builder/entities/npc/enemies/EnemyManagerTest.java: covers list accessors, spawn coordinates, factory methods, filtering, cleanup, tick, interact, render
   b. test/builder/entities/npc/spawners/MagpieSpawnerTest.java: added assertions for MockPlayer and verified spawn coordinate propagation
3. Outcome: Improved detection of typical mutations and strengthened regression safety for core enemy flows without over-specifying implementation details.
