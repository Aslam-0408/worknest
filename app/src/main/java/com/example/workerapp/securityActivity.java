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

public class securityActivity extends AppCompatActivity {

    private TextView securityInfo;
    private DatabaseReference workersRef;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_security);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        securityInfo = findViewById(R.id.securityInfo);

        // Firebase reference
        workersRef = FirebaseDatabase.getInstance().getReference("workers");

        fetchSecurityWorkers();
    }

    private void fetchSecurityWorkers() {
        // One-time read of all workers
        workersRef.addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot snapshot) {
                StringBuilder builder = new StringBuilder();

                if (snapshot.exists()) {
                    for (DataSnapshot data : snapshot.getChildren()) {
                        Worker worker = data.getValue(Worker.class);

                        // Filter for workers with "Security" in skills (case-insensitive)
                        if (worker != null && worker.getSkills() != null &&
                                worker.getSkills().toLowerCase().contains("security")) {

                            builder.append("Name: ").append(worker.getName()).append("\n")
                                    .append("Mobile: ").append(worker.getMobile()).append("\n")
                                    .append("Age: ").append(worker.getAge() != null ? worker.getAge() : "N/A").append("\n")
                                    .append("Address: ").append(worker.getAddress() != null ? worker.getAddress() : "N/A").append("\n")
                                    .append("Education: ").append(worker.getEducation() != null ? worker.getEducation() : "N/A").append("\n")
                                    .append("Skills: ").append(worker.getSkills()).append("\n")
                                    .append("Experience: ").append(worker.getExperience() != null ? worker.getExperience() : "N/A").append("\n\n");
                        }
                    }
                }

                if (builder.length() == 0) {
                    builder.append("No security guards found.");
                }

                securityInfo.setText(builder.toString());
            }

            @Override
            public void onCancelled(DatabaseError error) {
                Toast.makeText(securityActivity.this, "Firebase Error: " + error.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }
}
