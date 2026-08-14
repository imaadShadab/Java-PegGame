# Peg Game

A Java implementation of a square peg-solitaire game, with both command-line and JavaFX graphical interfaces.

## Requirements

- JDK 17 or later
- JavaFX SDK 21.0.2 or later (required only for the graphical interface)

JUnit 4.13.2 and Hamcrest 1.3 are included in `lib/` for running the unit tests.

## Run the command-line game

Compile the game classes:

```powershell
javac -d bin src\peggame\GameState.java src\peggame\Location.java src\peggame\Move.java src\peggame\PegGame.java src\peggame\PegGameException.java src\peggame\squareGame.java src\peggame\fileReader.java src\peggame\PegGameCLI.java src\peggame\Project1Main.java
```

Then run it and enter a board file such as `peggame.txt` when prompted:

```powershell
java -cp bin peggame.Project1Main
```

## Run the GUI

Set `JAVAFX_PATH` to the `lib` directory inside your JavaFX SDK, then compile and launch:

```powershell
$env:JAVAFX_PATH = "C:\path\to\javafx-sdk\lib"
javac --module-path $env:JAVAFX_PATH --add-modules javafx.controls -cp "lib/*" -d bin src\peggame\*.java
java --module-path $env:JAVAFX_PATH --add-modules javafx.controls -cp bin peggame.GUIMain
```

The GUI lets you choose a board file when it opens. The included `peggame.txt` and `game1.txt` files are sample boards.

## Project layout

- `src/peggame/` — game logic, CLI, GUI, and unit tests
- `lib/` — JUnit dependencies
- `peggame.txt`, `game1.txt` — sample board configurations

Compiled files are intentionally excluded from version control; build output is recreated in `bin/` locally.
