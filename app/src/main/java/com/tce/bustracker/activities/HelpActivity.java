package com.tce.bustracker.activities;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Switch;
import android.widget.Toast;
import android.widget.VideoView;
import android.widget.MediaController;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import com.tce.bustracker.R;
import com.tce.bustracker.utils.DatabaseHelper;
import java.util.List;

public class HelpActivity extends AppCompatActivity {

    private DatabaseHelper db;
    private EditText etName, etFeedback;
    private Switch switchWifi, switchBluetooth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_help);

        db = new DatabaseHelper(this);
        etName = findViewById(R.id.etFeedbackName);
        etFeedback = findViewById(R.id.etFeedbackText);
        switchWifi = findViewById(R.id.switch_wifi);
        switchBluetooth = findViewById(R.id.switch_bluetooth);

        setupConnectivitySimulation();
        setupFeedbackSystem();
        setupVideoSection();
        setupNavigation();
    }

    private void setupConnectivitySimulation() {
        switchWifi.setOnCheckedChangeListener((buttonView, isChecked) -> {
            String status = isChecked ? "WiFi Enabled" : "WiFi Disabled";
            Toast.makeText(this, status, Toast.LENGTH_SHORT).show();
        });

        switchBluetooth.setOnCheckedChangeListener((buttonView, isChecked) -> {
            String status = isChecked ? "Bluetooth Enabled" : "Bluetooth Disabled";
            Toast.makeText(this, status, Toast.LENGTH_SHORT).show();
        });
    }

    private void setupFeedbackSystem() {
        findViewById(R.id.btnSaveFeedback).setOnClickListener(v -> {
            String name = etName.getText().toString().trim();
            String feedback = etFeedback.getText().toString().trim();

            if (!name.isEmpty() && !feedback.isEmpty()) {
                db.insertFeedback(name, feedback);
                Toast.makeText(this, "Feedback saved to SQLite!", Toast.LENGTH_SHORT).show();
                etName.setText("");
                etFeedback.setText("");
            } else {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            }
        });

        findViewById(R.id.btnViewFeedback).setOnClickListener(v -> {
            List<String> feedbacks = db.getAllFeedback();
            StringBuilder sb = new StringBuilder();
            for (String f : feedbacks) {
                sb.append(f).append("\n\n");
            }

            new AlertDialog.Builder(this)
                    .setTitle("Feedback List (SQLite)")
                    .setMessage(sb.length() > 0 ? sb.toString() : "No feedback found.")
                    .setPositiveButton("OK", null)
                    .show();
        });
    }

    private void setupVideoSection() {
        VideoView videoView = findViewById(R.id.helpVideoView);
        // Using same placeholder or local file
        try {
            Uri videoUri = Uri.parse("android.resource://" + getPackageName() + "/" + R.raw.about_video);
            videoView.setVideoURI(videoUri);
            
            MediaController mediaController = new MediaController(this);
            mediaController.setAnchorView(videoView);
            videoView.setMediaController(mediaController);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void setupNavigation() {
        findViewById(R.id.nav_schedule).setOnClickListener(v -> {
            startActivity(new Intent(this, ScheduleActivity.class));
            overridePendingTransition(0, 0);
            finish();
        });

        findViewById(R.id.nav_alerts).setOnClickListener(v -> {
            startActivity(new Intent(this, AlertsActivity.class));
            overridePendingTransition(0, 0);
            finish();
        });

        findViewById(R.id.nav_help).setOnClickListener(v -> {
            // Already here
        });
    }
}