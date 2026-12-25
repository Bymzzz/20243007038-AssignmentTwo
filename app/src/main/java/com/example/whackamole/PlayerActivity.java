package com.example.whackamole;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class PlayerActivity extends AppCompatActivity {

    public static final String EXTRA_FINAL_SCORE = "finalScore";

    private int finalScore;
    private TextView tv_playerscore;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_player);

        setupSystemBars();

        // Receive the final score from GameActivity
        finalScore = getIntent().getIntExtra(
                EXTRA_FINAL_SCORE, 0);

        // Display the player's final score
        tv_playerscore = findViewById(R.id.tv_playerscore);

        tv_playerscore.setText(
                getString(R.string.game_score, finalScore));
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