package com.example.workerapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class homepage extends AppCompatActivity {

    ImageView profile;
    ImageView imgAgriculture, imgElectrician, imgPainter, imgPlumber,
            imgMehndi, imgEvent, imgSecurity, imgMaid,
            imgSweeper, imgCook, imgPestControl, imgGardener;

    String username, accountType;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_homepage);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Profile
        profile = findViewById(R.id.profile);

        // Category Images
        imgAgriculture = findViewById(R.id.agr1);
        imgElectrician = findViewById(R.id.ele);
        imgPainter = findViewById(R.id.paint);
        imgPlumber = findViewById(R.id.plum);
        imgMehndi = findViewById(R.id.artist);
        imgEvent = findViewById(R.id.eventmanage);
        imgSecurity = findViewById(R.id.gaurd);
        imgMaid = findViewById(R.id.domestichelper);
        imgSweeper = findViewById(R.id.Sweepername);
        imgCook = findViewById(R.id.hotelCook);
        imgPestControl = findViewById(R.id.insectkiller);
        imgGardener = findViewById(R.id.gardencare);

        // Get user data
        username = getIntent().getStringExtra("username");
        accountType = getIntent().getStringExtra("accountType");

        if (username == null) username = "Guest";
        if (accountType == null) accountType = "user";

        // Profile click
        profile.setOnClickListener(v -> {
            Intent intent;
            if ("worker".equalsIgnoreCase(accountType)) {
                intent = new Intent(homepage.this, profileworkActivity.class);
            } else {
                intent = new Intent(homepage.this, ProfileActivity.class);
            }
            intent.putExtra("username", username);
            startActivity(intent);
        });

        // Category clicks
        openActivity(imgAgriculture, AgricultureActivity2.class);
        openActivity(imgElectrician, electriActivity2.class);
        openActivity(imgPainter, PainterActivity2.class);
        openActivity(imgPlumber, plumbuActivity2.class);
        openActivity(imgMehndi, mehndiActivity.class);
        openActivity(imgEvent, EventActivity.class);
        openActivity(imgSecurity, securityActivity.class);
        openActivity(imgMaid, MaidActivity2.class);
        openActivity(imgSweeper, SweeperActivity2.class);
        openActivity(imgCook, cookActivity2.class);
        openActivity(imgPestControl, pestcontrolActivity2.class);
        openActivity(imgGardener, gardnerActivity2.class);
    }

    // Reusable method
    private void openActivity(ImageView imageView, Class<?> targetActivity) {
        imageView.setOnClickListener(v -> {
            Intent intent = new Intent(homepage.this, targetActivity);
            intent.putExtra("username", username);
            intent.putExtra("accountType", accountType);
            startActivity(intent);
        });
    }
}
