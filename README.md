# JavaBeanFarm Refactoring Report

## Overview
This document outlines the refactorings applied to the JavaBeanFarm codebase to improve code quality, maintainability, and extensibility. All refactorings maintain the behavior specified by the system tests while improving the internal structure of the code.

---

## SOLID Principles

### S - Single Responsibility Principle
Many classes and methods were refactored to have a single, well-defined responsibility. For example:
- The `JavaBeanFarm` constructor was decomposed into multiple methods, each handling a specific aspect of initialization (e.g., `buildWorld`, `setupSpawners`).
- The `Enemy` class was introduced to encapsulate common behavior for all enemies, reducing the responsibility of individual enemy classes.

### O - Open/Closed Principle
The code is designed to be open for extension but closed for modification. Notable examples include:
- The introduction of the `Spawner` interface allows new spawner types to be added with minimal changes to existing code.
- The `Enemy` base class can be extended by new enemy types, which can provide specific behavior while inheriting common functionality.

### L - Liskov Substitution Principle
Refactorings were made to ensure that derived classes can be substituted for their base classes without affecting the program's correctness. For instance:
- All bird enemies (Pigeon, Eagle, Magpie) extend the new `Enemy` base class, ensuring they can be treated as generic enemies.

### I - Interface Segregation Principle
Interfaces were introduced or improved to ensure that no client is forced to depend on methods it does not use. For example:
- The `Directable` interface defines a clear contract for entities that can be directed, without forcing non-directable entities to implement unnecessary methods.
- The `Spawner` interface standardizes spawner behavior, allowing for polymorphic handling of different spawner types.

### D - Dependency Inversion Principle
High-level modules now depend on abstractions rather than concrete implementations. This is evident in:
- The `Spawner` and `Directable` interfaces, which decouple entity behavior from specific implementations.
- The use of unmodifiable collections and defensive copying to protect internal state.

---

## 1. Information Hiding & Encapsulation

### 1.1 Protected Member Variables in NpcManager
**Location:** `builder.entities.npc.NpcManager`

**Changes:**
- Changed `public final ArrayList<Npc> npcs` to `private final List<Npc> npcs`
- Added `getNpcs()` method returning an unmodifiable view
- Added `getInteractables()` method returning an unmodifiable view

**Justification:**
The original implementation exposed the internal collection directly, violating information hiding principles. This allowed external code to bypass the manager's control and directly modify the collection. By making the list private and providing controlled access through unmodifiable views, we:
- Prevent external code from corrupting internal state
- Enable future changes to the internal representation without breaking client code
- Follow the principle of least privilege

**Design Impact:** Supports the Open/Closed Principle - the class is open for extension but closed for modification.

---

### 1.2 Encapsulation in Pigeon Class
**Location:** `builder.entities.npc.enemies.Pigeon`

**Changes:**
- Changed `public Boolean attacking` to `private Boolean attacking`
- Added `isAttacking()` getter method
- Added `setAttacking(boolean)` setter method
- Added comprehensive Javadoc documentation

**Justification:**
Public fields expose implementation details and prevent validation or future behavior changes. By encapsulating the `attacking` field:
- We can add validation logic in the setter if needed
- The class maintains control over its state
- Follows standard JavaBean conventions
- Improves readability with meaningful method names

---

## 2. Method Decomposition & Single Responsibility

### 2.1 JavaBeanFarm Constructor Refactoring
**Location:** `builder.JavaBeanFarm`

**Changes:**
Decomposed the large constructor into focused helper methods:
- `buildWorld(Dimensions, Reader)` - Creates the world
- `buildInventory(PlayerDetails)` - Sets up inventory
- `buildOverlays(Dimensions)` - Configures UI overlays
- `setupSpawners(String)` - Initializes enemy spawners
- `preplantCabbages(String, Dimensions)` - Places initial cabbages
- `readAllReader(Reader)` - Reads file contents

**Justification:**
The original constructor contained excessive logic (100+ lines), violating the Single Responsibility Principle. Each helper method now has a clear, singular purpose:
- Easier to understand each initialization step
- Simpler to test individual components
- Reduces cognitive load when reading the code
- Enables reuse of initialization logic

**Design Impact:** Improves cohesion by grouping related operations and reducing method complexity.

---

## 3. Inheritance & Polymorphism

### 3.1 Enemy Base Class Introduction
**Location:** `builder.entities.npc.enemies.Enemy`

**Changes:**
- Created abstract `Enemy` class extending `Npc`
- Moved common spawn position tracking to base class (`spawnX`, `spawnY`)
- Extracted shared direction calculation methods:
  - `calculateDirectionTo(HasPosition target)`
  - `calculateDirectionTo(int targetX, int targetY)`
