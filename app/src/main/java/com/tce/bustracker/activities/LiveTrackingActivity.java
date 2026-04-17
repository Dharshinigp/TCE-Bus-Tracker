package com.tce.bustracker.activities;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.location.Location;
import android.os.Build;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.tce.bustracker.R;
import com.tce.bustracker.services.BusTrackingService;
import org.osmdroid.api.IMapController;
import org.osmdroid.config.Configuration;
import org.osmdroid.tileprovider.tilesource.TileSourceFactory;
import org.osmdroid.util.GeoPoint;
import org.osmdroid.views.MapView;
import org.osmdroid.views.overlay.Marker;
import java.io.File;

public class LiveTrackingActivity extends AppCompatActivity {

    private MapView map = null;
    private Marker busMarker;
    private TextView tvBusId, tvRouteInfo;
    private boolean alertTriggered = false;

    private BroadcastReceiver locationReceiver = new BroadcastReceiver() {
        @Override
        public void onReceive(Context context, Intent intent) {
            if (intent != null) {
                double lat = intent.getDoubleExtra("lat", 0);
                double lng = intent.getDoubleExtra("lng", 0);
                updateMarker(lat, lng);
                checkProximity(lat, lng);
            }
        }
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        Context ctx = getApplicationContext();
        Configuration.getInstance().load(ctx, PreferenceManager.getDefaultSharedPreferences(ctx));
        Configuration.getInstance().setUserAgentValue(getPackageName());
        
        File basePath = new File(getCacheDir(), "osmdroid");
        Configuration.getInstance().setOsmdroidBasePath(basePath);
        
        setContentView(R.layout.activity_live_tracking);

        tvBusId = findViewById(R.id.tvBusId);
        tvRouteInfo = findViewById(R.id.tvRouteInfo);

        String busId = getIntent().getStringExtra("busId");
        String routeName = getIntent().getStringExtra("routeName");
        String driverName = getIntent().getStringExtra("driverName");

        tvBusId.setText(busId != null ? busId : "Bus 3");
        tvRouteInfo.setText((routeName != null ? routeName : "Route A") + " - " + (driverName != null ? driverName : "Driver D05"));

        map = findViewById(R.id.mapView);
        if (map != null) {
            map.setTileSource(TileSourceFactory.MAPNIK);
            map.setMultiTouchControls(true);
            IMapController mapController = map.getController();
            mapController.setZoom(17.0);
            GeoPoint startPoint = new GeoPoint(9.9410, 78.1200);
            mapController.setCenter(startPoint);

            busMarker = new Marker(map);
            busMarker.setPosition(startPoint);
            busMarker.setAnchor(Marker.ANCHOR_CENTER, Marker.ANCHOR_BOTTOM);
            busMarker.setTitle("Bus Location");
            map.getOverlays().add(busMarker);
        }
    }

    private void updateMarker(double lat, double lng) {
        if (busMarker != null && map != null) {
            GeoPoint nextPoint = new GeoPoint(lat, lng);
            busMarker.setPosition(nextPoint);
            map.getController().animateTo(nextPoint);
            map.invalidate();
        }
    }

    private void checkProximity(double lat, double lng) {
        if (alertTriggered) return;

        // Demo logic: If within 2km of Keelavasal (9.9410, 78.1200)
        float[] results = new float[1];
        Location.distanceBetween(lat, lng, 9.9410, 78.1200, results);
        float distanceInMeters = results[0];

        if (distanceInMeters < 2000) {
            alertTriggered = true;
            Toast.makeText(this, "AUTOMATED ALERT: Bus is arriving at your stop within 2km!", Toast.LENGTH_LONG).show();
        }
    }

    @Override
    public void onResume() {
        super.onResume();
        if (map != null) map.onResume();
        
        IntentFilter filter = new IntentFilter("com.tce.bustracker.LOCATION_UPDATE");
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            registerReceiver(locationReceiver, filter, Context.RECEIVER_NOT_EXPORTED);
        } else {
            registerReceiver(locationReceiver, filter);
        }
    }

    @Override
    public void onPause() {
        super.onPause();
        if (map != null) map.onPause();
        try { unregisterReceiver(locationReceiver); } catch (Exception e) {}
    }
}