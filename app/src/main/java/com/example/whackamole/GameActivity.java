package com.example.whackamole;
import android.content.Intent;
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

public class GameActivity extends AppCompatActivity {

    private GameLogic gameLogic;
    private boolean resultOpened;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_game);

        setupSystemBars();

        // Initialise the timer and score
        TextView timerText = findViewById(R.id.tv_timer_text);
        TextView scoreText = findViewById(R.id.tv_score_text);
        gameLogic = new GameLogic(
                this,
                getMoleViews(),
                scoreText,
                timerText);

        gameLogic.setOnGameFinishedListener(
                this::openPlayerScreen);
        if (savedInstanceState != null) {
            gameLogic.restoreState(savedInstanceState);
        }
    }
    private void openPlayerScreen(int score) {

        if (resultOpened || isFinishing() || isDestroyed()) {
            return;
        }

        resultOpened = true;

        // Create an Intent for PlayerActivity
        Intent result = new Intent(
                this, PlayerActivity.class);

        // Pass the final score
        result.putExtra(
                PlayerActivity.EXTRA_FINAL_SCORE,
                score);

        // Open the player screen
        startActivity(result);

        // Remove the completed game from the back stack
        finish();
    }
    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        gameLogic.saveState(outState);
    }
    @Override
    protected void onStart() {
        super.onStart();
        gameLogic.startGame();
    }

    @Override
    protected void onStop() {
        gameLogic.stopGame();
        super.onStop();
    }

    /**
     * Return the holes in row order,
     * from top left to bottom right.
     */
    private ArrayList<ImageView> getMoleViews() {

        int[] ids = {
                R.id.iv_without_mole_01,
                R.id.iv_without_mole_02,
                R.id.iv_without_mole_03,

                R.id.iv_without_mole_04,
                R.id.iv_without_mole_05,
                R.id.iv_without_mole_06,

                R.id.iv_without_mole_07,
                R.id.iv_without_mole_08,
                R.id.iv_without_mole_09
        };

        ArrayList<ImageView> views =
                new ArrayList<>(ids.length);

        for (int id : ids) {
            views.add(findViewById(id));
        }

        return views;
    }

    /**
     * Set the purple status bar and white background.
     */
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