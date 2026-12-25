package com.example.whackamole;

import android.content.Context;
import android.content.SharedPreferences;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;

public class Leaderboard {

    private static Leaderboard instance;
    private static final int MAX_SIZE = 5;

    private final ArrayList<Player> players = new ArrayList<>();
    private final SharedPreferences preferences;
    private final Context context;

    private Leaderboard(Context context) {
        this.context = context.getApplicationContext();

        preferences = this.context.getSharedPreferences(
                "leaderboard", Context.MODE_PRIVATE
        );

        loadPlayers();
    }

    public static synchronized Leaderboard getInstance(Context context) {
        if (instance == null) {
            instance = new Leaderboard(context);
        }

        return instance;
    }

    public void updateLeaderboard(Player player) {
        players.add(player);

        players.sort((a, b) -> Integer.compare(
                b.getPlayerScore(), a.getPlayerScore()
        ));

        while (players.size() > MAX_SIZE) {
            players.remove(players.size() - 1);
        }

        savePlayers();
    }

    public ArrayList<Player> getLeaderboard() {
        return new ArrayList<>(players);
    }

    private void savePlayers() {
        JSONArray array = new JSONArray();

        try {
            for (Player player : players) {
                JSONObject object = new JSONObject();

                object.put("name", player.getPlayerName());
                object.put("score", player.getPlayerScore());

                String avatarName = context.getResources()
                        .getResourceEntryName(player.getAvatarId());

                object.put("avatar", avatarName);
                array.put(object);
            }

            preferences.edit()
                    .putString("players", array.toString())
                    .apply();

        } catch (JSONException e) {
            throw new IllegalStateException(e);
        }
    }

    private void loadPlayers() {
        try {
            JSONArray array = new JSONArray(
                    preferences.getString("players", "[]")
            );

            for (int i = 0; i < array.length(); i++) {
                JSONObject object = array.getJSONObject(i);

                int avatarId = context.getResources().getIdentifier(
                        object.getString("avatar"),
                        "drawable",
                        context.getPackageName()
                );

                if (avatarId != 0) {
                    players.add(new Player(
                            object.getString("name"),
                            avatarId,
                            object.getInt("score")
                    ));
                }
            }

        } catch (JSONException e) {
            players.clear();
        }
    }
}