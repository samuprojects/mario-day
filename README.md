# Javali Mar10 Day - SouJava Mascot Game

This is a Java 21 implementation of a Mario-inspired game featuring the **Javali** (SouJava mascot). 

## Technical Highlights
- **Java 21**: Utilizes modern features like **Records** for immutable game state and **local variable type inference (`var`)**.
- **In-Memory Focus**: No database or persistence. All game state is stored in RAM using concurrent-safe patterns (where applicable) and efficient data structures.
- **LibGDX Engine**: Uses the industry-standard Java game framework for rendering and input.
- **Spec-Driven**: Based on the context of Mar10 Day celebration.

## Architecture
- `org.soujava.javali.domain`: Contains Records for `Player`, `Enemy`, and `GameBlock`.
- `org.soujava.javali.engine`: Core game loop and rendering logic.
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
