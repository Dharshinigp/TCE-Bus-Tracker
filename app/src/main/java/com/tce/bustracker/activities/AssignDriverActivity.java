package com.tce.bustracker.activities;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.tce.bustracker.R;
import com.tce.bustracker.utils.DatabaseHelper;
import java.util.List;

public class AssignDriverActivity extends AppCompatActivity {

    private Spinner spinnerBuses, spinnerDrivers;
    private DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_assign_driver);

        db = new DatabaseHelper(this);
        spinnerBuses = findViewById(R.id.spinnerBuses);
        spinnerDrivers = findViewById(R.id.spinnerDrivers);

        loadSpinners();

        findViewById(R.id.btnAssign).setOnClickListener(v -> {
            if (spinnerBuses.getSelectedItem() != null && spinnerDrivers.getSelectedItem() != null) {
                String busId = spinnerBuses.getSelectedItem().toString();
                String driverName = spinnerDrivers.getSelectedItem().toString();
                
                db.assignDriver(busId, driverName);
                Toast.makeText(this, "Driver Assigned Successfully!", Toast.LENGTH_SHORT).show();
                finish();
            } else {
                Toast.makeText(this, "Data missing", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void loadSpinners() {
        List<String> buses = db.getAllBusIds();
        List<String> drivers = db.getAllDriverNames();

        ArrayAdapter<String> busAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, buses);
        busAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerBuses.setAdapter(busAdapter);

        ArrayAdapter<String> driverAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, drivers);
        driverAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerDrivers.setAdapter(driverAdapter);
    }
}