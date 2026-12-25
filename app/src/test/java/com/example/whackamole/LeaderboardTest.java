package com.example.whackamole;

import org.junit.Test;

import java.util.ArrayList;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;

public class LeaderboardTest {

    @Test
    public void sharesAndRanksFiveHighestScores() {

        Leaderboard board = Leaderboard.getInstance();

        // Check the Singleton instance
        assertSame(board, Leaderboard.getInstance());

        // Check the initial leaderboard
        assertTrue(board.getLeaderboard().isEmpty());

        // Check a zero score
        board.updateLeaderboard(
                new Player("Alice", null, 0));

        assertEquals(
                0,
                board.getLeaderboard().get(0).getPlayerScore());

        // Add multiple scores
        int[] input = {3, 8, 1, 6, 2, 10};

        for (int score : input) {

            board.updateLeaderboard(
                    new Player("Alice", null, score));
        }

        ArrayList<Player> top =
                Leaderboard.getInstance().getLeaderboard();

        int[] expected = {10, 8, 6, 3, 2};

        // Check the maximum leaderboard size
        assertEquals(expected.length, top.size());

        // Check the score order
        for (int i = 0; i < expected.length; i++) {

            assertEquals(
                    expected[i],
                    top.get(i).getPlayerScore());
        }

        // Check equal scores
        board.updateLeaderboard(
                new Player("Bob", null, 8));

        top = board.getLeaderboard();

        assertEquals(5, top.size());

        assertEquals(
                "Alice", top.get(1).getPlayerName());

        assertEquals(
                "Bob", top.get(2).getPlayerName());

        // Check that changing a copy does not affect the original
        top.clear();

        assertEquals(5, board.getLeaderboard().size());
    }
}