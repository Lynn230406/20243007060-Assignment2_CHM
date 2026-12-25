package com.example.whackamole;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class GameActivity extends AppCompatActivity
        implements GameLogic.GameListener {

    private GameLogic gameLogic;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_game);

        ViewCompat.setOnApplyWindowInsetsListener(
                findViewById(R.id.main), (view, insets) -> {
                    Insets bars = insets.getInsets(
                            WindowInsetsCompat.Type.systemBars()
                                    | WindowInsetsCompat.Type.displayCutout()
                    );
                    view.setPadding(
                            bars.left, bars.top,
                            bars.right, bars.bottom
                    );
                    return insets;
                }
        );

        TextView scoreText = findViewById(R.id.tvScore);
        TextView timerText = findViewById(R.id.tvTimer);

        int[] holeIds = {
                R.id.hole0,
                R.id.hole1,
                R.id.hole2,
                R.id.hole3,
                R.id.hole4,
                R.id.hole5,
                R.id.hole6,
                R.id.hole7,
                R.id.hole8
        };

        ArrayList<ImageView> moleViews = new ArrayList<>();

        for (int id : holeIds) {
            moleViews.add(findViewById(id));
        }

        gameLogic = new GameLogic(
                moleViews,
                scoreText,
                timerText,
                this
        );

        gameLogic.startGame();
    }

    @Override
    public void onGameFinished(int score) {
        android.content.Intent intent = new android.content.Intent(
                this, PlayerActivity.class
        );

        intent.putExtra("finalScore", score);
        startActivity(intent);
        finish();
    }

    @Override
    protected void onDestroy() {
        if (gameLogic != null) {
            gameLogic.stopGame();
        }

        super.onDestroy();
    }
}