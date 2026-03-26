package com.example.workerapp;

import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

public class profileworkActivity extends AppCompatActivity {

    private TextView tvName, tvEmail, tvMobile, tvAddress, tvAge, tvEducation, tvSkills, tvExperience;
    private DatabaseReference workersRef;
    private String username; // get username from homepage

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_profilework);

        // Adjust for system bars
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Initialize Toolbar
        com.google.android.material.appbar.MaterialToolbar toolbar = findViewById(R.id.toolbar);
        toolbar.setNavigationOnClickListener(v -> finish());

        tvName = findViewById(R.id.tvName);
        tvMobile = findViewById(R.id.tvMobile);
        tvSkills = findViewById(R.id.tvSkills);
        tvAddress = findViewById(R.id.tvAddress);

        findViewById(R.id.btnLogout).setOnClickListener(v -> {
            android.content.Intent intent = new android.content.Intent(profileworkActivity.this, MainActivity.class);
            intent.addFlags(android.content.Intent.FLAG_ACTIVITY_NEW_TASK | android.content.Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            finish();
        });

        // Firebase reference to "workers" node
        workersRef = FirebaseDatabase.getInstance().getReference("workers");

        // Get username from intent
        username = getIntent().getStringExtra("username");

        if (username != null && !username.isEmpty()) {
            fetchWorkerProfile(username);
        }
    }

    private void fetchWorkerProfile(String username) {
        // Query Firebase for worker by name
        workersRef.orderByChild("name").equalTo(username)
                .addListenerForSingleValueEvent(new ValueEventListener() {
                    @Override
                    public void onDataChange(DataSnapshot snapshot) {
                        if (snapshot.exists()) {
                            for (DataSnapshot workerSnap : snapshot.getChildren()) {
                                Worker worker = workerSnap.getValue(Worker.class);

                                if (worker != null) {
                                    tvName.setText(worker.getName());
                                    tvMobile.setText(worker.getMobile());
                                    tvSkills.setText(worker.getSkills());
                                    tvAddress.setText(worker.getAddress());
                                }
                                break; // Only first match
                            }
                        } else {
                            Toast.makeText(profileworkActivity.this, "Worker not found", Toast.LENGTH_SHORT).show();
                        }
                    }

                    @Override
                    public void onCancelled(DatabaseError error) {
                        Toast.makeText(profileworkActivity.this, "Firebase Error: " + error.getMessage(), Toast.LENGTH_SHORT).show();
                    }
                });
    }
}
