package com.example.workerapp;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
public class popuppage2 extends MainActivity {
    private Button workerBtn, hiringBtn;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_popuppage2);
        // Adjust layout for system bars
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        workerBtn = findViewById(R.id.workerBtn);
        hiringBtn = findViewById(R.id.hiringBtn);
        // Navigate to Worker Signup
        workerBtn.setOnClickListener(v -> {
            Intent workerIntent = new Intent(popuppage2.this, workersignup.class);
            startActivity(workerIntent);
        });
        // Navigate to Hiring Signup
        hiringBtn.setOnClickListener(v -> {
            Intent hiringIntent = new Intent(popuppage2.this, hiringsignup.class);
            startActivity(hiringIntent);
        });
    }
}
