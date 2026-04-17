package com.tce.bustracker.activities;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.tce.bustracker.R;
import com.tce.bustracker.utils.DatabaseHelper;

public class AddDriverActivity extends AppCompatActivity {

    private EditText etDriverId, etDriverName, etDriverPhone;
    private DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_driver);

        db = new DatabaseHelper(this);
        etDriverId = findViewById(R.id.etDriverId);
        etDriverName = findViewById(R.id.etDriverName);
        etDriverPhone = findViewById(R.id.etDriverPhone);

        findViewById(R.id.btnSaveDriver).setOnClickListener(v -> {
            String id = etDriverId.getText().toString().trim();
            String name = etDriverName.getText().toString().trim();
            String phone = etDriverPhone.getText().toString().trim();

            if (!id.isEmpty() && !name.isEmpty() && !phone.isEmpty()) {
                db.insertDriver(id, name, phone);
                Toast.makeText(this, "Driver added successfully!", Toast.LENGTH_SHORT).show();
                finish();
            } else {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            }
        });
    }
}