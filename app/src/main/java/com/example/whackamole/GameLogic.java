package com.example.whackamole;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.Random;

/** Controls the nine holes for one game screen. */
public class GameLogic {

    private static final long MOLE_DISPLAY_TIME = 1000L;
    private static final long GAME_DURATION = 30000L;
    private static final int NO_MOLE = -1;

    private final Context context;
    private final TextView scoreTextView;
    private final TextView timerTextView;

    private final ArrayList<Mole> moles = new ArrayList<>(9);
    private final Random random = new Random();

    private final Handler moleHandler =
            new Handler(Looper.getMainLooper());

    private int currentScore;
    private boolean isGameRunning;
    private int currentMoleIndex = NO_MOLE;
    private int lastMoleIndex = NO_MOLE;

    public GameLogic(Context context,
                     ArrayList<ImageView> moleViews,
                     TextView scoreText,
                     TextView timerText) {

        this.context = context;
        scoreTextView = scoreText;
        timerTextView = timerText;

        for (int i = 0; i < moleViews.size(); i++) {

            Mole mole = new Mole(i, moleViews.get(i));

            moles.add(mole);

            mole.getImageView().setOnClickListener(
                    view -> handleHit(mole));
        }

        timerTextView.setText(
                context.getString(
                        R.string.game_time,
                        GAME_DURATION / 1000));

        updateScoreText();
    }
    private void handleHit(Mole mole) {

        if (!isGameRunning
                || !mole.isVisible()
                || mole.getIndex() != currentMoleIndex) {
            return;
        }

        // Prevent repeated scoring from the same mole.
        hideMole();

        currentScore++;

        updateScoreText();
    }

    private void updateScoreText() {

        scoreTextView.setText(
                context.getString(
                        R.string.game_score,
                        currentScore));
    }
    public void startGame() {
        if (isGameRunning) {
            return;
        }

        isGameRunning = true;
        startMoleLoop();
    }

    public void stopGame() {
        isGameRunning = false;
        stopMoleLoop();
        hideMole();
    }

    private final Runnable moleRunnable = new Runnable() {

        @Override
        public void run() {

            if (!isGameRunning) {
                return;
            }

            hideMole();

            // Pick a different hole for each appearance.
            int next = random.nextInt(moles.size());

            while (moles.size() > 1 && next == lastMoleIndex) {
                next = random.nextInt(moles.size());
            }

            showMole(next);

            moleHandler.postDelayed(
                    this, MOLE_DISPLAY_TIME);
        }
    };

    private void startMoleLoop() {
        moleHandler.post(moleRunnable);
    }

    private void stopMoleLoop() {
        moleHandler.removeCallbacks(moleRunnable);
    }

    private void showMole(int index) {

        currentMoleIndex = index;
        lastMoleIndex = index;

        moles.get(index).setVisible(true);
    }

    private void hideMole() {

        if (currentMoleIndex != NO_MOLE) {

            moles.get(currentMoleIndex)
                    .setVisible(false);

            currentMoleIndex = NO_MOLE;
        }
    }
}