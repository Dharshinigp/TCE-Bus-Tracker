package com.tce.bustracker.activities;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.tce.bustracker.R;
import com.tce.bustracker.utils.DatabaseHelper;

public class AddRouteActivity extends AppCompatActivity {

    private EditText etRouteName, etStopsCount, etDistance;
    private DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_route);

        db = new DatabaseHelper(this);
        etRouteName = findViewById(R.id.etRouteName);
        etStopsCount = findViewById(R.id.etStopsCount);
        etDistance = findViewById(R.id.etDistance);

        findViewById(R.id.btnSaveRoute).setOnClickListener(v -> {
            String name = etRouteName.getText().toString().trim();
            String stopsStr = etStopsCount.getText().toString().trim();
            String distance = etDistance.getText().toString().trim();

            if (!name.isEmpty() && !stopsStr.isEmpty() && !distance.isEmpty()) {
                int stops = Integer.parseInt(stopsStr);
                db.insertRoute(name, stops, distance);
                Toast.makeText(this, "Route added successfully!", Toast.LENGTH_SHORT).show();
                finish();
            } else {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            }
        });
    }
}