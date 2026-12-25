package com.example.whackamole;

import android.os.CountDownTimer;
import android.os.Handler;
import android.os.Looper;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.Random;

public class GameLogic {

    private static final long MOLE_DISPLAY_TIME = 1000;
    private static final long GAME_DURATION = 30000;

    private int currentScore;
    private int currentMoleIndex = -1;
    private boolean isGameRunning;

    private final Handler moleHandler;
    private Runnable moleRunnable;
    private CountDownTimer gameTimer;

    private final Random random;
    private final ArrayList<Mole> moles;

    private final TextView scoreTextView;
    private final TextView timerTextView;

    public interface GameListener {
        void onGameFinished(int score);
    }

    private final GameListener listener;

    public GameLogic(
            ArrayList<ImageView> moleViews,
            TextView scoreText,
            TextView timerText,
            GameListener listener
    ) {
        scoreTextView = scoreText;
        timerTextView = timerText;
        this.listener = listener;

        moleHandler = new Handler(Looper.getMainLooper());
        random = new Random();
        moles = new ArrayList<>();

        for (int i = 0; i < moleViews.size(); i++) {
            Mole mole = new Mole(i, moleViews.get(i));
            moles.add(mole);

            mole.getImageView().setOnClickListener(
                    v -> onMoleClicked(mole)
            );
        }
    }

    public void startGame() {
        stopGame();

        currentScore = 0;
        isGameRunning = true;

        updateScoreText();
        timerTextView.setText("Time: 30");

        startMoleLoop();
        startTimer();
    }

    private void startMoleLoop() {
        moleRunnable = new Runnable() {
            @Override
            public void run() {
                if (!isGameRunning) {
                    return;
                }

                hideMole();

                int nextIndex = random.nextInt(moles.size());
                showMole(nextIndex);

                moleHandler.postDelayed(this, MOLE_DISPLAY_TIME);
            }
        };

        moleHandler.post(moleRunnable);
    }

    private void showMole(int index) {
        currentMoleIndex = index;
        moles.get(index).setVisible(true);
    }

    private void hideMole() {
        if (currentMoleIndex >= 0) {
            moles.get(currentMoleIndex).setVisible(false);
            currentMoleIndex = -1;
        }
    }

    private void onMoleClicked(Mole mole) {
        if (!isGameRunning || !mole.isVisible()) {
            return;
        }

        currentScore++;
        hideMole();
        updateScoreText();
    }

    private void updateScoreText() {
        scoreTextView.setText("Score: " + currentScore);
    }

    private void startTimer() {
        gameTimer = new CountDownTimer(GAME_DURATION, 1000) {
            @Override
            public void onTick(long millisUntilFinished) {
                long seconds = (millisUntilFinished + 999) / 1000;
                timerTextView.setText("Time: " + seconds);
            }

            @Override
            public void onFinish() {
                stopGame();
                timerTextView.setText("Time: 0");
                listener.onGameFinished(currentScore);
            }
        }.start();
    }

    public void stopGame() {
        isGameRunning = false;

        if (moleRunnable != null) {
            moleHandler.removeCallbacks(moleRunnable);
        }

        if (gameTimer != null) {
            gameTimer.cancel();
            gameTimer = null;
        }

        hideMole();
    }
}