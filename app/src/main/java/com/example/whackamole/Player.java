package com.example.whackamole;

import android.content.Context;
import android.graphics.drawable.Drawable;

import androidx.core.content.ContextCompat;

public class Player {

    private final String playerName;
    private final int avatarId;
    private final int playerScore;

    public Player(String name, int avatarId, int score) {
        this.playerName = name;
        this.avatarId = avatarId;
        this.playerScore = score;
    }

    public String getPlayerName() {
        return playerName;
    }

    public int getAvatarId() {
        return avatarId;
    }

    public Drawable getPlayerAvatar(Context context) {
        return ContextCompat.getDrawable(context, avatarId);
    }

    public int getPlayerScore() {
        return playerScore;
    }
}