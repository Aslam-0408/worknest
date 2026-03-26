package com.example.workerapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class workersignup extends AppCompatActivity {

    private EditText etName, etEmail, etPassword, etMobile, etAge, etAddress, etEducation, etSkills, etExperience;
    private Button btnCreate;
    private DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_workersignup);

        // Adjust for system bars
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Initialize all EditText fields
        etName = findViewById(R.id.Name);
        etEmail = findViewById(R.id.Email);
        etPassword = findViewById(R.id.TextPassword);
        etMobile = findViewById(R.id.Mobile);
        etAge = findViewById(R.id.Age);
        etAddress = findViewById(R.id.Address);
        etEducation = findViewById(R.id.Education);
        etSkills = findViewById(R.id.Skills);
        etExperience = findViewById(R.id.WorkExperience);

        btnCreate = findViewById(R.id.BtnCreateAccount);
        dbHelper = new DatabaseHelper(this);

        // Signup button click
        btnCreate.setOnClickListener(v -> {
            String name = etName.getText().toString().trim();
            String email = etEmail.getText().toString().trim();
            String password = etPassword.getText().toString().trim();
            String mobile = etMobile.getText().toString().trim();
            String age = etAge.getText().toString().trim();
            String address = etAddress.getText().toString().trim();
            String education = etEducation.getText().toString().trim();
            String skills = etSkills.getText().toString().trim();
            String experience = etExperience.getText().toString().trim();

            // ✅ Validate required fields
            if (name.isEmpty() || email.isEmpty() || password.isEmpty()) {
                Toast.makeText(workersignup.this, "Please fill all required fields", Toast.LENGTH_SHORT).show();
                return;
            }

            // Insert into SQLite
            boolean inserted = dbHelper.insertWorker(name, email, password, mobile, age, address, education, skills, experience);
            if (inserted) {
                Toast.makeText(workersignup.this, "Worker Registered Successfully", Toast.LENGTH_SHORT).show();

                // Go to homepage
                Intent intent = new Intent(workersignup.this, homepage.class);
                intent.putExtra("username", name);
                intent.putExtra("accountType", "worker");
                startActivity(intent);
                finish();
            } else {
                Toast.makeText(workersignup.this, "Registration Failed. Try again.", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
