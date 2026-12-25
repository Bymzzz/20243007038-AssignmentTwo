package com.example.whackamole;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.Random;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.SystemClock;

import androidx.annotation.NonNull;

/** Controls the nine holes for one game screen. */
public class GameLogic {

    private static final long MOLE_DISPLAY_TIME = 1000L;
    private static final long GAME_DURATION = 30000L;
    private static final int NO_MOLE = -1;
    private CountDownTimer gameTimer;
    private long endTimeMs;
    private int timeRemaining;
    private static final String STATE_SCORE = "round_score";
    private static final String STATE_END = "round_end";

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
    public interface OnGameFinishedListener {
        void onGameFinished(int score);
    }

    private OnGameFinishedListener listener;

    public void setOnGameFinishedListener(
            OnGameFinishedListener listener) {

        this.listener = listener;
    }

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

    public void saveState(@NonNull Bundle state) {
        state.putInt(STATE_SCORE, currentScore);
        state.putLong(STATE_END, endTimeMs);
    }

    public void restoreState(Bundle state) {
        currentScore = state.getInt(STATE_SCORE, 0);
        endTimeMs = state.getLong(STATE_END, 0L);
        updateScoreText();
    }

    private void handleHit(Mole mole) {

        if (!isGameRunning
                || SystemClock.elapsedRealtime() >= endTimeMs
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

        if (endTimeMs == 0L) {
            endTimeMs = SystemClock.elapsedRealtime()
                    + GAME_DURATION;
        }

        isGameRunning = true;

        startTimer();

        if (isGameRunning) {
            startMoleLoop();
        }
    }

    public void stopGame() {

        isGameRunning = false;

        if (gameTimer != null) {
            gameTimer.cancel();
            gameTimer = null;
        }

        stopMoleLoop();

        hideMole();
    }
    private void startTimer() {

        long remaining = endTimeMs
                - SystemClock.elapsedRealtime();

        if (remaining <= 0) {
            finishRound();
            return;
        }

        updateTimerText(remaining);

        gameTimer = new CountDownTimer(remaining, 1000L) {

            @Override
            public void onTick(long millisUntilFinished) {

                if (isGameRunning) {
                    updateTimerText(millisUntilFinished);
                }
            }

            @Override
            public void onFinish() {
                finishRound();
            }
        };

        gameTimer.start();
    }
    private void updateTimerText(long millis) {

        timeRemaining = (int) ((millis + 999L) / 1000L);

        timerTextView.setText(
                context.getString(
                        R.string.game_time,
                        timeRemaining));
    }
    private void finishRound() {

        if (!isGameRunning) {
            return;
        }

        stopGame();

        updateTimerText(0L);

        // Notify GameActivity when the game finishes
        if (listener != null) {
            listener.onGameFinished(currentScore);
        }
    }

    private final Runnable moleRunnable = new Runnable() {

        @Override
        public void run() {

            if (!isGameRunning) {
                return;
            }

            if (SystemClock.elapsedRealtime() >= endTimeMs) {
                finishRound();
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