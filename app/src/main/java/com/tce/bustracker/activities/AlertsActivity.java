package com.tce.bustracker.activities;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tce.bustracker.R;

public class AlertsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_alerts);

        setupNavigation();
    }

    private void setupNavigation() {
        findViewById(R.id.nav_schedule).setOnClickListener(v -> {
            startActivity(new Intent(this, ScheduleActivity.class));
            overridePendingTransition(0, 0);
            finish();
        });

        findViewById(R.id.nav_alerts).setOnClickListener(v -> {
            // Already here
        });

        findViewById(R.id.nav_help).setOnClickListener(v -> {
            startActivity(new Intent(this, HelpActivity.class));
            overridePendingTransition(0, 0);
            finish();
        });
    }
}