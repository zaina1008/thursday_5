import java.util.ArrayList;

class Main{
	

	public static void main(String[] args) {
        // Create first team
        Team myTeam = new Team("Wolfs");
        myTeam.addPlayer("Alice");
        myTeam.addPlayer("Bob");
        myTeam.setRank(1);
        System.out.println(myTeam);

        // Create 5 more teams
        Team t2 = new Team("Lions"); t2.setRank(2); t2.addPlayer("David"); t2.addPlayer("Eva");
        Team t3 = new Team("Tigers"); t3.setRank(3); t3.addPlayer("Frank"); t3.addPlayer("Grace");
        Team t4 = new Team("Bears"); t4.setRank(4); t4.addPlayer("Hank"); t4.addPlayer("Ivy");
        Team t5 = new Team("Sharks"); t5.setRank(5); t5.addPlayer("Jack"); t5.addPlayer("Kara");
        Team t6 = new Team("Eagles"); t6.setRank(6); t6.addPlayer("Leo"); t6.addPlayer("Mia");

        // Print the 5 additional teams
        System.out.println(t2);
        System.out.println(t3);
        System.out.println(t4);
        System.out.println(t5);
        System.out.println(t6);
    }
}