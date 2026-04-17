package com.tce.bustracker.simulation;

import android.os.Handler;
import org.osmdroid.util.GeoPoint;

public class BusSimulator {

    public interface LocationCallback {
        void onLocationUpdate(GeoPoint point);
    }

    private Handler handler = new Handler();
    private LocationCallback callback;
    private int index = 0;
    private GeoPoint[] routePoints = {
            new GeoPoint(9.9410, 78.1200),
            new GeoPoint(9.9415, 78.1205),
            new GeoPoint(9.9420, 78.1210),
            new GeoPoint(9.9426, 78.1215),
            new GeoPoint(9.9435, 78.1225),
            new GeoPoint(9.9450, 78.1250)
    };

    private Runnable runnable = new Runnable() {
        @Override
        public void run() {
            if (callback != null) {
                callback.onLocationUpdate(routePoints[index]);
                index = (index + 1) % routePoints.length;
            }
            handler.postDelayed(this, 3000);
        }
    };

    public void start(LocationCallback callback) {
        this.callback = callback;
        handler.post(runnable);
    }

    public void stop() {
        handler.removeCallbacks(runnable);
    }
}