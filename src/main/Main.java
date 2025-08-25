package main;
import model.Player;
import controller.PlayerController;

public class Main {
    public static void main(String[] args) {
        PlayerController controller = new PlayerController();

        Player p1 = new Player(1, "Virat Kohli", "RCB", "Batsman", 600, 0);
        Player p2 = new Player(2, "Jasprit Bumrah", "MI", "Bowler", 50, 25);
        Player p3 = new Player(3, "Hardik Pandya", "GT", "All-Rounder", 300, 15);

        controller.addPlayer(p1);
        controller.addPlayer(p2);
        controller.addPlayer(p3);

        System.out.println("All Players:");
        controller.displayAllPlayers();

        System.out.println("Top Scorer:");
        controller.displayTopScorer();

        System.out.println("Top Wicket-Taker:");
        controller.displayTopWicketTaker();
    }
}