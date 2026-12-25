package com.example.whackamole;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button buttonPlay = findViewById(R.id.buttonPlay);
        Button buttonLeaderboard = findViewById(R.id.buttonLeaderboard);

        buttonPlay.setOnClickListener(v -> onClickPlay());

        buttonLeaderboard.setOnClickListener(v -> onClickLeaderboard());
    }

    public void onClickPlay() {
        android.content.Intent intent = new android.content.Intent(
                this, GameActivity.class
        );
        startActivity(intent);
    }

    public void onClickLeaderboard() {
        android.content.Intent intent = new android.content.Intent(
                this, LeaderboardActivity.class
        );
        startActivity(intent);
    }
}