package com.example.workerapp;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.textfield.TextInputLayout;
import com.google.firebase.database.*;

import java.util.HashMap;

public class LoginActivity extends AppCompatActivity {

    private TextInputLayout tilUsername, tilPassword;
    private EditText etUsername, etPassword;
    private Button btnLogin;
    private TextView tvSignup;

    private DatabaseReference usersRef;
    private DatabaseReference loginLogsRef;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        tilUsername = findViewById(R.id.tilUsername);
        tilPassword = findViewById(R.id.tilPassword);
        etUsername = findViewById(R.id.etUsername);
        etPassword = findViewById(R.id.etPassword);
        btnLogin = findViewById(R.id.btnLogin);
        tvSignup = findViewById(R.id.tvSignup);

        // 🔹 References
        usersRef = FirebaseDatabase.getInstance().getReference("users");
        loginLogsRef = FirebaseDatabase.getInstance().getReference("loginLogs");

        btnLogin.setOnClickListener(v -> loginUser());

        tvSignup.setOnClickListener(v ->
                startActivity(new Intent(this, hiringsignup.class)));

        // Real-time validation clearing
        setupTextWatchers();
    }

    private void setupTextWatchers() {
        etUsername.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void onTextChanged(CharSequence s, int start, int before, int count) {
                tilUsername.setError(null);
            }
            @Override public void afterTextChanged(Editable s) {}
        });

        etPassword.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void onTextChanged(CharSequence s, int start, int before, int count) {
                tilPassword.setError(null);
            }
            @Override public void afterTextChanged(Editable s) {}
        });
    }

    private void loginUser() {
        String username = etUsername.getText().toString().trim();
        String password = etPassword.getText().toString().trim();

        // 🔹 VALIDATION
        boolean isValid = true;
        if (ValidationUtils.isEmpty(username)) {
            tilUsername.setError("Username is required");
            isValid = false;
        }
        if (ValidationUtils.isEmpty(password)) {
            tilPassword.setError("Password is required");
            isValid = false;
        } else if (!ValidationUtils.isValidPassword(password)) {
            tilPassword.setError("Password must be at least 6 characters");
            isValid = false;
        }

        if (!isValid) return;

        // Progress indicator could be added here
        btnLogin.setEnabled(false);
        btnLogin.setText("Logging in...");

        usersRef.addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot snapshot) {
                btnLogin.setEnabled(true);
                btnLogin.setText("Login");

                for (DataSnapshot data : snapshot.getChildren()) {

                    String dbName = data.child("name").getValue(String.class);
                    String dbPassword = data.child("password").getValue(String.class);

                    if (dbName != null && dbPassword != null &&
                            dbName.equalsIgnoreCase(username) &&
                            dbPassword.equals(password)) {

                        // ✅ LOGIN SUCCESS
                        DatabaseReference logRef = loginLogsRef.push();
                        HashMap<String, Object> logData = new HashMap<>();
                        logData.put("username", dbName);
                        logData.put("type", "user");
                        logData.put("timestamp", System.currentTimeMillis());

                        logRef.setValue(logData);

                        Toast.makeText(LoginActivity.this, "Login Successful", Toast.LENGTH_SHORT).show();

                        Intent intent = new Intent(LoginActivity.this, homepage.class);
                        intent.putExtra("username", dbName);
                        intent.putExtra("accountType", "user");
                        startActivity(intent);
                        finish();
                        return;
                    }
                }

                Toast.makeText(LoginActivity.this, "Invalid username or password", Toast.LENGTH_SHORT).show();
            }

            @Override
            public void onCancelled(DatabaseError error) {
                btnLogin.setEnabled(true);
                btnLogin.setText("Login");
                Toast.makeText(LoginActivity.this, "Database error: " + error.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }
}
