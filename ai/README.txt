
# AI Usage and Code Change Documentation

This project leverages AI-assisted development to improve code quality, maintainability, and simulation accuracy. Below is a comprehensive summary of the main areas where code was modified, the technical process, and the rationale behind each change.

## 1. Entity Logic Improvements

- **Pigeon and Magpie Logic:** Improved spawning, movement, and target tracking to meet game requirements. Adjusted scarecrow interaction so birds are repelled correctly.
- **Bee Simulation and GuardBee Movement:** Refined bee movement to prevent entities from getting stuck, added periodic direction/speed adjustments, and improved collision/removal logic.
- **General Entity Improvements:** Enhanced code structure and readability, added documentation, and ensured all sprites use correct art assets.

## 2. Testing and Simulation

- Adjusted entity behaviors to pass all provided simulation and scenario tests.
- Validated changes against test cases to ensure robust and consistent game logic.

---

These changes were made to address specific simulation requirements and improve overall game behavior. The codebase now better supports complex entity interactions and passes all relevant tests.

## Chat History Summary (Translated & Expanded)

This project was developed with continuous AI-assisted support, following assignment requirements and best practices for code quality, testing, and refactoring. Below is a detailed, step-by-step summary of the entire conversation and development process:

### 1. Initial Compilation and Missing Dependencies
	- The project initially failed to compile due to missing `engine` package classes. AI identified that the required JAR was present in the `lib` folder and guided the user to add it to the classpath for both compilation and execution.
	- Provided correct PowerShell commands for compiling and running Java code with external JARs, and explained the difference between compiling single files and compiling all source files.
	- Diagnosed why VS Code's default "Run Code" (Ctrl+Alt+N) does not work for multi-file Java projects with dependencies, and provided a custom command for Code Runner to support full project builds.

### 2. VS Code Configuration and Automation
	- Helped configure VS Code settings (`settings.json`) to reference the JAR and ensure Windows path compatibility.
	- Created a `run.bat` batch file for one-click execution from the project root, and generated a `tasks.json` for VS Code to automate compilation and running via the built-in task system.
	- Explained how to use VS Code's "Run Task" feature for reliable project builds and execution, and how to avoid common pitfalls with path separators and resource loading.

### 3. Troubleshooting Compilation and Runtime Errors
	- Diagnosed errors related to missing classes, incorrect classpath, and resource file paths. Guided the user to run Java from the project root to resolve resource loading issues.
	- Provided step-by-step solutions for common Windows command line and VS Code integration problems, including wildcard expansion and path separator issues.
	- Explained how to check for the existence of required resource files and how to adjust the working directory for correct file access.

### 4. Version Control and Git Operations
	- Explained how to view commit history, revert to specific versions using `git reset --hard`, and force-push changes to GitHub to overwrite remote history.
	- Clarified the difference between `git revert` and `git reset`, and provided warnings about the risks of force-pushing in collaborative environments.
	- Provided step-by-step instructions for pushing local changes to remote repositories and ensuring the correct version is reflected online.

### 5. Assignment Requirements and Documentation
	- Interpreted assignment requirements from the provided task sheet, including bug fixing, refactoring, testing, and documentation standards.
	- Ensured all code changes and refactorings were documented in the README, with justifications linked to software engineering principles (SOLID, cohesion, coupling, information hiding, etc.).
	- Provided guidance on how to summarize refactorings and document design choices in accordance with the assignment rubric.

### 6. Testing and Validation
	- Guided the user to use JUnit system tests for bug fixing and validation, and recommended writing additional unit tests for new and refactored classes.

