package com.example.workerapp;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class popuppage2 extends AppCompatActivity {
    private android.view.View workerBtn, hiringBtn;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_popuppage2);

        com.google.android.material.appbar.MaterialToolbar toolbar = findViewById(R.id.toolbar);
        toolbar.setNavigationOnClickListener(v -> finish());

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        workerBtn = findViewById(R.id.workerBtn);
        hiringBtn = findViewById(R.id.hiringBtn);
        workerBtn.setOnClickListener(v -> startActivity(new Intent(popuppage2.this, workersignup.class)));
        hiringBtn.setOnClickListener(v -> startActivity(new Intent(popuppage2.this, hiringsignup.class)));
    }
}
