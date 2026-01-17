# Donkey Pong (Object Model)

This repository defines an **object-oriented class structure** for a Donkey Pong game (similar to the in-class example, but more detailed).  
It focuses on **classes, method names, and parameters** (not a full playable game).

## Project Structure

```text
donkey-pong/
  README.md
  src/
    GameController.java
    gameobject/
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

The code is organized into two packages plus a main controller class:

### `gameobject` Package

Contains all game object classes:

- **Core base types**
  - `GameObject`: common fields + behaviors shared by all game objects
  - `Character`: abstract base class with shared character logic for playable/enemy characters
- **Characters**
  - `Mario`: player character with jumping, movement, and item collection capabilities
  - `Gorilla`: enemy character that throws casks
- **Hazards / projectiles**
  - `Cask`: barrel/cask thrown by the Gorilla with rolling and falling mechanics
- **Environment objects**
  - `Ladder`: climbable objects that connect platforms

### `map` Package

Contains level/map-related classes:

- **Level / environment**
  - `Map`: manages the game level with platforms, ladders, and boundary checks
  - `Platform`: solid surfaces that characters and objects can stand on

### Main Controller

- `GameController`: entry point with `main` method that demonstrates all classes and their significant methods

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

## How to Compile and Run

### Requirements

- **Java JDK 8+** installed
- `javac` and `java` available in your PATH

### Compile and Run Using GameController Main Method

The project includes a `GameController` class with a `main` method that demonstrates all classes and their significant methods.

**Method 1: Using IDE (Recommended)**
- Open the project in your IDE (IntelliJ IDEA, Eclipse, VS Code with Java extensions)
- Navigate to `src/GameController.java`
- Right-click on the file and select "Run" or click the green play button next to the `main` method
- The IDE will automatically compile and run the program

**Method 2: Using Command Line**

From the repository root:

```powershell
# Create output directory
mkdir out -Force

# Compile all Java files (preserving package structure)
javac -d out src\gameobject\*.java src\map\*.java src\GameController.java

# Run the GameController main method
java -cp out GameController
```

If compilation succeeds, `.class` files will be created in the `out/` directory, and running the program will execute the game simulation from the `GameController.main()` method.
