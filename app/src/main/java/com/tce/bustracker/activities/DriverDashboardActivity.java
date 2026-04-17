package com.tce.bustracker.activities;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import com.tce.bustracker.R;
import com.tce.bustracker.services.BusTrackingService;
import org.osmdroid.api.IMapController;
import org.osmdroid.config.Configuration;
import org.osmdroid.tileprovider.tilesource.TileSourceFactory;
import org.osmdroid.util.GeoPoint;
import org.osmdroid.views.MapView;
import org.osmdroid.views.overlay.Marker;
import java.io.File;

public class DriverDashboardActivity extends AppCompatActivity {

    private MapView map;
    private Button btnRideControl;
    private boolean isRideStarted = false;
    private String driverName;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        // OSMDroid configuration
        Context ctx = getApplicationContext();
        Configuration.getInstance().load(ctx, PreferenceManager.getDefaultSharedPreferences(ctx));
        Configuration.getInstance().setUserAgentValue(getPackageName());
        File basePath = new File(getCacheDir(), "osmdroid");
        Configuration.getInstance().setOsmdroidBasePath(basePath);
        
        setContentView(R.layout.activity_driver_dashboard);

        driverName = getIntent().getStringExtra("DRIVER_NAME");
        if (driverName == null) driverName = "Driver";

        Toolbar toolbar = findViewById(R.id.toolbar);
        toolbar.setTitle("Hello, " + driverName);
        setSupportActionBar(toolbar);

        btnRideControl = findViewById(R.id.btnRideControl);
        map = findViewById(R.id.driverMapView);

        setupMap();

        btnRideControl.setOnClickListener(v -> toggleRide());
    }

    private void setupMap() {
        if (map != null) {
            map.setTileSource(TileSourceFactory.MAPNIK);
            map.setMultiTouchControls(true);
            IMapController mapController = map.getController();
            mapController.setZoom(15.0);
            GeoPoint startPoint = new GeoPoint(9.9410, 78.1200);
            mapController.setCenter(startPoint);

            Marker marker = new Marker(map);
            marker.setPosition(startPoint);
            marker.setTitle("Start Location");
            map.getOverlays().add(marker);
        }
    }

    private void toggleRide() {
        if (!isRideStarted) {
            startRide();
        } else {
            endRide();
        }
    }

    private void startRide() {
        isRideStarted = true;
        btnRideControl.setText("END RIDE");
        btnRideControl.setBackgroundColor(0xFFFF5252); // Red
        Toast.makeText(this, "Ride Started! Tracking is now active.", Toast.LENGTH_LONG).show();

        // Start background/foreground tracking service
        Intent serviceIntent = new Intent(this, BusTrackingService.class);
        serviceIntent.putExtra("busId", "Bus 3");
        serviceIntent.putExtra("routeName", "Route 1");
        startForegroundService(serviceIntent);
    }

    private void endRide() {
        isRideStarted = false;
        btnRideControl.setText("START RIDE");
        btnRideControl.setBackgroundColor(0xFF4CAF50); // Green
        Toast.makeText(this, "Ride Ended. Tracking stopped.", Toast.LENGTH_SHORT).show();

        // Stop tracking service
        stopService(new Intent(this, BusTrackingService.class));
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.driver_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.menu_driver_profile) {
            showProfile();
            return true;
        } else if (id == R.id.menu_driver_history) {
            showHistory();
            return true;
        } else if (id == R.id.menu_logout) {
            endRide();
            startActivity(new Intent(this, LoginActivity.class));
            finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    private void showProfile() {
        new AlertDialog.Builder(this)
                .setTitle("Driver Profile")
                .setMessage("Name: " + driverName + "\nID: D01\nPhone: 9876543210\nRating: 4.8★")
                .setPositiveButton("OK", null)
                .show();
    }

    private void showHistory() {
        new AlertDialog.Builder(this)
                .setTitle("Assignment History")
                .setMessage("1. Bus 3 - Route 1 (Today)\n2. Bus 2 - Route 2 (Yesterday)\n3. Bus 5 - Route 1 (05/03/24)")
                .setPositiveButton("OK", null)
                .show();
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (map != null) map.onResume();
    }

    @Override
    protected void onPause() {
        super.onPause();
        if (map != null) map.onPause();
    }
}