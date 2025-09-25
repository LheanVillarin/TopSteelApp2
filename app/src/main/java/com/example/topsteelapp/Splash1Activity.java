package com.example.topsteelapp;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;

import androidx.appcompat.app.AppCompatActivity;

public class Splash1Activity extends AppCompatActivity {
    private static final long DELAY = 700; // ms

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash1);

        if (getSupportActionBar() != null) getSupportActionBar().hide();

        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            startActivity(new Intent(Splash1Activity.this, Splash2Activity.class));
            overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
            finish();
        }, DELAY);
    }
}
