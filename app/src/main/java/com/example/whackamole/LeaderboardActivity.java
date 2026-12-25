package com.example.whackamole;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class LeaderboardActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);

        EdgeToEdge.enable(this);

        setContentView(R.layout.activity_leaderboard);

        setupSystemBars();
    }

    @Override
    protected void onStart() {

        super.onStart();

        showLeaderboard();
    }

    private void showLeaderboard() {

        // Retrieve the shared leaderboard
        ArrayList<Player> players =
                Leaderboard.getInstance().getLeaderboard();

        // Display a message when no scores exist
        View empty = findViewById(R.id.tv_empty);

        empty.setVisibility(
                players.isEmpty() ? View.VISIBLE : View.GONE);

        // Row IDs
        int[] rowIds = {
                R.id.row_1,
                R.id.row_2,
                R.id.row_3,
                R.id.row_4,
                R.id.row_5
        };

        // Avatar IDs
        int[] avatarIds = {
                R.id.iv_leaderboard_avatar1,
                R.id.iv_leaderboard_avatar2,
                R.id.iv_leaderboard_avatar3,
                R.id.iv_leaderboard_avatar4,
                R.id.iv_leaderboard_avatar5
        };

        // Player name IDs
        int[] nameIds = {
                R.id.tv_leaderboard_name1,
                R.id.tv_leaderboard_name2,
                R.id.tv_leaderboard_name3,
                R.id.tv_leaderboard_name4,
                R.id.tv_leaderboard_name5
        };

        // Player score IDs
        int[] scoreIds = {
                R.id.tv_leaderboard_score1,
                R.id.tv_leaderboard_score2,
                R.id.tv_leaderboard_score3,
                R.id.tv_leaderboard_score4,
                R.id.tv_leaderboard_score5
        };

        // Display the top five scores
        for (int i = 0; i < rowIds.length; i++) {

            View row = findViewById(rowIds[i]);

            // Hide unused rows
            if (i >= players.size()) {

                row.setVisibility(View.GONE);

                continue;
            }

            Player player = players.get(i);

            ImageView avatar =
                    findViewById(avatarIds[i]);

            TextView name =
                    findViewById(nameIds[i]);

            TextView score =
                    findViewById(scoreIds[i]);

            // Display the player's avatar
            avatar.setImageDrawable(
                    player.getPlayerAvatar());

            // Display the player's name
            name.setText(
                    getString(
                            R.string.leaderboard_name,
                            player.getPlayerName()));

            // Display the player's score
            score.setText(
                    String.valueOf(player.getPlayerScore()));

            row.setVisibility(View.VISIBLE);
        }
    }

    private void setupSystemBars() {

        View main = findViewById(R.id.main);

        WindowCompat.getInsetsController(getWindow(), main)
                .setAppearanceLightStatusBars(false);

        ViewCompat.setOnApplyWindowInsetsListener(
                main, (v, insets) -> {

                    Insets bars = insets.getInsets(
                            WindowInsetsCompat.Type.systemBars());

                    LayerDrawable background =
                            new LayerDrawable(new Drawable[]{

                                    new ColorDrawable(
                                            getColor(R.color.game_purple)),

                                    new ColorDrawable(
                                            getColor(R.color.white))
                            });

                    background.setLayerInset(
                            1, 0, bars.top, 0, 0);

                    v.setBackground(background);

                    v.setPadding(
                            bars.left,
                            bars.top,
                            bars.right,
                            bars.bottom);

                    return insets;
                });
    }
}