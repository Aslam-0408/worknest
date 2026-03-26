package com.example.workerapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.card.MaterialCardView;

public class homepage extends AppCompatActivity {

    private MaterialCardView cardAgriculture, cardElectrician, cardPainter, cardPlumber,
            cardMehndi, cardEvent, cardSecurity, cardMaid, cardCook;

    private String username, accountType;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_homepage);

        // Category Cards
        cardAgriculture = findViewById(R.id.agri);
        cardElectrician = findViewById(R.id.electrician);
        cardPainter = findViewById(R.id.painter);
        cardPlumber = findViewById(R.id.plumber);
        cardMehndi = findViewById(R.id.mehandi);
        cardEvent = findViewById(R.id.manager);
        cardSecurity = findViewById(R.id.security);
        cardMaid = findViewById(R.id.housemaid);
        cardCook = findViewById(R.id.cook);

        // Get user data
        username = getIntent().getStringExtra("username");
        accountType = getIntent().getStringExtra("accountType");

        if (username == null) username = "Guest";
        if (accountType == null) accountType = "user";

        // Category clicks redirecting to a single dynamic activity
        setupCategoryClicks();

        // Bottom Navigation
        setupBottomNavigation();
    }

    private void setupCategoryClicks() {
        openCategory(cardAgriculture, "Agriculture");
        openCategory(cardElectrician, "Electrician");
        openCategory(cardPainter, "Painter");
        openCategory(cardPlumber, "Plumber");
        openCategory(cardMehndi, "Mehandi");
        openCategory(cardEvent, "Event Manager");
        openCategory(cardSecurity, "Security");
        openCategory(cardMaid, "Maid");
        openCategory(cardCook, "Cook");
    }

    private void openCategory(MaterialCardView card, String category) {
        card.setOnClickListener(v -> {
            Intent intent = new Intent(homepage.this, WorkerListActivity.class);
            intent.putExtra("category", category);
            intent.putExtra("username", username);
            intent.putExtra("accountType", accountType);
            startActivity(intent);
        });
    }

    private void setupBottomNavigation() {
        BottomNavigationView bottomNav = findViewById(R.id.bottomNav);
        bottomNav.setOnItemSelectedListener(item -> {
            int id = item.getItemId();
            if (id == R.id.homeTab) {
                return true;
            } else if (id == R.id.profileTab) {
                Intent intent;
                if ("worker".equalsIgnoreCase(accountType)) {
                    intent = new Intent(homepage.this, profileworkActivity.class);
                } else {
                    intent = new Intent(homepage.this, ProfileActivity.class);
                }
                intent.putExtra("username", username);
                startActivity(intent);
                return true;
            } else if (id == R.id.searchTab) {
                startActivity(new Intent(this, SearchActivity.class));
                return true;
            } else if (id == R.id.historyTab || id == R.id.notificationTab) {
                Toast.makeText(this, "Coming Soon!", Toast.LENGTH_SHORT).show();
                return true;
            }
            return false;
        });
    }
}
