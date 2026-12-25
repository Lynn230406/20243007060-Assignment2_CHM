package com.example.whackamole;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class PlayerActivity extends AppCompatActivity {

    private EditText etPlayerName;
    private RadioGroup rgAvatar;
    private int finalScore;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_player);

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

        TextView scoreText = findViewById(R.id.tvPlayerScore);
        etPlayerName = findViewById(R.id.etPlayerName);
        rgAvatar = findViewById(R.id.rgAvatar);
        Button buttonSubmit = findViewById(R.id.buttonSubmit);

        finalScore = getIntent().getIntExtra("finalScore", 0);
        scoreText.setText("Score: " + finalScore);

        buttonSubmit.setOnClickListener(v -> onClickSubmit());
    }

    private void onClickSubmit() {
        String name = etPlayerName.getText().toString().trim();

        if (name.isEmpty()) {
            etPlayerName.setError("Enter your name");
            return;
        }

        int selectedId = rgAvatar.getCheckedRadioButtonId();

        if (selectedId == -1) {
            Toast.makeText(this, "Select an avatar",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        int avatarId = getAvatarResource(selectedId);
        Drawable avatar = ContextCompat.getDrawable(this, avatarId);

        if (avatar == null) {
            return;
        }

        Player player = new Player(name, avatarId, finalScore);

        Leaderboard.getInstance(this).updateLeaderboard(player);

        android.content.Intent intent = new android.content.Intent(
                this, LeaderboardActivity.class
        );

        startActivity(intent);
        finish();
    }

    private int getAvatarResource(int selectedId) {
        if (selectedId == R.id.rbBlue) {
            return R.drawable.img_blue_mole;
        }
        if (selectedId == R.id.rbOrange) {
            return R.drawable.img_orange_mole;
        }
        if (selectedId == R.id.rbGreen) {
            return R.drawable.img_green_mole;
        }
        if (selectedId == R.id.rbPurple) {
            return R.drawable.img_purple_mole;
        }
        if (selectedId == R.id.rbPink) {
            return R.drawable.img_pink_mole;
        }

        return R.drawable.img_grey_mole;
    }
}