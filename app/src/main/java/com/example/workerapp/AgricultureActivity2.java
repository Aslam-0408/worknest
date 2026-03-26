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

public class AgricultureActivity2 extends AppCompatActivity {

    TextView agriInfo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_agriculture2);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        agriInfo = findViewById(R.id.agriInfo);

        // Load agriculture workers from Firebase
        loadWorkersBySkill("Agriculture", agriInfo);
    }

    /**
     * Generic method to load workers from Firebase by skill
     */

    private void loadWorkersBySkill(String skill, TextView textView) {
        DatabaseReference workersRef = FirebaseDatabase.getInstance().getReference("workers");

        workersRef.addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot snapshot) {
                StringBuilder builder = new StringBuilder();

                for (DataSnapshot workerSnap : snapshot.getChildren()) {
                    Worker worker = workerSnap.getValue(Worker.class);

                    if (worker != null && worker.getSkills() != null &&
                            worker.getSkills().toLowerCase().contains(skill.toLowerCase())) {

                        builder.append("Name: ").append(worker.getName()).append("\n")
                                .append("Mobile: ").append(worker.getMobile()).append("\n")
                                .append("Age: ").append(worker.getAge()).append("\n")
                                .append("Address: ").append(worker.getAddress()).append("\n")
                                .append("Education: ").append(worker.getEducation()).append("\n")
                                .append("Skills: ").append(worker.getSkills()).append("\n")
                                .append("Experience: ").append(worker.getExperience()).append("\n\n");
                    }
                }

                if (builder.length() == 0) {
                    builder.append("No agriculture workers found.");
                }

                textView.setText(builder.toString());
            }

            @Override
            public void onCancelled(DatabaseError error) {
                Toast.makeText(AgricultureActivity2.this, "Error: " + error.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }
}
