# Soccer League Simulator

## Purpose
This program models a four-team soccer league. It schedules two games each playable week, generates scores, tracks team and game statistics, and ends the season after three consecutive freezing weeks.

## How it works
- **Team:** Each `Team` object stores a name, wins, losses, ties, goals scored, and goals allowed. `recordGame()` updates the statistics after each match.
- **Array:** `Scheduler` uses a `Team[]` because the league always contains four teams.
- **Game:** Each `Game` object stores its ID, home and away teams, scores, and game temperature. A static `ArrayList<Game>` in `Game` keeps the season's games.
- **ArrayList and shuffle:** Each week, the scheduler copies the teams into an ArrayList and shuffles it. Pairing the shuffled teams creates two random matchups without scheduling a team against itself, and ensures all four teams play.
- **Random scores:** A `Random` object generates scores. The maximum possible goals increases with temperature and is capped to keep scores reasonable.
- **Temperature loop:** The program uses `Scanner` to ask for a temperature each week. Temperatures of 32°F or lower prevent games. Three consecutive freezing weeks end the season. Invalid non-numeric input is handled without crashing.
- **Methods:** `getTemperature()` validates input, `scheduleGames()` creates the weekly matchups, `playGame()` generates and records a game, and `printSeasonResults()` displays the final statistics.
- **Season results:** The program prints team records, all game results, the hottest playing temperature, and the average temperature for weeks when games were played.

## Files
- `Team.java` - team data and statistics.
- `Game.java` - game data and the season game list.
- `Scheduler.java` - season logic, scheduling, scoring, and results.
- `SoccerLeagueTest.java` - main method that starts the program.

## Compile and run
From the project folder:

```bash
javac Team.java Game.java Scheduler.java SoccerLeagueTest.java
java SoccerLeagueTest
```

Enter a temperature in Fahrenheit each week. Enter three consecutive temperatures of 32°F or lower to end the season.
