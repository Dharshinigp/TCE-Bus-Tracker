package com.tce.bustracker.activities;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import com.tce.bustracker.R;
import com.tce.bustracker.utils.DatabaseHelper;
import com.tce.bustracker.utils.NotificationHelper;
import com.tce.bustracker.utils.SmsUtils;

public class AdminDashboardActivity extends AppCompatActivity {

    private DatabaseHelper db;
    private TextView tvTotalBuses, tvActiveBuses, tvDelayedBuses, tvInactiveBuses, tvTotalRoutes, tvTotalDrivers;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_dashboard);

        db = new DatabaseHelper(this);
        
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        // Initialize Stat Views
        tvTotalBuses = findViewById(R.id.tvTotalBuses);
        tvActiveBuses = findViewById(R.id.tvActiveBuses);
        tvDelayedBuses = findViewById(R.id.tvDelayedBuses);
        tvInactiveBuses = findViewById(R.id.tvInactiveBuses);
        tvTotalRoutes = findViewById(R.id.tvTotalRoutes);
        tvTotalDrivers = findViewById(R.id.tvTotalDrivers);

        // Navigation Buttons
        findViewById(R.id.btnBusSchedule).setOnClickListener(v -> {
            startActivity(new Intent(this, ScheduleActivity.class));
        });

        findViewById(R.id.btnLiveTracking).setOnClickListener(v -> {
            startActivity(new Intent(this, BusSelectionActivity.class));
        });

        findViewById(R.id.btnRoutes).setOnClickListener(v -> {
            startActivity(new Intent(this, RouteListActivity.class));
        });

        // --- Actual Action Buttons Connectivity ---

        findViewById(R.id.btnAddBus).setOnClickListener(v -> {
            startActivity(new Intent(this, AddBusActivity.class));
        });

        findViewById(R.id.btnAddRoute).setOnClickListener(v -> {
            startActivity(new Intent(this, AddRouteActivity.class));
        });

        findViewById(R.id.btnAddDriver).setOnClickListener(v -> {
            startActivity(new Intent(this, AddDriverActivity.class));
        });

        findViewById(R.id.btnAssignDriver).setOnClickListener(v -> {
            startActivity(new Intent(this, AssignDriverActivity.class));
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        updateStatistics();
    }

    private void updateStatistics() {
        // Fetch real data from SQLite
        int busCount = db.getBusCount();
        int routeCount = db.getRouteCount();
        int driverCount = db.getDriverCount();
        int activeCount = db.getActiveBusCount();
        int delayedCount = db.getDelayedBusCount();
        int inactiveCount = db.getInactiveBusCount();
        
        if (tvTotalBuses != null) tvTotalBuses.setText(String.valueOf(busCount));
        if (tvTotalRoutes != null) tvTotalRoutes.setText(String.valueOf(routeCount));
        if (tvTotalDrivers != null) tvTotalDrivers.setText(String.valueOf(driverCount));
        if (tvActiveBuses != null) tvActiveBuses.setText(String.valueOf(activeCount));
        if (tvDelayedBuses != null) tvDelayedBuses.setText(String.valueOf(delayedCount));
        if (tvInactiveBuses != null) tvInactiveBuses.setText(String.valueOf(inactiveCount));
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.dashboard_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.menu_profile) {
            Intent intent = new Intent(this, ProfileActivity.class);
            intent.putExtra("USER_TYPE", "Admin");
            startActivity(intent);
            return true;
        } else if (id == R.id.menu_about_us) {
            startActivity(new Intent(this, AboutUsActivity.class));
            return true;
        } else if (id == R.id.menu_logout) {
            startActivity(new Intent(this, LoginActivity.class));
            finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}