package com.example.whackamole;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class LeaderboardActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_leaderboard);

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

        LinearLayout rows = findViewById(R.id.leaderboardRows);
        TextView emptyText = findViewById(R.id.tvEmpty);

        ArrayList<Player> players =
                Leaderboard.getInstance(this).getLeaderboard();

        if (players.isEmpty()) {
            emptyText.setVisibility(View.VISIBLE);
            return;
        }

        LayoutInflater inflater = LayoutInflater.from(this);

        for (Player player : players) {
            View row = inflater.inflate(
                    R.layout.item_leaderboard, rows, false
            );

            ImageView avatar = row.findViewById(R.id.ivAvatar);
            TextView name = row.findViewById(R.id.tvPlayerName);
            TextView score = row.findViewById(R.id.tvScore);

            avatar.setImageDrawable(
                    player.getPlayerAvatar(this)
            );
            name.setText(player.getPlayerName());
            score.setText(String.valueOf(player.getPlayerScore()));

            rows.addView(row);
        }
    }
}