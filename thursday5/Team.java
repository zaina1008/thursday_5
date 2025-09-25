import java.util.ArrayList;

class Team{
	

	private String teamName;
    private int rank;
    private ArrayList<String> playersName;

    // Constructor
    Team(String teamName) {
        this.teamName = teamName;
        this.rank = 0;
        this.playersName = new ArrayList<>();
    }

    // Set rank
    public void setRank(int rank) { this.rank = rank; }

    // Add player
    public void addPlayer(String player) { playersName.add(player); }

    // toString method with formatted output including players
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Hold: ").append(teamName).append(" Rang: ").append(rank).append("\n");
        sb.append("Players:\n");
        for (String player : playersName) {
            sb.append("- ").append(player).append("\n");
        }
        return sb.toString();
    }



}