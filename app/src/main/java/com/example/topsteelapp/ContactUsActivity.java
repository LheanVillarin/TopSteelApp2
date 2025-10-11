package com.example.topsteelapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class ContactUsActivity extends AppCompatActivity {

    EditText etName, etEmail, etMessage;
    Button btnSubmit;
    ImageButton btnBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_contact_us);

        etName = findViewById(R.id.etName);
        etEmail = findViewById(R.id.etEmail);
        etMessage = findViewById(R.id.etMessage);
        btnSubmit = findViewById(R.id.btnSubmit);
        btnBack = findViewById(R.id.btnBack); // ✅ initialize back button

        // 🔙 Back button listener
        btnBack.setOnClickListener(v -> onBackPressed());

        // ✅ Submit button listener
        btnSubmit.setOnClickListener(v -> {
            String name = etName.getText().toString().trim();
            String email = etEmail.getText().toString().trim();
            String message = etMessage.getText().toString().trim();

            if (name.isEmpty() || email.isEmpty() || message.isEmpty()) {
                Toast.makeText(ContactUsActivity.this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            } else {
                // ✅ Show custom success dialog instead of Toast
                MessageDialog.newInstance(
                        "Message Sent",
                        "Message submitted. Thank you!"
                ).show(getSupportFragmentManager(), "msg_dialog");

                // ✅ Clear input fields
                etName.setText("");
                etEmail.setText("");
                etMessage.setText("");
            }
        });
    }
}
