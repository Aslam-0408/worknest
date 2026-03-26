package com.example.workerapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class hiringsignup extends AppCompatActivity {

    EditText etName, etEmail, etPassword, etMobile, etAddress;
    Button btnSignup;
    DatabaseReference usersRef;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_hiringsignup);

        // 🔹 Firebase reference
        usersRef = FirebaseDatabase.getInstance().getReference("users");

        // 🔹 UI binding
        etName = findViewById(R.id.TextName);
        etEmail = findViewById(R.id.TextEmail);
        etPassword = findViewById(R.id.TextPassword);
        etMobile = findViewById(R.id.TextMobile);
        etAddress = findViewById(R.id.TextAddress);
        btnSignup = findViewById(R.id.CreateAccount);

        btnSignup.setOnClickListener(v -> {

            String name = etName.getText().toString().trim();
            String email = etEmail.getText().toString().trim();
            String password = etPassword.getText().toString().trim();
            String mobile = etMobile.getText().toString().trim();
            String address = etAddress.getText().toString().trim();

            if (name.isEmpty() || email.isEmpty() || password.isEmpty()
                    || mobile.isEmpty() || address.isEmpty()) {

                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
                return;
            }

            // 🔹 Create user object
            User user = new User(name, email, password, mobile, address);

            // 🔹 SAVE USING AUTO-ID (BEST PRACTICE)
            usersRef.push().setValue(user)
                    .addOnSuccessListener(unused -> {
                        Toast.makeText(this, "Signup Successful", Toast.LENGTH_SHORT).show();
                        startActivity(new Intent(hiringsignup.this, LoginActivity.class));
                        finish();
                    })
                    .addOnFailureListener(e ->
                            Toast.makeText(this, "Error: " + e.getMessage(), Toast.LENGTH_LONG).show()
                    );
        });
    }
}
