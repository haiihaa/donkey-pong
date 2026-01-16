# Donkey Pong (Object Model)

This repository defines an **object-oriented class structure** for a Donkey Pong game (similar to the in-class example, but more detailed).  
It focuses on **classes, method names, and parameters** (not a full playable game).

## Project Structure

```text
donkey-pong/
  README.md
  src/
    gameObject/
      GameObject.java
      Character.java
      Mario.java
      Gorilla.java
      Cask.java
      Ladder.java
    map/
      Map.java
      Platform.java
```

## Packages / Modules

The code is organized into two packages:

- **Core base types**
  - `GameObject`: common fields + behaviors shared by all game objects
  - `Character`: shared character logic for playable/enemy characters
- **Characters**
  - `Mario`: player character
  - `Gorilla`: enemy that throws casks
- **Hazards / projectiles**
  - `Cask`: barrel/cask thrown by the Gorilla
- **Level / environment**
  - `Map`: contains platforms and ladders; boundary checks
  - `Platform`: surfaces to stand on
  - `Ladder`: climbable objects

## OOP Requirements Demonstrated (Where to Look)

- **Inheritance**
  - `Character extends GameObject`
  - `Mario extends Character`
  - `Gorilla extends Character`
  - `Cask extends GameObject`
  - `Platform extends GameObject`
  - `Ladder extends GameObject`
- **Method overriding**
  - `Mario.update()` overrides `GameObject.update()`
  - `Gorilla.update()` overrides `GameObject.update()`
  - `Cask.update()` overrides `GameObject.update()`
  - `Mario.performAction()` and `Gorilla.performAction()` implement `Character.performAction()`
- **Method overloading (examples)**
  - `Character.move(String direction)` and `Character.move(int deltaX, int deltaY)`
  - `Mario.jump()` and `Mario.jump(int jumpHeight)`
  - `Gorilla.throwCask()`, `Gorilla.throwCask(int throwSpeed)`, `Gorilla.throwCask(int numberOfCasks, int throwSpeed)`
  - `Map.isWithinBounds(int x, int y)` and `Map.isWithinBounds(GameObject gameObject)`

## How to Compile and Run (Command Line)

### Requirements

- **Java JDK 8+** installed
- `javac` and `java` available in your PATH

### Verify Compilation

**Method 1: Using IDE (Recommended)**
- Open the project in your IDE (IntelliJ IDEA, Eclipse, VS Code with Java extensions)
- The IDE will automatically detect and report compilation errors
- Look for red underlines or error markers in the editor
- Check the "Problems" or "Errors" panel

**Method 2: Using Command Line Compiler**

From the repository root:

```powershell
# Create output directory
mkdir out -Force

# Compile all Java files (preserving package structure)
javac -d out src\gameObject\*.java src\map\*.java
```

If compilation succeeds, you'll see no output and `.class` files will be created in the `out/` directory.

**Method 3: Check for Linter Errors**
- Most IDEs have built-in linters that check for compilation errors
- Look for error indicators in your IDE's error panel
- All files should show no compilation errors

### Current Status

✅ **All files have proper package declarations**
- `gameObject` package: GameObject, Character, Mario, Gorilla, Cask, Ladder
- `map` package: Map, Platform

✅ **All imports are correct**
- Cross-package imports use fully qualified names (e.g., `import gameObject.GameObject;`)

✅ **No linter/compilation errors detected**

### Run (Optional)

This repo does not include a full `main` game loop yet. If you want to quickly verify compilation and basic object creation, add a small driver class like `Main.java` with a `public static void main(String[] args)` and then run:

```powershell
java -cp out Main
```

## Notes on Naming Conventions

- **Classes** use **PascalCase** (e.g., `GameObject`, `Mario`)
- **Methods/fields** use **camelCase** (e.g., `performAction`, `throwInterval`)
- **Getters/Setters** follow Java conventions (e.g., `getX()`, `setX(int x)`, `isVisible()`)
