package com.example.workerapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class MainActivity extends AppCompatActivity {

    Button login;
    TextView createaccount;
    EditText etusername, etpassword;

    public FirebaseHelper firebaseHelper;

    // 🔹 Firebase reference
    DatabaseReference databaseRef;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // 🔹 Views
        login = findViewById(R.id.login);
        createaccount = findViewById(R.id.createaccount);
        etusername = findViewById(R.id.entername);
        etpassword = findViewById(R.id.password);

        firebaseHelper = new FirebaseHelper();

        // 🔹 Initialize Firebase Realtime Database
        databaseRef = FirebaseDatabase.getInstance().getReference("loginLogs");

        // 🔹 Create account
        createaccount.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, popuppage2.class));
        });

        // 🔹 Login
        login.setOnClickListener(v -> {
            String emailOrUsername = etusername.getText().toString().trim();
            String password = etpassword.getText().toString().trim();

            if (emailOrUsername.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Please enter all fields", Toast.LENGTH_SHORT).show();
                return;
            }

            // 🔐 First check in workers
            firebaseHelper.login(emailOrUsername, password, "worker", (success, msg) -> {
                if (success) {

                    // ✅ ADD DATA TO FIREBASE
                    databaseRef.push().child("username").setValue(msg);
                    databaseRef.child("lastLoginType").setValue("worker");

                    goToHome(msg, "worker");

                } else {
                    // 🔐 If not worker → check user
                    firebaseHelper.login(emailOrUsername, password, "user", (success2, msg2) -> {
                        if (success2) {

                            // ✅ ADD DATA TO FIREBASE
                            databaseRef.push().child("username").setValue(msg2);
                            databaseRef.child("lastLoginType").setValue("user");

                            goToHome(msg2, "user");
                        } else {
                            Toast.makeText(this, "Invalid username or password", Toast.LENGTH_SHORT).show();
                        }
                    });
                }
            });
        });
    }

    private void goToHome(String username, String accountType) {
        Toast.makeText(this, "Login Successful", Toast.LENGTH_SHORT).show();
        Intent intent = new Intent(MainActivity.this, homepage.class);
        intent.putExtra("username", username);
        intent.putExtra("accountType", accountType);
        startActivity(intent);
        finish();
    }
}
