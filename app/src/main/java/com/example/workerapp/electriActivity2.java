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

public class electriActivity2 extends AppCompatActivity {

    private TextView electricianInfo;
    private DatabaseReference workersRef;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_electri2);

        // Adjust for system bars
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        electricianInfo = findViewById(R.id.electricianInfo);

        // Firebase reference
        workersRef = FirebaseDatabase.getInstance().getReference("workers");

        // Fetch electrician workers from Firebase
        fetchElectricianWorkers();
    }

    private void fetchElectricianWorkers() {
        workersRef.addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot snapshot) {
                StringBuilder builder = new StringBuilder();

                if (snapshot.exists()) {
                    for (DataSnapshot workerSnap : snapshot.getChildren()) {
                        Worker worker = workerSnap.getValue(Worker.class);

                        // Filter for "Electrician" skill (case-insensitive)
                        if (worker != null && worker.getSkills() != null &&
                                worker.getSkills().toLowerCase().contains("electrician")) {

                            builder.append("Name: ").append(worker.getName()).append("\n")
                                    .append("Mobile: ").append(worker.getMobile()).append("\n")
                                    .append("Age: ").append(worker.getAge()).append("\n")
                                    .append("Address: ").append(worker.getAddress()).append("\n")
                                    .append("Education: ").append(worker.getEducation()).append("\n")
                                    .append("Skills: ").append(worker.getSkills()).append("\n")
                                    .append("Experience: ").append(worker.getExperience()).append("\n\n");
                        }
                    }
                }

                // No electricians found
                if (builder.length() == 0) {
                    builder.append("No electrician workers found.");
                }

                electricianInfo.setText(builder.toString());
            }

            @Override
            public void onCancelled(DatabaseError error) {
                Toast.makeText(electriActivity2.this,
                        "Firebase Error: " + error.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }
}
