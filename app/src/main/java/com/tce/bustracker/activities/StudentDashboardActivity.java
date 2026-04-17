package com.tce.bustracker.activities;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import com.tce.bustracker.R;
import com.tce.bustracker.utils.DatabaseHelper;

public class StudentDashboardActivity extends AppCompatActivity {

    private TextView tvBookingStatus, tvBusId, tvRouteName, tvStopName;
    private LinearLayout layoutBookingDetails;
    private DatabaseHelper db;
    private String userEmail;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_student_dashboard);

        db = new DatabaseHelper(this);
        SharedPreferences pref = getSharedPreferences("UserPrefs", Context.MODE_PRIVATE);
        userEmail = pref.getString("CURRENT_USER_EMAIL", "");

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        tvBookingStatus = findViewById(R.id.tvBookingStatus);
        tvBusId = findViewById(R.id.tvBusId);
        tvRouteName = findViewById(R.id.tvRouteName);
        tvStopName = findViewById(R.id.tvStopName);
        layoutBookingDetails = findViewById(R.id.layoutBookingDetails);

        findViewById(R.id.btnTrackBus).setOnClickListener(v -> {
            startActivity(new Intent(this, BusSelectionActivity.class));
        });

        findViewById(R.id.btnStartAlert).setOnClickListener(v -> {
            Toast.makeText(this, "Arrival Alert Started!", Toast.LENGTH_SHORT).show();
        });

        loadLastBooking();
    }

    private void loadLastBooking() {
        Cursor cursor = db.getUserBooking(userEmail);
        if (cursor != null && cursor.moveToLast()) {
            tvBookingStatus.setVisibility(View.GONE);
            layoutBookingDetails.setVisibility(View.VISIBLE);

            String busId = cursor.getString(cursor.getColumnIndexOrThrow("bus_id"));
            String route = cursor.getString(cursor.getColumnIndexOrThrow("route_name"));
            String stop = cursor.getString(cursor.getColumnIndexOrThrow("stop_name"));

            tvBusId.setText("Bus ID: " + busId);
            tvRouteName.setText("Route: " + route);
            tvStopName.setText("Stop: " + stop);
            cursor.close();
        } else {
            tvBookingStatus.setVisibility(View.VISIBLE);
            tvBookingStatus.setText("Yet to book");
            layoutBookingDetails.setVisibility(View.GONE);
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadLastBooking();
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.student_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();
        
        if (id == R.id.menu_profile) {
            Intent intent = new Intent(this, ProfileActivity.class);
            intent.putExtra("USER_TYPE", "Student");
            startActivity(intent);
            return true;
        } else if (id == R.id.menu_bus_booking) {
            Intent intent = new Intent(this, BusBookingActivity.class);
            intent.putExtra("USER_TYPE", "Student");
            startActivity(intent);
            return true;
        } else if (id == R.id.menu_bus_tracking) {
            startActivity(new Intent(this, BusSelectionActivity.class));
            return true;
        } else if (id == R.id.menu_bus_schedule) {
            startActivity(new Intent(this, ScheduleActivity.class));
            return true;
        } else if (id == R.id.menu_about_us) {
            startActivity(new Intent(this, AboutUsActivity.class));
            return true;
        } else if (id == R.id.menu_our_team) {
            startActivity(new Intent(this, OurTeamActivity.class));
            return true;
        } else if (id == R.id.menu_logout) {
            startActivity(new Intent(this, LoginActivity.class));
            finish();
            return true;
        }

        Toast.makeText(this, item.getTitle() + " clicked", Toast.LENGTH_SHORT).show();
        return super.onOptionsItemSelected(item);
    }
}