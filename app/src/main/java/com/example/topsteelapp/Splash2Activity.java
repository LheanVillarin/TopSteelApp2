package com.example.topsteelapp;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;

import androidx.appcompat.app.AppCompatActivity;

public class Splash2Activity extends AppCompatActivity {
    private static final long DELAY = 800;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash2);

        if (getSupportActionBar() != null) getSupportActionBar().hide();

        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            startActivity(new Intent(Splash2Activity.this, Splash3Activity.class));
            overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
            finish();
        }, DELAY);
    }
}
