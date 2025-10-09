package com.example.topsteelapp;

import android.os.Bundle;
import android.widget.ImageButton;

import androidx.appcompat.app.AppCompatActivity;

public class AboutUsActivity extends AppCompatActivity {

    ImageButton btnBack; // Declare the button

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_about_us);

        // Connect btnBack to your XML ID
        btnBack = findViewById(R.id.btnBack);

        // Back button → balik sa MainActivity
        btnBack.setOnClickListener(v -> finish());
    }
}
