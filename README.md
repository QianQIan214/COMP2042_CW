# Advanced Snake Game (JavaFX)

## Project Overview

Advanced Snake is a desktop Snake game developed with Java and JavaFX for the COMP2042 coursework. It includes four difficulty modes, different coin effects, a local top-five high-score table, a date-based daily challenge, gameplay instructions, and a sound-effects setting.

GitHub repository: [COMP2042_CW](https://github.com/QianQian214/COMP2042_CW)

## Requirements and How to Run

### Requirements

- JDK 25
- Maven Wrapper (included in the project)
- JavaFX 25.0.1

The Maven compiler is configured to use Java release 21. JavaFX dependencies are managed through `pom.xml`.

### Run the Application

From the project root, run:

```bash
bash ./mvnw javafx:run
```

To build the project, run:

```bash
bash ./mvnw clean package
```

In IntelliJ IDEA, import the project as a Maven project, allow Maven to load its dependencies, and run `com.comp2042.app.Main`.

## Implemented Features

- **Game menu:** The start page opens a game hub with options for difficulty selection, high scores, instructions, daily challenge, and settings.
- **Four difficulty modes:**
  - **Easy:** Slow movement; the snake can wrap across board edges; no starting obstacles or blue and silver coins.
  - **Normal:** Standard movement; the snake can wrap across board edges; starts with five obstacles and supports special coins.
  - **Hard:** Faster movement; touching a board edge ends the game; supports special coins.
  - **Speed:** Fastest movement; touching a board edge ends the game; does not use blue and silver coins.
- **Coins:** Different coins award points or affect gameplay. The standard, blue, silver, and rainbow coins award 5 points; the gold coin awards 15 points. Blue coins enable wall wrapping, silver coins add obstacles, and rainbow coins temporarily increase the snake's speed.
- **Top-five high scores:** The game saves and displays the five highest scores locally on the current computer.
- **Daily challenge:** The date determines that day's board and coin sequence. The target is 50 points, and the best score for each date is saved locally.
- **Gameplay instructions:** The instructions page explains the controls, game modes, coin effects, and daily challenge.
- **Sound setting:** Sound effects can be enabled or disabled from the settings page. The selected setting is saved locally.
- **Pause and navigation:** The player can pause or resume the game, restart it, return to the game hub, or return to the difficulty-selection page.

## Controls

| Key | Action |
|---|---|
| Arrow keys | Move the snake |
| P | Pause or resume |
| Tab | Restart the game |
| Esc | Return to the game hub |
| M | Return to the difficulty-selection page |
| Plus (+) | Enter full-screen mode |
| Minus (-) | Return to windowed mode |

## Coin Effects

| Coin | Points | Effect |
|---|---:|---|
| Standard coin | 5 | Adds points |
| Blue coin | 5 | Enables wall wrapping |
| Silver coin | 5 | Adds random obstacles |
| Rainbow coin | 5 | Temporarily increases the snake's speed |
| Gold coin | 15 | Adds bonus points |

## Known Issues

None currently known.

## Unimplemented Features

None. The features described in this README are implemented in the current version.

## New Java Classes

| Class | Location | Purpose |
|---|---|---|
| `Board` | `src/main/java/com/comp2042/entity/Board.java` | Represents the game board and provides board-related operations. |
| `Difficulty` | `src/main/java/com/comp2042/entity/Difficulty.java` | Defines the available difficulty modes and their settings. |
| `Direction` | `src/main/java/com/comp2042/entity/Direction.java` | Represents the directions in which the snake can move. |
| `NormalCoin` | `src/main/java/com/comp2042/entity/coins/NormalCoin.java` | Implements the standard coin. |
| `HighScoreController` | `src/main/java/com/comp2042/controller/HighScoreController.java` | Loads and displays the high-score page. |
| `DailyChallengeStore` | `src/main/java/com/comp2042/service/DailyChallengeStore.java` | Stores and retrieves local daily-challenge best scores. |
| `HighScoreStore` | `src/main/java/com/comp2042/service/HighScoreStore.java` | Stores and retrieves the local top-five high scores. |
| `SoundManager` | `src/main/java/com/comp2042/service/SoundManager.java` | Manages game sound effects and the saved sound setting. |

## Modified Java Classes

| Class | Purpose of the changes |
|---|---|
| `Main` | Starts the JavaFX application and initializes the view manager. |
| `MainMenuController` | Handles navigation from the start page and game hub, difficulty selection, settings, and the daily challenge. |
| `GameController` | Handles keyboard input, snake movement, game state, scoring, pause and restart actions, and returning to menus. |
| `Game` | Manages game rules, difficulty settings, score, coins, and win or loss conditions. |
| `Snake` | Handles snake movement, growth, collision checks, and wall-wrapping behavior. |
| Coin classes | Implement the different coin types and their individual effects. |
| `GameView` | Draws the board, snake, coins, obstacles, and game status. |
| `ViewManager` | Loads the FXML screens and manages navigation between them. |

## Project Resources

- FXML screens and the stylesheet are located under `src/main/resources/resources/views/`.
- Images and sound effects are located under `src/main/resources/resources/views/res/`.
- Generated Javadoc documentation is provided in the `Javadoc/` directory.

## Development Issues and Resolution

During development, the application initially failed to launch because the JavaFX main-class setting in `pom.xml` still referred to the old package after the project structure was refactored. AI assistance was used to help investigate the launch configuration. The main-class setting was updated to `com.comp2042.app.Main`, after which the application could be launched using the project configuration.

The project was built successfully in IntelliJ IDEA after the configuration was corrected.
