package com.example.workerapp;

import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import java.util.ArrayList;
import java.util.List;

public class WorkerListActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private WorkerAdapter adapter;
    private List<Worker> workerList;
    private ProgressBar progressBar;
    private LinearLayout tvNoData;
    private String category;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_worker_list);

        category = getIntent().getStringExtra("category");
        if (category == null) category = "Workers";

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle(category);
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }
        toolbar.setNavigationOnClickListener(v -> finish());

        recyclerView = findViewById(R.id.recyclerViewWorkers);
        progressBar = findViewById(R.id.progressBar);
        tvNoData = findViewById(R.id.tvNoData);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        workerList = new ArrayList<>();
        adapter = new WorkerAdapter(this, workerList);
        recyclerView.setAdapter(adapter);

        loadWorkers();
    }

    private void loadWorkers() {
        progressBar.setVisibility(View.VISIBLE);
        DatabaseReference workersRef = FirebaseDatabase.getInstance().getReference("workers");

        workersRef.addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot snapshot) {
                progressBar.setVisibility(View.GONE);
                workerList.clear();

                for (DataSnapshot data : snapshot.getChildren()) {
                    Worker worker = data.getValue(Worker.class);
                    if (worker != null && worker.getSkills() != null &&
                            worker.getSkills().toLowerCase().contains(category.toLowerCase())) {
                        workerList.add(worker);
                    }
                }

                if (workerList.isEmpty()) {
                    tvNoData.setVisibility(View.VISIBLE);
                } else {
                    tvNoData.setVisibility(View.GONE);
                }
                adapter.notifyDataSetChanged();
            }

            @Override
            public void onCancelled(DatabaseError error) {
                progressBar.setVisibility(View.GONE);
                Toast.makeText(WorkerListActivity.this, "Error: " + error.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }
}
