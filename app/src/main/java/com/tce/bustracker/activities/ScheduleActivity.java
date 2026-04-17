package com.tce.bustracker.activities;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import com.tce.bustracker.R;

public class ScheduleActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_schedule);

        Toolbar toolbar = findViewById(R.id.header).findViewById(R.id.toolbar); // Since I added a header, I'll adjust the layout to include a toolbar if needed or use the existing structure

        setupNavigation();
    }

    private void setupNavigation() {
        findViewById(R.id.nav_schedule).setOnClickListener(v -> {
            // Already here
        });

        findViewById(R.id.nav_alerts).setOnClickListener(v -> {
            startActivity(new Intent(this, AlertsActivity.class));
            overridePendingTransition(0, 0);
            finish();
        });

        findViewById(R.id.nav_help).setOnClickListener(v -> {
            startActivity(new Intent(this, HelpActivity.class));
            overridePendingTransition(0, 0);
            finish();
        });
    }
}