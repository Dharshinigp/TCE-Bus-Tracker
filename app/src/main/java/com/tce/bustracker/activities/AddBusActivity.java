package com.tce.bustracker.activities;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.tce.bustracker.R;
import com.tce.bustracker.utils.DatabaseHelper;

public class AddBusActivity extends AppCompatActivity {

    private EditText etBusId, etRouteName, etDriverName;
    private DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_bus);

        db = new DatabaseHelper(this);
        etBusId = findViewById(R.id.etBusId);
        etRouteName = findViewById(R.id.etRouteName);
        etDriverName = findViewById(R.id.etDriverName);

        findViewById(R.id.btnSaveBus).setOnClickListener(v -> {
            String busId = etBusId.getText().toString().trim();
            String route = etRouteName.getText().toString().trim();
            String driver = etDriverName.getText().toString().trim();

            if (!busId.isEmpty() && !route.isEmpty() && !driver.isEmpty()) {
                db.insertBus(busId, route, driver);
                Toast.makeText(this, "Bus added successfully!", Toast.LENGTH_SHORT).show();
                finish();
            } else {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            }
        });
    }
}