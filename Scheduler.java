import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;
import java.util.Scanner;

public class Scheduler {
    private Team[] teams = new Team[4];
    private Random random = new Random();
    private int nextGameID = 1;
    private int freezingWeeks = 0;
    private double totalPlayingTemperature = 0;
    private int playingWeeks = 0;

    public Scheduler() {
        for (int i = 0; i < teams.length; i++) {
            teams[i] = new Team("Team " + (i + 1));
        }
    }

    public void startSeason(Scanner input) {
        // The season has no fixed length, so it continues until winter arrives.
        while (freezingWeeks < 3) {
            double temperature = getTemperature(input);
            if (temperature <= 32) {
                freezingWeeks++;
                System.out.println("Too cold to play.");
                if (freezingWeeks == 3) {
                    System.out.println("Season is over.");
                }
            } else {
                freezingWeeks = 0;
                totalPlayingTemperature += temperature;
                playingWeeks++;
                scheduleGames(temperature);
            }
        }
        printSeasonResults();
    }

    private double getTemperature(Scanner input) {
        while (true) {
            System.out.print("Enter this week's temperature in Fahrenheit: ");
            if (input.hasNextDouble()) {
                return input.nextDouble();
            }
            System.out.println("Please enter a valid number.");
            input.next();
        }
    }

    private void scheduleGames(double temperature) {
        // Shuffling guarantees two random matchups while every team plays once.
        ArrayList<Team> weeklyTeams = new ArrayList<Team>();
        for (Team team : teams) {
            weeklyTeams.add(team);
        }
        Collections.shuffle(weeklyTeams, random);
        playGame(weeklyTeams.get(0), weeklyTeams.get(1), temperature);
        playGame(weeklyTeams.get(2), weeklyTeams.get(3), temperature);
    }

    private void playGame(Team away, Team home, double temperature) {
        // Warmer weather raises the scoring ceiling, but the cap keeps scores plausible.
        int maxGoals = (int) Math.round((temperature - 32) / 10.0) + 3;
        maxGoals = Math.max(1, Math.min(maxGoals, 10));
        int awayScore = random.nextInt(maxGoals + 1);
        int homeScore = random.nextInt(maxGoals + 1);

        away.recordGame(awayScore, homeScore);
        home.recordGame(homeScore, awayScore);
        Game.addGame(new Game(nextGameID, away.getName(), home.getName(),
                awayScore, homeScore, temperature));
        nextGameID++;
    }

    private void printSeasonResults() {
        System.out.println("\n********* RESULTS *********");
        for (Team team : teams) {
            System.out.println("\n" + team);
        }

        System.out.println("\n********* GAME RESULTS *********");
        for (Game game : Game.getAllGames()) {
            System.out.println("\n" + game);
        }

        if (playingWeeks == 0) {
            System.out.println("\nNo games were played, so there are no temperature statistics.");
            return;
        }

        double hottest = Game.getAllGames().get(0).getTemperature();
        for (Game game : Game.getAllGames()) {
            if (game.getTemperature() > hottest) {
                hottest = game.getTemperature();
            }
        }
        System.out.println("\nHottest Temp: " + hottest + " F");
        System.out.printf("Average Temp: %.1f F%n", totalPlayingTemperature / playingWeeks);
    }
}
