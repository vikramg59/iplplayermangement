package controller;

import model.Player;
import view.PlayerView;

import java.util.ArrayList;
import java.util.List;

public class PlayerController {
    private List<Player> players = new ArrayList<>();
    private PlayerView view = new PlayerView();

    public void addPlayer(Player player) {
        players.add(player);
    }

    public void updateStats(int id, int runs, int wickets) {
        for (Player player : players) {
            if (player.getId() == id) {
                player.setRuns(runs);
                player.setWickets(wickets);
                break;
            }
        }
    }

    public void displayAllPlayers() {
        for (Player player : players) {
            view.displayPlayer(player);
        }
    }

    public Player getTopScorer() {
        Player top = null;
        for (Player p : players) {
            if (top == null || p.getRuns() > top.getRuns()) {
                top = p;
            }
        }
        return top;
    }

    public Player getTopWicketTaker() {
        Player top = null;
        for (Player p : players) {
            if (top == null || p.getWickets() > top.getWickets()) {
                top = p;
            }
        }
        return top;
    }

    public void displayTopScorer() {
        view.displayPlayer(getTopScorer());
    }

    public void displayTopWicketTaker() {
        view.displayPlayer(getTopWicketTaker());
    }
}