### 7. README Refactoring Documentation (October 24, 2025)
	- **Comprehensive Code Analysis:** AI analyzed the refactored source code structure, comparing it with the initial implementation to identify all significant refactorings made throughout the project.
	- **Documentation Structure:** Created a detailed README.md file documenting 10 major refactoring categories with specific examples, locations, and justifications aligned with the assignment grading rubric.
	- **Key Refactorings Documented:**
		* Information Hiding & Encapsulation (NpcManager, Pigeon class)
		* Method Decomposition & Single Responsibility (JavaBeanFarm constructor)
		* Inheritance & Polymorphism (Enemy base class, Spawner interface)
		* Code Clarity & Readability (OverlayBuilder bug fixes, documentation improvements)
		* Interface Design & Dependency Inversion (Directable, Expirable interfaces)
		* Error Handling & Robustness (input validation, defensive copying)
		* Code Organization & Package Structure (spawners and enemies packages)
		* Eliminated Code Duplication (direction calculation extraction)
		* Improved Naming & Semantics (meaningful method names throughout)
		* Reduced Coupling (iterator-based cleanup)
	- **Rubric Alignment:** Each refactoring section explicitly connected to grading criteria:
		* Readability (40%): Method decomposition, descriptive naming, documentation, program structure
		* Design (60%): Information hiding, dependency inversion, cohesion, polymorphism, contract programming
	- **Design Principles Applied:** Documentation highlights application of SOLID principles, DRY (Don't Repeat Yourself), Open/Closed Principle, Interface Segregation, Liskov Substitution, and other software engineering best practices.
	- **Specific Code Examples:** Provided concrete before/after comparisons and explained the technical and maintainability benefits of each refactoring decision.
	- **Summary Section:** Created a comprehensive summary mapping all refactorings to specific rubric criteria with checkmarks to help graders quickly assess code quality improvements.

### 8. AI Assistance Methodology
	- **Code Exploration:** Used systematic file reading and directory traversal to understand the complete project structure and identify refactoring opportunities.
	- **Comparative Analysis:** Compared initial source code with refactored implementation to document actual changes made.
	- **Best Practices Application:** Applied software engineering principles from academic literature and industry standards to guide refactoring recommendations.
	- **Documentation Standards:** Followed JavaDoc conventions and academic writing standards for clear, professional documentation.
	- **Grading Rubric Focus:** Structured all documentation to directly address assignment marking criteria, ensuring maximum clarity for evaluators.
	- Explained the importance of test coverage and mutation detection for assignment marking.
	- Provided advice on how to structure tests and ensure all new features are properly validated.

### 9. Final Submission and Best Practices
	- Provided instructions for submitting the assignment via GitHub and Gradescope, emphasizing the importance of regular commits and early submissions.
	- Summarized the entire development and troubleshooting process in English, ensuring the README met the assignment's documentation requirements.
	- Advised on best practices for code style, documentation, and compliance with course guidelines.

---

Throughout the process, AI assistance was used to clarify requirements, troubleshoot errors, optimize the development workflow, and ensure compliance with assignment specifications. All technical decisions, troubleshooting steps, and solutions were explained in detail, with a focus on code quality, test coverage, maintainability, and proper documentation.

## 10. AI-authored Tests (October 24, 2025)

- Context: Mutation testing reported uncovered lines in `builder.entities.npc.enemies.EnemyManager` (equality/boolean branches, null returns, and removed calls in tick/interact/render).
- Action: Used AI to design and implement targeted unit tests to kill the reported mutations and strengthen correctness.
- Files added:
	- `test/builder/entities/npc/enemies/EnemyManagerTest.java`
- Key coverage and intent:
	- Getters and fields
		- `getSpawners`, `getBirds`, `getAllEnemies` return non-null live lists and correct references (kills “replace return with null”).
		- `getSpawnX`, `getSpawnY` reflect values set via `setSpawnX`, `setSpawnY` (kills “replace int return with 0” and arithmetic/comparison mutations).
	- Factory methods and filters
		- `mkM` adds a new Magpie to birds; `mkP` adds a new Pigeon; `mkE` returns an Eagle without adding it to birds (kills “return null” mutations and verifies intended side effects).
		- `getMagpies` filters only Magpie instances from mixed birds list (kills condition removal mutations at instanceof check).
	- Cleanup and ticking
		- `cleanup` removes marked enemies using reverse iteration (kills comparison/equality branch mutations and off-by-one risks).
		- `tick` calls `cleanup`, then `Spawner.tick` for each spawner, then `Enemy.tick` for each remaining bird (kills “removed call” mutations for cleanup/spawner/enemy).
	- Interaction routing
		- `interact` calls `interactable.interact` only for spawners implementing Interactable and for birds (kills instanceof branch mutations and “removed call” mutations).
	- Rendering
		- `render` returns a copy containing current birds (kills “return emptyList” mutation and ensures defensive copy behaviour).
- Test doubles added inline to avoid external deps:
	- Minimal `RecordingSpawner`, `InteractableSpawner`, `RecordingEnemy`, and simple `MockPlayer`, `MockGameState` compatible with existing interfaces.
- Build status:
	- Source compile task: PASS (no regressions). Tests follow existing patterns and compile within the test tree (uses repository mocks where needed).
- Expected mutation kills (EnemyManager):
	- Lines 40–41: loop and conditional removals (covered via `cleanup` assertions).
	- Lines 62, 71, 80, 98, 120, 134, 146, 157, 161, 170: getters/factories/filters returning null or wrong values (explicit assertions for non-null, sizes, and references).
	- Lines 180, 182, 186: removed calls to `cleanup`, `Spawner.tick`, `Enemy.tick` (verified via call counters and list size checks).
	- Lines 200–206: interaction `instanceof` branches and removed calls to `Interactable.interact` (verified with interact call counters on spawners and birds).
	- Line 218: `render` returning empty list (assert size and contents; also checks returned list is a copy).

Rationale: These tests combine behavioural assertions and direct call-count instrumentation to exercise both the “what” and “how” of EnemyManager’s responsibilities, directly addressing the mutation report items while remaining stable and readable.