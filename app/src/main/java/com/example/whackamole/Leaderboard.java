package com.example.whackamole;

import java.util.ArrayList;

public class Leaderboard {

    private static Leaderboard instance;
    private static final int MAX_SIZE = 5;

    private final ArrayList<Player> players;

    private Leaderboard() {
        players = new ArrayList<>();
    }

    public static synchronized Leaderboard getInstance() {
        if (instance == null) {
            instance = new Leaderboard();
        }

        return instance;
    }

    public void updateLeaderboard(Player player) {
        players.add(player);

        players.sort((a, b) ->
                Integer.compare(
                        b.getPlayerScore(),
                        a.getPlayerScore()
                )
        );

        while (players.size() > MAX_SIZE) {
            players.remove(players.size() - 1);
        }
    }

    public ArrayList<Player> getLeaderboard() {
        return new ArrayList<>(players);
    }
}