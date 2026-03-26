package com.example.workerapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.database.*;

import java.util.HashMap;

public class LoginActivity extends AppCompatActivity {

    EditText etUsername, etPassword;
    Button btnLogin;
    TextView tvSignup;

    DatabaseReference usersRef;
    DatabaseReference loginLogsRef;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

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
    }

    private void loginUser() {
        String username = etUsername.getText().toString().trim();
        String password = etPassword.getText().toString().trim();

        if (username.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, "Enter all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        usersRef.addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot snapshot) {

                for (DataSnapshot data : snapshot.getChildren()) {

                    String dbName = data.child("name").getValue(String.class);
                    String dbPassword = data.child("password").getValue(String.class);

                    if (dbName != null && dbPassword != null &&
                            dbName.equals(username) &&
                            dbPassword.equals(password)) {

                        // ✅ LOGIN SUCCESS

                        // 🔹 Save login info to database
                        DatabaseReference logRef = loginLogsRef.push();

                        HashMap<String, Object> logData = new HashMap<>();
                        logData.put("username", dbName);
                        logData.put("type", "user");
                        logData.put("timestamp", System.currentTimeMillis());

                        logRef.setValue(logData);

                        Toast.makeText(LoginActivity.this,
                                "Login Successful", Toast.LENGTH_SHORT).show();

                        Intent intent = new Intent(LoginActivity.this, homepage.class);
                        intent.putExtra("username", dbName);
                        intent.putExtra("accountType", "user");
                        startActivity(intent);
                        finish();
                        return;
                    }
                }

                Toast.makeText(LoginActivity.this,
                        "Invalid username or password", Toast.LENGTH_SHORT).show();
            }

            @Override
            public void onCancelled(DatabaseError error) {
                Toast.makeText(LoginActivity.this,
                        "Database error: " + error.getMessage(),
                        Toast.LENGTH_SHORT).show();
            }
        });
    }
}
