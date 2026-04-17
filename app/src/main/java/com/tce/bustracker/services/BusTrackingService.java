package com.tce.bustracker.services;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Intent;
import android.content.pm.ServiceInfo;
import android.os.Build;
import android.os.Handler;
import android.os.IBinder;
import androidx.annotation.Nullable;
import androidx.core.app.NotificationCompat;

public class BusTrackingService extends Service {

    private static final String CHANNEL_ID = "BusTrackingChannel";
    private Handler handler = new Handler();
    private Runnable simulationRunnable;
    private int index = 0;
    private double[][] coords = {
            {9.9410, 78.1200},
            {9.9415, 78.1205},
            {9.9420, 78.1210},
            {9.9426, 78.1215},
            {9.9435, 78.1225},
            {9.9450, 78.1250}
    };

    @Override
    public void onCreate() {
        super.onCreate();
        createNotificationChannel();
    }

    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        String busId = intent != null ? intent.getStringExtra("busId") : "Bus 3";
        String routeName = intent != null ? intent.getStringExtra("routeName") : "Route A";

        Notification notification = new NotificationCompat.Builder(this, CHANNEL_ID)
                .setContentTitle("Tracking " + busId)
                .setContentText("Route: " + routeName)
                .setSmallIcon(android.R.drawable.ic_menu_mylocation)
                .setPriority(NotificationCompat.PRIORITY_LOW)
                .setOngoing(true)
                .build();

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.UPSIDE_DOWN_CAKE) {
            startForeground(1, notification, ServiceInfo.FOREGROUND_SERVICE_TYPE_LOCATION);
        } else {
            startForeground(1, notification);
        }

        startSimulation();

        return START_STICKY;
    }

    private void startSimulation() {
        if (simulationRunnable != null) return; // Already running

        simulationRunnable = new Runnable() {
            @Override
            public void run() {
                Intent intent = new Intent("com.tce.bustracker.LOCATION_UPDATE");
                intent.putExtra("lat", coords[index][0]);
                intent.putExtra("lng", coords[index][1]);
                intent.setPackage(getPackageName()); // Restrict broadcast to this app
                sendBroadcast(intent);
                
                index = (index + 1) % coords.length;
                handler.postDelayed(this, 3000);
            }
        };
        handler.postDelayed(simulationRunnable, 3000);
    }

    private void createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            NotificationChannel serviceChannel = new NotificationChannel(
                    CHANNEL_ID,
                    "Bus Tracking Service Channel",
                    NotificationManager.IMPORTANCE_LOW
            );
            NotificationManager manager = getSystemService(NotificationManager.class);
            if (manager != null) {
                manager.createNotificationChannel(serviceChannel);
            }
        }
    }

    @Override
    public void onDestroy() {
        if (simulationRunnable != null) {
            handler.removeCallbacks(simulationRunnable);
        }
        super.onDestroy();
    }

    @Nullable
    @Override
    public IBinder onBind(Intent intent) {
        return null;
    }
}