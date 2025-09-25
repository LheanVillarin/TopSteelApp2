package com.example.topsteelapp;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {

    EditText etEmail, etPassword;
    Button btnLogin, btnGoogle;
    CheckBox cbRemember;
    TextView tvRegister;
    public static final String PREFS_NAME = "MyAppPrefs";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        // Bind views
        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        btnLogin = findViewById(R.id.btnLogin);
        btnGoogle = findViewById(R.id.btnGoogle);
        cbRemember = findViewById(R.id.cbRemember);
        tvRegister = findViewById(R.id.tvRegister);

        // Login button
        btnLogin.setOnClickListener(v -> {
            String email = etEmail.getText().toString().trim();
            String pass = etPassword.getText().toString().trim();

            if (email.isEmpty() || pass.isEmpty()) {
                Toast.makeText(this, "Please enter email and password", Toast.LENGTH_SHORT).show();
            } else {
                // TODO: real login logic dito
                Toast.makeText(this, "Login successful", Toast.LENGTH_SHORT).show();

                // Save login state
                SharedPreferences prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);
                prefs.edit().putBoolean("isLoggedIn", true).apply();

                // Send result back to MainActivity
                setResult(RESULT_OK);
                finish(); // bumalik sa MainActivity
            }
        });

        // Google login
        btnGoogle.setOnClickListener(v -> {
            Toast.makeText(this, "Google login not implemented yet", Toast.LENGTH_SHORT).show();
        });

        // Remember me
        cbRemember.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked) {
                Toast.makeText(this, "Remember me enabled", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Remember me disabled", Toast.LENGTH_SHORT).show();
            }
        });

        // Register link
        tvRegister.setOnClickListener(v -> {
            // Pang RegisterActivity
            Intent intent = new Intent(LoginActivity.this, RegisterActivity.class);
            startActivity(intent);
        });
    }
}
