package com.tce.bustracker.activities;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.tce.bustracker.R;
import com.tce.bustracker.utils.DatabaseHelper;

public class LoginActivity extends AppCompatActivity {

    private EditText etEmail, etPassword;
    private DatabaseHelper db;
    private String userType;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        db = new DatabaseHelper(this);
        userType = getIntent().getStringExtra("USER_TYPE");

        TextView tvTitle = findViewById(R.id.tvLoginTitle);
        if (userType != null) {
            tvTitle.setText(userType + " Login");
        }

        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        Button btnLogin = findViewById(R.id.btnLogin);
        TextView btnGoToSignup = findViewById(R.id.btnGoToSignup);

        btnLogin.setOnClickListener(v -> {
            String email = etEmail.getText().toString().trim();
            String password = etPassword.getText().toString().trim();

            if (email.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Please enter credentials", Toast.LENGTH_SHORT).show();
                return;
            }

            // Static Admin Login for Demo
            if ("Admin".equals(userType) && email.equals("admin@tce.edu") && password.equals("password123")) {
                saveUserSession(email);
                startActivity(new Intent(this, AdminDashboardActivity.class));
                finish();
                return;
            }

            // DB Validation for Student, Faculty, Driver
            if (db.validateLogin(email, password, userType)) {
                saveUserSession(email);
                switch (userType) {
                    case "Student":
                        startActivity(new Intent(this, StudentDashboardActivity.class));
                        break;
                    case "Faculty":
                        startActivity(new Intent(this, FacultyDashboardActivity.class));
                        break;
                    case "Driver":
                        Intent intent = new Intent(this, DriverDashboardActivity.class);
                        intent.putExtra("DRIVER_NAME", email); 
                        startActivity(intent);
                        break;
                }
                finish();
            } else {
                Toast.makeText(this, "Invalid credentials or user not genuine!", Toast.LENGTH_SHORT).show();
            }
        });

        btnGoToSignup.setOnClickListener(v -> {
            Intent intent = new Intent(this, SignupActivity.class);
            intent.putExtra("USER_TYPE", userType);
            startActivity(intent);
        });
    }

    private void saveUserSession(String email) {
        SharedPreferences pref = getSharedPreferences("UserPrefs", Context.MODE_PRIVATE);
        pref.edit().putString("CURRENT_USER_EMAIL", email).apply();
    }
}