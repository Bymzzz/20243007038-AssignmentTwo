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
import android.content.Intent;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.Toast;

public class PlayerActivity extends AppCompatActivity {

    public static final String EXTRA_FINAL_SCORE = "finalScore";

    private int finalScore;
    private TextView tv_playerscore;
    private EditText et_playername;
    private RadioGroup rg_avatar;
    private final Leaderboard leaderboardInstance =
            Leaderboard.getInstance();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_player);

        setupSystemBars();
        et_playername = findViewById(R.id.et_playername);

        rg_avatar = findViewById(R.id.rg_avatar);

        // Receive the final score from GameActivity
        finalScore = getIntent().getIntExtra(
                EXTRA_FINAL_SCORE, 0);

        // Display the player's final score
        tv_playerscore = findViewById(R.id.tv_playerscore);

        tv_playerscore.setText(
                getString(R.string.game_score, finalScore));
    }
    public void onclickSubmit(View view) {

        if (isFinishing()) {
            return;
        }

        // Read the player's name
        String name = et_playername
                .getText()
                .toString()
                .trim();

        // Validate the player's name
        if (name.isEmpty()) {

            et_playername.setError(
                    getString(R.string.name_required));

            et_playername.requestFocus();

            return;
        }

        // Get the selected avatar
        int avatarId = getAvatarResource(
                rg_avatar.getCheckedRadioButtonId());

        // Validate the avatar selection
        if (avatarId == 0) {

            Toast.makeText(
                    this,
                    R.string.avatar_required,
                    Toast.LENGTH_SHORT
            ).show();

            return;
        }

        // Create the player object
        Player player = new Player(
                name,
                getDrawable(avatarId),
                finalScore);

        openLeaderboard(player);
    }
    private int getAvatarResource(int checkedId) {

        if (checkedId == R.id.rb_grey) {
            return R.drawable.img_grey_mole;
        }

        if (checkedId == R.id.rb_blue) {
            return R.drawable.img_blue_mole;
        }

        if (checkedId == R.id.rb_orange) {
            return R.drawable.img_orange_mole;
        }

        if (checkedId == R.id.rb_green) {
            return R.drawable.img_green_mole;
        }

        if (checkedId == R.id.rb_purple) {
            return R.drawable.img_purple_mole;
        }

        if (checkedId == R.id.rb_pink) {
            return R.drawable.img_pink_mole;
        }

        return 0;
    }
    private void openLeaderboard(Player player) {
        leaderboardInstance.updateLeaderboard(player);
        String message = getString(
                R.string.player_result,
                player.getPlayerName(),
                player.getPlayerScore());

        Toast.makeText(
                this,
                message,
                Toast.LENGTH_SHORT
        ).show();

        startActivity(
                new Intent(this, LeaderboardActivity.class));

        finish();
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