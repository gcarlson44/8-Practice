import java.util.ArrayList;

public class Game {
    private static ArrayList<Game> allGames = new ArrayList<Game>();
    private int gameID;
    private String awayTeam, homeTeam;
    private int awayScore, homeScore;
    private double temperature;

    public Game(int gameID, String awayTeam, String homeTeam,
                int awayScore, int homeScore, double temperature) {
        this.gameID = gameID;
        this.awayTeam = awayTeam;
        this.homeTeam = homeTeam;
        this.awayScore = awayScore;
        this.homeScore = homeScore;
        this.temperature = temperature;
    }

    public static void addGame(Game game) { allGames.add(game); }
    public static ArrayList<Game> getAllGames() { return allGames; }
    public double getTemperature() { return temperature; }

    @Override
    public String toString() {
        return "Game #" + gameID + "\nTemperature: " + temperature + " F"
                + "\nAway Team: " + awayTeam + ", " + awayScore
                + "\nHome Team: " + homeTeam + ", " + homeScore;
    }
}
