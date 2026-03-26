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

import java.util.ArrayList;

public class WorkerListActivity extends AppCompatActivity {

    TextView workerListText;
    String skill; // skill to filter workers
    DatabaseReference databaseWorkers;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_worker_list);

        // Apply system bar insets
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        workerListText = findViewById(R.id.workerListText);

        // Get the skill passed from homepage
        skill = getIntent().getStringExtra("skill");
        if (skill == null) skill = "";

        // Firebase reference to "workers" node
        databaseWorkers = FirebaseDatabase.getInstance().getReference("workers");

        // Fetch workers
        fetchWorkersBySkill(skill);
    }

    private void fetchWorkersBySkill(String skill) {
        databaseWorkers.addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot snapshot) {
                ArrayList<String> workerInfoList = new ArrayList<>();

                for (DataSnapshot workerSnap : snapshot.getChildren()) {
                    Worker worker = workerSnap.getValue(Worker.class);
                    if (worker != null && worker.getSkills() != null &&
                            worker.getSkills().toLowerCase().contains(skill.toLowerCase())) {

                        String info = "Name: " + worker.getName() + "\n"
                                + "Mobile: " + worker.getMobile() + "\n"
                                + "Age: " + worker.getAge() + "\n"
                                + "Address: " + worker.getAddress() + "\n"
                                + "Education: " + worker.getEducation() + "\n"
                                + "Skills: " + worker.getSkills() + "\n"
                                + "Experience: " + worker.getExperience() + "\n\n";

                        workerInfoList.add(info);
                    }
                }

                if (workerInfoList.isEmpty()) {
                    workerListText.setText("No workers found for skill: " + skill);
                } else {
                    StringBuilder builder = new StringBuilder();
                    for (String s : workerInfoList) builder.append(s);
                    workerListText.setText(builder.toString());
                }
            }

            @Override
            public void onCancelled(DatabaseError error) {
                Toast.makeText(WorkerListActivity.this, "Failed to load data", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
