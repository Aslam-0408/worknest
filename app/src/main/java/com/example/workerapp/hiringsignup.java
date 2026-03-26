package com.example.workerapp;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.textfield.TextInputLayout;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class hiringsignup extends AppCompatActivity {

    private TextInputLayout tilName, tilEmail, tilPassword, tilMobile, tilAddress;
    private EditText etName, etEmail, etPassword, etMobile, etAddress;
    private Button btnSignup;
    private DatabaseReference usersRef;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_hiringsignup);

        usersRef = FirebaseDatabase.getInstance().getReference("users");

        com.google.android.material.appbar.MaterialToolbar toolbar = findViewById(R.id.toolbar);
        toolbar.setNavigationOnClickListener(v -> finish());

        tilName = findViewById(R.id.tilName);
        tilEmail = findViewById(R.id.tilEmail);
        tilPassword = findViewById(R.id.tilPass);
        tilMobile = findViewById(R.id.tilMob);
        tilAddress = findViewById(R.id.tilAddr);

        etName = findViewById(R.id.name);
        etEmail = findViewById(R.id.email);
        etPassword = findViewById(R.id.password);
        etMobile = findViewById(R.id.mobile);
        etAddress = findViewById(R.id.address);
        btnSignup = findViewById(R.id.signup);

        setupTextWatchers();

        btnSignup.setOnClickListener(v -> signupUser());
    }

    private void setupTextWatchers() {
        etName.addTextChangedListener(new SimpleTextWatcher(tilName));
        etEmail.addTextChangedListener(new SimpleTextWatcher(tilEmail));
        etPassword.addTextChangedListener(new SimpleTextWatcher(tilPassword));
        etMobile.addTextChangedListener(new SimpleTextWatcher(tilMobile));
        etAddress.addTextChangedListener(new SimpleTextWatcher(tilAddress));
    }

    private void signupUser() {
        String name = etName.getText().toString().trim();
        String email = etEmail.getText().toString().trim();
        String password = etPassword.getText().toString().trim();
        String mobile = etMobile.getText().toString().trim();
        String address = etAddress.getText().toString().trim();

        boolean isValid = true;
        if (ValidationUtils.isEmpty(name)) {
            tilName.setError("Name is required");
            isValid = false;
        }
        if (!ValidationUtils.isValidEmail(email)) {
            tilEmail.setError("Valid email is required");
            isValid = false;
        }
        if (!ValidationUtils.isValidPassword(password)) {
            tilPassword.setError("Password must be at least 6 characters");
            isValid = false;
        }
        if (!ValidationUtils.isValidMobile(mobile)) {
            tilMobile.setError("10-digit mobile number required");
            isValid = false;
        }
        if (ValidationUtils.isEmpty(address)) {
            tilAddress.setError("Address is required");
            isValid = false;
        }

        if (!isValid) return;

        User user = new User(name, email, password, mobile, address);
        usersRef.push().setValue(user)
                .addOnSuccessListener(unused -> {
                    Toast.makeText(this, "Signup Successful", Toast.LENGTH_SHORT).show();
                    Intent intent = new Intent(hiringsignup.this, homepage.class);
                    intent.putExtra("username", name);
                    intent.putExtra("accountType", "user");
                    intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                    startActivity(intent);
                    finish();
                })
                .addOnFailureListener(e ->
                        Toast.makeText(this, "Error: " + e.getMessage(), Toast.LENGTH_LONG).show()
                );
    }

    private static class SimpleTextWatcher implements TextWatcher {
        private final TextInputLayout til;
        public SimpleTextWatcher(TextInputLayout til) { this.til = til; }
        @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
        @Override public void onTextChanged(CharSequence s, int start, int before, int count) {
            til.setError(null);
        }
        @Override public void afterTextChanged(Editable s) {}
    }
}
