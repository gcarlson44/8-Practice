import java.util.Scanner;

public class SoccerLeagueTest {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        // The test class starts the league while Scheduler manages its season.
        Scheduler scheduler = new Scheduler();
        scheduler.startSeason(input);
        input.close();
    }
}
