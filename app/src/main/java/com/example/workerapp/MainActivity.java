package com.example.workerapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

public class MainActivity extends AppCompatActivity {

    Button login;
    TextView createaccount;
    EditText etusername, etpassword;

    DatabaseReference workersRef;
    DatabaseReference usersRef;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        login         = findViewById(R.id.login);
        createaccount = findViewById(R.id.createaccount);
        etusername    = findViewById(R.id.entername);
        etpassword    = findViewById(R.id.password);

        workersRef = FirebaseDatabase.getInstance().getReference("workers");
        usersRef   = FirebaseDatabase.getInstance().getReference("users");

        // Create account → pick Worker or Recruiter
        createaccount.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, popuppage2.class)));

        login.setOnClickListener(v -> {
            String username = etusername.getText().toString().trim();
            String password = etpassword.getText().toString().trim();

            if (username.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Please enter all fields", Toast.LENGTH_SHORT).show();
                return;
            }
            login.setEnabled(false);
            login.setText("Logging in...");
            checkLogin(username, password);
        });
    }

    private void checkLogin(String username, String password) {
        // First check workers
        workersRef.addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot snapshot) {
                for (DataSnapshot data : snapshot.getChildren()) {
                    String dbName = data.child("name").getValue(String.class);
                    String dbPass = data.child("password").getValue(String.class);
                    if (dbName != null && dbPass != null &&
                            dbName.equalsIgnoreCase(username) && dbPass.equals(password)) {
                        goToHome(dbName, "worker");
                        return;
                    }
                }
                // Then check users
                checkUserLogin(username, password);
            }

            @Override
            public void onCancelled(DatabaseError error) {
                resetLoginButton();
                Toast.makeText(MainActivity.this, "Error: " + error.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void checkUserLogin(String username, String password) {
        usersRef.addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot snapshot) {
                for (DataSnapshot data : snapshot.getChildren()) {
                    String dbName = data.child("name").getValue(String.class);
                    String dbPass = data.child("password").getValue(String.class);
                    if (dbName != null && dbPass != null &&
                            dbName.equalsIgnoreCase(username) && dbPass.equals(password)) {
                        goToHome(dbName, "user");
                        return;
                    }
                }
                resetLoginButton();
                Toast.makeText(MainActivity.this, "Invalid username or password", Toast.LENGTH_SHORT).show();
            }

            @Override
            public void onCancelled(DatabaseError error) {
                resetLoginButton();
                Toast.makeText(MainActivity.this, "Error: " + error.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void goToHome(String username, String accountType) {
        Toast.makeText(this, "Welcome back, " + username + "!", Toast.LENGTH_SHORT).show();
        Intent intent = new Intent(MainActivity.this, homepage.class);
        intent.putExtra("username", username);
        intent.putExtra("accountType", accountType);
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish();
    }

    private void resetLoginButton() {
        login.setEnabled(true);
        login.setText("Log in");
    }
}
