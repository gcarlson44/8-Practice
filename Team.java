public class Team {
    private String name;
    private int wins, losses, ties, goalsScored, goalsAllowed;

    public Team(String name) {
        this.name = name;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public int getWins() { return wins; }
    public int getLosses() { return losses; }
    public int getTies() { return ties; }
    public int getGoalsScored() { return goalsScored; }
    public int getGoalsAllowed() { return goalsAllowed; }

    public void recordGame(int scored, int allowed) {
        goalsScored += scored;
        goalsAllowed += allowed;
        if (scored > allowed) {
            wins++;
        } else if (scored < allowed) {
            losses++;
        } else {
            ties++;
        }
    }

    @Override
    public String toString() {
        return name + "\nWins: " + wins + ", Losses: " + losses
                + ", Ties: " + ties + "\nGoals Scored: " + goalsScored
                + ", Goals Allowed: " + goalsAllowed;
    }
}
