package com.tce.bustracker.activities;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import com.tce.bustracker.R;
import com.tce.bustracker.models.Bus;
import com.tce.bustracker.utils.DatabaseHelper;
import java.util.ArrayList;
import java.util.List;

public class BusSelectionActivity extends AppCompatActivity {

    private ListView busListView;
    private List<Bus> busList = new ArrayList<>();
    private DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bus_selection);

        db = new DatabaseHelper(this);
        busListView = findViewById(R.id.busListView);
        
        SharedPreferences pref = getSharedPreferences("UserPrefs", Context.MODE_PRIVATE);
        String userEmail = pref.getString("CURRENT_USER_EMAIL", "");

        // --- Role-Based View logic ---
        // Admin sees all, but Students/Faculty only see their booked bus
        if (userEmail.equals("admin@tce.edu")) {
            busList = db.getAllBuses();
        } else {
            Cursor cursor = db.getUserBooking(userEmail);
            if (cursor.moveToFirst()) {
                do {
                    String busId = cursor.getString(cursor.getColumnIndexOrThrow("bus_id"));
                    String route = cursor.getString(cursor.getColumnIndexOrThrow("route_name"));
                    busList.add(new Bus(busId, route, "Assigned"));
                } while (cursor.moveToNext());
            }
            cursor.close();
        }

        if (busList.isEmpty()) {
            Toast.makeText(this, "No bookings found! Please book a bus first.", Toast.LENGTH_LONG).show();
        }

        ArrayAdapter<Bus> adapter = new ArrayAdapter<Bus>(this, R.layout.list_item_bus, busList) {
            @NonNull
            @Override
            public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
                if (convertView == null) {
                    convertView = LayoutInflater.from(getContext()).inflate(R.layout.list_item_bus, parent, false);
                }
                Bus bus = getItem(position);
                TextView tvBusName = convertView.findViewById(R.id.tvBusName);
                TextView tvBusRoute = convertView.findViewById(R.id.tvBusRoute);
                
                if (bus != null) {
                    tvBusName.setText(bus.getId());
                    tvBusRoute.setText(bus.getRouteName() + " - " + bus.getDriverName());
                }
                
                return convertView;
            }
        };

        busListView.setAdapter(adapter);
        busListView.setOnItemClickListener((parent, view, position, id) -> {
            Bus selectedBus = busList.get(position);
            Intent intent = new Intent(this, LiveTrackingActivity.class);
            intent.putExtra("busId", selectedBus.getId());
            intent.putExtra("routeName", selectedBus.getRouteName());
            intent.putExtra("driverName", selectedBus.getDriverName());
            startActivity(intent);
        });
    }
}