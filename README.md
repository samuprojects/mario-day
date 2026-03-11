# Javali Mar10 Day - SouJava Mascot Game

This is a Java 21 implementation of a Mario-inspired game featuring the **Javali** (SouJava mascot). 

## Technical Highlights
- **Java 21**: Utilizes modern features like **Records** for immutable game state and **local variable type inference (`var`)**.
- **Clean Architecture**: Core game logic is decoupled from the LibGDX framework, allowing for pure unit testing and easier feature expansion.
- **In-Memory Focus**: No database or persistence. All game state is stored in RAM using concurrent-safe patterns (where applicable) and efficient data structures.
- **LibGDX Engine**: Uses the industry-standard Java game framework strictly for rendering and input (Infrastructure Layer).

## Architecture
- `org.soujava.javali.domain`: Pure game states and immutable data structures (Records for `Player`, `Enemy`, etc).
- `org.soujava.javali.application`: Core rules and Use Cases (`MovementSystem`, `CollisionSystem`, `EnemyAISystem`).
- `org.soujava.javali.infrastructure`: LibGDX Adapters (`GameRenderer`, `InputController`, `GdxSoundController`).
- `org.soujava.javali.engine`: The Main Loop orchestrator (`JavaliGame`).
- `org.soujava.javali.DesktopLauncher`: Application entry point.

## How to Run
Requirement: **Java 21** and **Maven**.

```bash
mvn clean package
mvn exec:java
```

## Controls
- **Arrow Keys**: Move Left/Right
- **Space**: Jump
- **Goal**: Reach the end of the level before the 300s timer runs out!
