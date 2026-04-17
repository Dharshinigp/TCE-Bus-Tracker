package com.tce.bustracker.activities;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.tce.bustracker.R;
import com.tce.bustracker.utils.DatabaseHelper;

public class SignupActivity extends AppCompatActivity {

    private EditText etName, etEmail, etPhone, etPass, etOtp;
    private Button btnSend, btnVerify;
    private LinearLayout otpSection;
    private DatabaseHelper db;
    private String userType;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_signup);

        db = new DatabaseHelper(this);
        userType = getIntent().getStringExtra("USER_TYPE");

        etName = findViewById(R.id.etRegName);
        etEmail = findViewById(R.id.etRegEmail);
        etPhone = findViewById(R.id.etRegPhone);
        etPass = findViewById(R.id.etRegPassword);
        etOtp = findViewById(R.id.etOtp);
        btnSend = findViewById(R.id.btnSendOtp);
        btnVerify = findViewById(R.id.btnVerifyOtp);
        otpSection = findViewById(R.id.otpSection);

        btnSend.setOnClickListener(v -> {
            if (validateFields()) {
                otpSection.setVisibility(View.VISIBLE);
                btnSend.setVisibility(View.GONE);
                Toast.makeText(this, "OTP sent to " + etEmail.getText(), Toast.LENGTH_SHORT).show();
            }
        });

        btnVerify.setOnClickListener(v -> {
            if (etOtp.getText().toString().equals("1234")) { // Demo OTP
                boolean success = db.registerUser(
                        etName.getText().toString(),
                        etEmail.getText().toString(),
                        etPhone.getText().toString(),
                        etPass.getText().toString(),
                        userType
                );
                if (success) {
                    Toast.makeText(this, "Genuine User Verified! Account Created.", Toast.LENGTH_LONG).show();
                    finish();
                } else {
                    Toast.makeText(this, "User already exists!", Toast.LENGTH_SHORT).show();
                }
            } else {
                Toast.makeText(this, "Invalid OTP!", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private boolean validateFields() {
        if (etEmail.getText().toString().isEmpty() || etPass.getText().toString().isEmpty()) {
            Toast.makeText(this, "Fields cannot be empty", Toast.LENGTH_SHORT).show();
            return false;
        }
        return true;
    }
}