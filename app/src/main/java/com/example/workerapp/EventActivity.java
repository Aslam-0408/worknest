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

public class EventActivity extends AppCompatActivity {

    private TextView eventManagerInfo;
    private DatabaseReference workersRef;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_event);

        // Adjust for system bars
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        eventManagerInfo = findViewById(R.id.eventManagerInfo);

        // Firebase reference
        workersRef = FirebaseDatabase.getInstance().getReference("workers");

        fetchEventManagers();
    }

    private void fetchEventManagers() {
        // One-time read of all workers
        workersRef.addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot snapshot) {
                StringBuilder builder = new StringBuilder();

                if (snapshot.exists()) {
                    for (DataSnapshot data : snapshot.getChildren()) {
                        Worker worker = data.getValue(Worker.class);

                        // Filter for Event Manager skill (case-insensitive)
                        if (worker != null && worker.getSkills() != null &&
                                worker.getSkills().toLowerCase().contains("event manager")) {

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

                // No event managers found
                if (builder.length() == 0) {
                    builder.append("No event managers found.");
                }

                eventManagerInfo.setText(builder.toString());
            }

            @Override
            public void onCancelled(DatabaseError error) {
                Toast.makeText(EventActivity.this,
                        "Firebase Error: " + error.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }
}
