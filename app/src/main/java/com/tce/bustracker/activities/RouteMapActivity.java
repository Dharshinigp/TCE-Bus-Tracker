package com.tce.bustracker.activities;

import android.content.Context;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tce.bustracker.R;
import org.osmdroid.api.IMapController;
import org.osmdroid.config.Configuration;
import org.osmdroid.tileprovider.tilesource.TileSourceFactory;
import org.osmdroid.util.GeoPoint;
import org.osmdroid.views.MapView;
import org.osmdroid.views.overlay.Marker;
import org.osmdroid.views.overlay.Polyline;
import java.util.ArrayList;
import java.util.List;

public class RouteMapActivity extends AppCompatActivity {

    private MapView map = null;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        Context ctx = getApplicationContext();
        Configuration.getInstance().load(ctx, PreferenceManager.getDefaultSharedPreferences(ctx));
        
        setContentView(R.layout.activity_route_map);

        String routeName = getIntent().getStringExtra("routeName");
        String stats = getIntent().getStringExtra("stopsCount") + " Stops | " + getIntent().getStringExtra("distance") + " | 30 mins";

        ((TextView)findViewById(R.id.tvRouteDetailName)).setText(routeName != null ? routeName : "Route A");
        ((TextView)findViewById(R.id.tvRouteStats)).setText(stats);

        map = findViewById(R.id.routeMapView);
        map.setTileSource(TileSourceFactory.MAPNIK);
        map.setMultiTouchControls(true);

        IMapController mapController = map.getController();
        mapController.setZoom(14.0);
        
        GeoPoint startPoint = new GeoPoint(9.9410, 78.1200);
        mapController.setCenter(startPoint);

        // Add dummy stops
        addStopMarker(new GeoPoint(9.9410, 78.1200), "S1 - Pudur");
        addStopMarker(new GeoPoint(9.9450, 78.1250), "S2 - Thallakulam");
        addStopMarker(new GeoPoint(9.9500, 78.1300), "S3 - Anna Nagar");

        // Add route line
        Polyline line = new Polyline();
        List<GeoPoint> pts = new ArrayList<>();
        pts.add(new GeoPoint(9.9410, 78.1200));
        pts.add(new GeoPoint(9.9450, 78.1250));
        pts.add(new GeoPoint(9.9500, 78.1300));
        line.setPoints(pts);
        line.setColor(0xFF1A237E);
        map.getOverlayManager().add(line);
    }

    private void addStopMarker(GeoPoint point, String title) {
        Marker marker = new Marker(map);
        marker.setPosition(point);
        marker.setAnchor(Marker.ANCHOR_CENTER, Marker.ANCHOR_BOTTOM);
        marker.setTitle(title);
        map.getOverlays().add(marker);
    }

    @Override
    public void onResume() {
        super.onResume();
        map.onResume();
    }

    @Override
    public void onPause() {
        super.onPause();
        map.onPause();
    }
}