- All bird enemies (Pigeon, Eagle, Magpie) now extend `Enemy`

**Justification:**
All bird enemies duplicated code for tracking spawn positions and calculating directions. By introducing a common base class:
- Eliminates code duplication across Pigeon, Eagle, and Magpie
- Provides a clear abstraction for all enemy entities
- Makes it easier to add new enemy types in the future
- Follows DRY (Don't Repeat Yourself) principle

**Design Impact:** Enhances extensibility - new enemy types can inherit common behavior while customizing specific actions.

---

### 3.2 Spawner Interface Introduction
**Location:** `builder.entities.npc.spawners.Spawner`

**Changes:**
- Created `Spawner` interface defining common spawner behavior
- All spawner implementations (EagleSpawner, PigeonSpawner, MagpieSpawner, BeeHiveSpawner, ScarecrowSpawner) implement this interface
- Standardized methods: `getTimer()`, `getX()`, `setX()`, `getY()`, `setY()`, `tick()`

**Justification:**
Without a common interface, spawner management was inconsistent and tightly coupled to specific implementations. The interface provides:
- A clear contract for all spawner types
- Enables polymorphic handling of different spawner types
- Supports dependency inversion - high-level code depends on the abstraction
- Facilitates adding new spawner types without modifying existing code

**Design Impact:** Demonstrates Interface Segregation Principle and enables polymorphic behavior.

---

## 4. Code Clarity & Readability

### 4.1 OverlayBuilder Refactoring
**Location:** `builder.world.OverlayBuilder`

**Changes:**
- Fixed critical loop bug: changed `for (int i = 0; i < contents.length(); i++)` to `for (int i = 0; i < lines.length; i++)`
- Improved line splitting: `split("\\r?\\n|\\r")` to handle different line ending formats
- Changed case conversion from `toLowerCase()` to `toLowerCase().trim()` for consistency
- Enhanced file validation: improved error message in `load()` method
- Added comprehensive method-level Javadoc documentation
- Extracted parsing logic into well-named methods

**Justification:**
The original code contained a critical bug (looping over content length instead of line count) and poor readability. Improvements include:
- **Bug Fix:** Prevents ArrayIndexOutOfBoundsException
- **Cross-platform compatibility:** Handles Windows (CRLF) and Unix (LF) line endings
- **Clarity:** Each method has a single, well-documented purpose
- **Defensive programming:** Better input validation and error messages

---

### 4.2 Documentation Improvements
**Location:** Throughout `builder.entities.npc` and `builder.world`

**Changes:**
- Added comprehensive class-level Javadoc with purpose and usage
- Documented all public methods with @param and @return tags
- Documented preconditions, postconditions, and invariants where applicable
- Added usage examples in complex interfaces (e.g., `Spawner`, `Directable`)

**Justification:**
Clear documentation is essential for maintainability and extensibility:
- New developers can understand code purpose quickly
- Clarifies expected behavior and constraints
- Reduces need to read implementation details
- Supports contract programming principles

---

## 5. Interface Design & Dependency Inversion

### 5.1 Directable Interface
**Location:** `builder.entities.npc.Directable`

**Changes:**
- Created interface for entities that can be directed
- Methods: `getDirection()`, `setDirection(int)`, `move()`
- Implemented by `Npc` class and all subclasses

**Justification:**
Separating directional movement into an interface:
- Allows non-NPC entities to be directable in the future
- Clarifies the contract for movement-capable entities
- Enables polymorphic handling of any directable entity
- Supports composition over inheritance patterns

**Design Impact:** Increases flexibility by allowing any entity to implement directional movement without inheriting from Npc.

---

### 5.2 Expirable Interface Documentation
**Location:** `builder.entities.npc.Expirable`

**Changes:**
- Enhanced Javadoc with clear purpose statement
- Documented timer lifecycle expectations
- Added @param and @return tags

**Justification:**
The interface lacked documentation, making it unclear how and when to use it. Improvements:
- Clarifies that implementing entities will expire after a timer
- Documents the contract for lifespan management
- Makes the interface self-documenting

---

## 6. Error Handling & Robustness

### 6.1 Input Validation in Npc
**Location:** `builder.entities.npc.Npc`

**Changes:**
- Added validation in `setSpeed(double speed)`: throws `IllegalArgumentException` if speed < 0
- Improved direction normalization in `setDirection(int direction)`: handles negative values correctly

**Justification:**
The original code lacked input validation, potentially allowing invalid states:
- Prevents negative speed values that would break movement logic
- Ensures direction is always in valid range (0-359)
- Follows fail-fast principle
- Documents preconditions explicitly

---

### 6.2 Defensive Copying in Collections
**Location:** `builder.entities.npc.NpcManager`, `builder.entities.npc.enemies.EnemyManager`

**Changes:**
- Return unmodifiable collections from getter methods
- Use `Collections.unmodifiableList()` to prevent external modification

**Justification:**
Returning mutable collections allows external code to bypass the manager's control:
- Prevents accidental or malicious modification of internal state
- Maintains class invariants
- Follows principle of least surprise
- Common security best practice

---

## 7. Code Organization & Package Structure

### 7.1 Spawners Package Organization
**Location:** `builder.entities.npc.spawners`

**Changes:**
- Created dedicated `spawners` package
- Moved all spawner classes to this package
- Clear separation from enemy entities

**Justification:**
Better package organization improves maintainability:
- Groups related functionality together
- Makes it easier to locate spawner implementations
- Reduces cognitive load when navigating codebase
- Follows standard Java package conventions

---

### 7.2 Enemies Package Organization
**Location:** `builder.entities.npc.enemies`

**Changes:**
- Created dedicated `enemies` package
- Separated enemy entities from other NPCs
- Added `EnemyManager` for coordinating enemy behavior

**Justification:**
Clear separation of concerns:
- Enemies have different behavior patterns than friendly NPCs
- Makes it obvious which entities are hostile
- Enables different management strategies for enemies vs. NPCs
- Improves code navigability

---

## 8. Eliminated Code Duplication

### 8.1 Direction Calculation Extraction
**Location:** `builder.entities.npc.enemies.Enemy`

**Changes:**
- Created `calculateDirectionTo(HasPosition)` method
- Created `calculateDirectionTo(int, int)` overload
- Used by Pigeon, Eagle, and Magpie

**Justification:**
All bird enemies calculated direction using identical logic:
```java
Math.toDegrees(Math.atan2(deltaY, deltaX))
```
By extracting to a shared method:
- Eliminates duplication across three classes
- Single point of change if calculation needs adjustment
- More readable - method name clarifies intent
- Reduces maintenance burden

---

## 9. Improved Naming & Semantics

### 9.1 Meaningful Method Names
**Changes across codebase:**
- `trySpawnEagle()`, `trySpawnPigeon()`, etc. - clearly indicates conditional spawning
- `calculateDirectionTo()` - describes what the method computes
- `isAttacking()` - boolean method follows JavaBean naming convention
- `getInteractables()` - describes returned type clearly

**Justification:**
Good naming reduces the need for comments and improves comprehension:
- Self-documenting code is easier to maintain
- Reduces cognitive load for developers
- Follows Java naming conventions
- Makes code more scannable

---

## 10. Reduced Coupling

### 10.1 Iterator-based Cleanup
**Location:** `builder.entities.npc.NpcManager`

**Changes:**
- Changed cleanup to use `removeIf()` predicate: `npcs.removeIf(Npc::isMarkedForRemoval)`
- Removed manual index manipulation

**Justification:**
The original code used manual index manipulation which is error-prone:
- More concise and expressive
- Eliminates off-by-one errors
- Uses Java 8+ features appropriately
- Clearer intent

---

## Summary

The refactorings applied to this codebase significantly improve its quality across multiple dimensions:

**Readability (40%):**
- ✓ Methods decomposed into small, focused units
- ✓ Descriptive naming throughout
- ✓ Comprehensive documentation added
- ✓ Clear program structure with appropriate control flow

**Design (60%):**
- ✓ Information hiding enforced through encapsulation
- ✓ Dependency inversion via interfaces (Spawner, Directable)
- ✓ High cohesion - each class has a clear purpose
- ✓ Effective polymorphism without Liskov substitution violations
- ✓ Contract programming with documented invariants and pre/postconditions

All refactorings maintain the system test specifications while making the code more maintainable, extensible, and understandable. The application of SOLID principles throughout creates a flexible architecture that can accommodate future enhancements with minimal modification to existing code.

## REF: AI Assistance Statement

This refactoring report and some analysis content were generated with the assistance of AI tools (such as GitHub Copilot). AI contributed in the following areas:
- Generation of initial refactoring suggestions and documentation drafts
- Optimization of code naming, comments, and documentation
- Code standard checks and identification of potential issues

All suggestions were reviewed and adjusted by developers to ensure they meet the actual project requirements and system test specifications. 
AI assistance improved the systematic nature and quality of the documentation, but final decisions and modifications were made by the development team.
