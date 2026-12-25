package com.example.whackamole;

import java.util.ArrayList;
import java.util.Collections;

/**
 * Shares the five highest scores for the lifetime
 * of the app process.
 */
public final class Leaderboard {

    private static final int MAX_LEADERBOARD_SIZE = 5;

    private static final Leaderboard leaderboardInstance =
            new Leaderboard();

    private final ArrayList<Player> leaderboard =
            new ArrayList<>();

    private Leaderboard() {
    }

    public static Leaderboard getInstance() {
        return leaderboardInstance;
    }

    public void updateLeaderboard(Player newPlayer) {

        leaderboard.add(newPlayer);

        // Sort players by score in descending order
        Collections.sort(leaderboard, (a, b) ->
                Integer.compare(
                        b.getPlayerScore(),
                        a.getPlayerScore()));

        // Keep only the five highest scores
        if (leaderboard.size() > MAX_LEADERBOARD_SIZE) {

            leaderboard.remove(
                    leaderboard.size() - 1);
        }
    }

    public ArrayList<Player> getLeaderboard() {

        // Return a copy to protect the original list
        return new ArrayList<>(leaderboard);
    }
}