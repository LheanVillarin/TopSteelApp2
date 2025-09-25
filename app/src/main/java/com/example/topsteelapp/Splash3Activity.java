package com.example.topsteelapp;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;

import androidx.appcompat.app.AppCompatActivity;

public class Splash3Activity extends AppCompatActivity {
    private static final long DELAY = 1200;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash3);

        if (getSupportActionBar() != null) getSupportActionBar().hide();

        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            startActivity(new Intent(Splash3Activity.this, MainActivity.class));
            overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
            finish();
        }, DELAY);
    }
}
