package com.example.whackamole;

import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Bundle;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        View main = findViewById(R.id.main);

        // Use white status bar icons
        WindowCompat.getInsetsController(getWindow(), main)
                .setAppearanceLightStatusBars(false);

        ViewCompat.setOnApplyWindowInsetsListener(main, (v, insets) -> {

            Insets bars = insets.getInsets(
                    WindowInsetsCompat.Type.systemBars());

            // Set purple status bar and white content background
            LayerDrawable background = new LayerDrawable(new Drawable[]{
                    new ColorDrawable(getColor(R.color.game_purple)),
                    new ColorDrawable(getColor(R.color.white))
            });

            background.setLayerInset(1, 0, bars.top, 0, 0);

            v.setBackground(background);

            v.setPadding(bars.left, bars.top,
                    bars.right, bars.bottom);

            return insets;
        });
    }
    public void onClickPlay(View view) {
        startActivity(new Intent(this, GameActivity.class));
    }

    public void onClickLeaderboard(View view) {
        startActivity(new Intent(this, LeaderboardActivity.class));
    }
}