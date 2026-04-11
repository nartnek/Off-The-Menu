# Off the Menu™
<p align="center">
  <img src="game/src/main/resources/background/CoverPhoto1.png" alt="Off the Menu Cover" width="100%"/>
</p>

### CMPT 276 – Group 4

A 2D arcade game built with Java and Swing. Play as a pig escaping a farm, collect your fellow companions (pigs) to open the barn, dodge farmers, and avoid electric fences!

---

## Prerequisites

Make sure the following are installed before you begin:

| Tool | Version | Check with |
|---|---|---|
| Java (JDK) | 21+ | `java -version` |
| Apache Maven | 3.8+ | `mvn -version` |

---

## Build

Clone the repository, then navigate into the `game` directory:

```bash
cd game
mvn compile
```

---

## Package (JAR + Javadocs)

To generate all artifacts — the executable JAR and Javadoc JAR — run:

```bash
cd game
mvn package
```

This produces the following files inside `game/target/`:

| File | Description |
|------|-------------|
| `CMPT276Game-1.0-SNAPSHOT-runnable.jar` | Executable fat JAR (includes all dependencies and resources) |
| `CMPT276Game-1.0-SNAPSHOT-javadoc.jar` | Javadoc JAR (extracted below) |

### Run the JAR directly

```bash
java -jar target/OffTheMenu-1.0-SNAPSHOT-runnable.jar 
```

### View the Javadocs

From inside the `game` directory, generate and open the Javadoc HTML site:

```bash
cd game
mvn javadoc:javadoc
```

Then open the docs in your browser:

```bash
start target/javadocs/index.html        # Windows
open target/javadocs/index.html         # macOS
xdg-open target/javadocs/index.html    # Linux
```

---


## Run the game (via Maven)

```bash
cd game
mvn exec:java
```

This launches the **Off the Menu™** game window.

---

## How to Run Tests

Run all unit and integration tests:

```bash
cd game
mvn test
```

To also generate a **code coverage report** (JaCoCo):

```bash
cd game
mvn test
# Report is at: game/target/site/jacoco/index.html
```

Open `game/target/site/jacoco/index.html` in your browser to view coverage.

---

## How to Play

### Controls

| Key | Action |
|---|---|
| `W` / `A` / `S` / `D` | Move the pig (up / left / down / right) |
| `↑` / `↓` or `W` / `S` | Navigate menu options |
| `Enter` | Confirm menu selection |
| `P` | Toggle fullscreen |

### Objective

Escape the farm by finding the barn exit!

### Step-by-Step

![pig](game/src/main/resources/pigMC/entity_pig_mc_walk_right_01.png)
1. **Collect 3 pigs** — Find and collect 3 pigs hidden across the map. Once you have all 3, the barn exit unlocks. Follow the path to find it!


![barn](game/src/main/resources/tiles/barnhouse.png) 



2. **Exit through the barn** — Reach the unlocked barn door to complete the level.

![wheat](game/src/main/resources/object/object_wheat.png) ![wheat](game/src/main/resources/object/object_wheat.png)![wheat](game/src/main/resources/object/object_wheat.png)


3. **Collect wheat** — Pick up wheat along the way to boost your score.


### Watch Out

- ![farmer](game/src/main/resources/farmer/entity_farmer_walk_down_02.png) **Farmers** — If a farmer catches you, it's **instant game over**. Evade them at all costs.
- ![fence](game/src/main/resources/tiles/trap_electric_fence.png) **Electric Fences** — Each hit counts against you. Hit **3 electric fences** and it's **game over**. Steer clear!

---

## Project Structure

```
CMPT276S26_Group4/
├── game/
│   ├── pom.xml                  # Maven build config
│   └── src/
│       ├── main/java/           # Game source code
│       └── test/java/           # Unit & integration tests
├── Design/                      # Design documents
├── Documents/                   # Project documentation
└── README.md
```

---

## Authors

CMPT 276 – Spring 2026, Group 4: Nathan Omana, Nima Salehirad, Joshua Tan, Ken Tran - Simon Fraser University
