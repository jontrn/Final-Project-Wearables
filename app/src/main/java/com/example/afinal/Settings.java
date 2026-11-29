package com.example.afinal;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Switch;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Settings extends AppCompatActivity {

    // SharedPreferences file and keys, shared with the Game activity
    public static final String PREFS_NAME = "game_settings";
    public static final String KEY_INVERT_TILT = "invert_tilt";
    public static final String KEY_USE_BUTTONS = "use_buttons";
    public static final String KEY_UPDATE_VOTES = "update_votes";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_settings);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        SharedPreferences prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);

        bindSwitch(findViewById(R.id.InvertRL), prefs, KEY_INVERT_TILT);
        bindSwitch(findViewById(R.id.InvertUD), prefs, KEY_USE_BUTTONS);
        bindSwitch(findViewById(R.id.SaveScores), prefs, KEY_UPDATE_VOTES);
    }

    // Show the saved value on the switch and save any changes the user makes
    private void bindSwitch(Switch sw, SharedPreferences prefs, String key) {
        sw.setChecked(prefs.getBoolean(key, false));
        sw.setOnCheckedChangeListener((buttonView, isChecked) ->
                prefs.edit().putBoolean(key, isChecked).apply());
    }

    public void onBackPressed(View view) {
        Intent i = new Intent(getBaseContext(), Title.class);
        startActivity(i);
    }
}
