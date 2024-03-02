# Grid Game
A small JavaFX sandbox on a 20x20 grid where you place buildings and send out people who walk around on their own.

<p align="center"><img src="docs/demo.gif" alt="Placing buildings on the grid, then people coming out of them and walking around" width="700"></p>

## Screenshots
| Buildings placed | People sent out |
| --- | --- |
| ![Grid with several buildings marked B](docs/buildings.png) | ![People marked P next to the buildings they came from](docs/people-spawned.png) |
| **People walking** | **A few seconds later** |
| ![People spread out across the grid](docs/people-walking.png) | ![People after a few more seconds, several at the left edge](docs/people-later.png) |

## How to play
1. Click an empty square to place a building (B).
2. Click a building to send a person (P) out into a free square next to it.
3. Watch the people move around the grid.

## Features
- 20x20 grid of clickable squares
- People move one square every half second
- A person walks toward any other person within 3 squares; otherwise it steps to a free square next to it, trying left first

## Built with
- Java 21, JavaFX, Maven

## Running it
Requires JDK 21+.
```bash
./mvnw clean javafx:run
```
