package com.example.workerapp;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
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
public class SearchActivity extends AppCompatActivity {
    private EditText etSearch;
    private Button btnSearch;
    private ListView lvResults;
    private DatabaseReference workersRef;
    private ArrayList<String> resultsList;
    private ArrayAdapter<String> adapter;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_search);
        
        com.google.android.material.appbar.MaterialToolbar toolbar = findViewById(R.id.toolbar);
        toolbar.setNavigationOnClickListener(v -> finish());

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        etSearch = findViewById(R.id.etSearch);
        btnSearch = findViewById(R.id.btnSearch);
        lvResults = findViewById(R.id.lvResults);
        workersRef = FirebaseDatabase.getInstance().getReference("workers");
        resultsList = new ArrayList<>();
        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, resultsList);
        lvResults.setAdapter(adapter);
        btnSearch.setOnClickListener(v -> {
            String query = etSearch.getText().toString().trim();
            if (query.isEmpty()) {
                Toast.makeText(SearchActivity.this, "Enter name or mobile to search", Toast.LENGTH_SHORT).show();
                return;
            }
            searchWorkers(query);
        });
    }
    private void searchWorkers(String query) {
        resultsList.clear();
        workersRef.addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot snapshot) {
                if (snapshot.exists()) {
                    for (DataSnapshot workerSnap : snapshot.getChildren()) {
                        Worker worker = workerSnap.getValue(Worker.class);
                        if (worker != null) {
                            // Search by name or mobile (case-insensitive)
                            if ((worker.getName() != null && worker.getName().toLowerCase().contains(query.toLowerCase()))
                                    || (worker.getMobile() != null && worker.getMobile().contains(query))) {
                                String info = "Name: " + worker.getName() +
                                        "\nMobile: " + worker.getMobile() +
                                        "\nAge: " + (worker.getAge() != null ? worker.getAge() : "N/A") +
                                        "\nAddress: " + (worker.getAddress() != null ? worker.getAddress() : "N/A") +
                                        "\nEducation: " + (worker.getEducation() != null ? worker.getEducation() : "N/A") +
                                        "\nSkills: " + (worker.getSkills() != null ? worker.getSkills() : "N/A") +
                                        "\nExperience: " + (worker.getExperience() != null ? worker.getExperience() : "N/A");
                                resultsList.add(info);
                            }
                        }
                    }
                    if (resultsList.isEmpty()) {
                        Toast.makeText(SearchActivity.this, "No worker found", Toast.LENGTH_SHORT).show();
                    }
                    adapter.notifyDataSetChanged();
                } else {
                    Toast.makeText(SearchActivity.this, "No workers available in database", Toast.LENGTH_SHORT).show();
                }
            }
            @Override
            public void onCancelled(DatabaseError error) {
                Toast.makeText(SearchActivity.this, "Firebase Error: " + error.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }
}
