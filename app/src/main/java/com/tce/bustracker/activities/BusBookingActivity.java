package com.tce.bustracker.activities;

import android.content.Context;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.tce.bustracker.R;
import com.tce.bustracker.models.Route;
import com.tce.bustracker.utils.DatabaseHelper;
import java.util.ArrayList;
import java.util.List;

public class BusBookingActivity extends AppCompatActivity {

    private String userType;
    private Spinner spinnerRoutes, spinnerStops;
    private RadioGroup rgPlan, rgPayment;
    private TextView tvAmount;
    private Button btnPay;
    private DatabaseHelper db;
    private List<Route> allRoutes;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bus_booking);

        db = new DatabaseHelper(this);
        userType = getIntent().getStringExtra("USER_TYPE");
        
        TextView tvTitle = findViewById(R.id.tvBookingTitle);
        if (userType != null) {
            tvTitle.setText(userType + " Bus Booking");
        }

        spinnerRoutes = findViewById(R.id.spinnerRoutes);
        spinnerStops = findViewById(R.id.spinnerRoutes); // Reusing for stops if I add it to XML
        // Note: I need to update activity_bus_booking.xml to have a stops spinner
        
        rgPlan = findViewById(R.id.rgPlan);
        rgPayment = findViewById(R.id.rgPayment);
        tvAmount = findViewById(R.id.tvAmount);
        btnPay = findViewById(R.id.btnPay);

        loadRoutes();

        spinnerRoutes.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                calculateAmount();
            }
            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });

        rgPlan.setOnCheckedChangeListener((group, checkedId) -> calculateAmount());

        btnPay.setOnClickListener(v -> {
            if (rgPayment.getCheckedRadioButtonId() == -1) {
                Toast.makeText(this, "Please select a payment method", Toast.LENGTH_SHORT).show();
                return;
            }
            
            processBooking();
        });
    }

    private void calculateAmount() {
        int baseRate = userType.equals("Student") ? 1000 : 1500;
        int routeMultiplier = spinnerRoutes.getSelectedItemPosition() + 1;
        int planMultiplier = rgPlan.getCheckedRadioButtonId() == R.id.rbYearly ? 12 : 1;
        
        int total = baseRate * routeMultiplier * planMultiplier;
        tvAmount.setText("Amount: ₹" + total);
    }

    private void loadRoutes() {
        allRoutes = db.getAllRoutes();
        List<String> routeNames = new ArrayList<>();
        for (Route r : allRoutes) {
            routeNames.add(r.getName());
        }
        
        if (routeNames.isEmpty()) routeNames.add("Default Route");

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, routeNames);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerRoutes.setAdapter(adapter);
    }

    private void processBooking() {
        SharedPreferences pref = getSharedPreferences("UserPrefs", Context.MODE_PRIVATE);
        String email = pref.getString("CURRENT_USER_EMAIL", "");
        
        String route = spinnerRoutes.getSelectedItem().toString();
        // Link to a dummy bus for this demo
        String busId = "Bus " + (spinnerRoutes.getSelectedItemPosition() + 1);
        
        db.addBooking(email, busId, route, "Selected Stop");
        
        Toast.makeText(this, "Genuine User Booking Confirmed via SQLite!", Toast.LENGTH_LONG).show();
        finish();
    }
}