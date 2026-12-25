package com.example.whackamole;

import android.graphics.drawable.Drawable;

/**
 * The player details and score for one completed round.
 */
public class Player {

    private final String playerName;
    private final Drawable playerAvatar;
    private final int playerScore;

    public Player(String name, Drawable avatar, int score) {

        playerName = name;
        playerAvatar = avatar;
        playerScore = score;
    }

    public String getPlayerName() {
        return playerName;
    }

    public Drawable getPlayerAvatar() {
        return playerAvatar;
    }

    public int getPlayerScore() {
        return playerScore;
    }
}