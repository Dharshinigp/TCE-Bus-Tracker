package com.tce.bustracker.activities;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tce.bustracker.R;

public class UserSelectionActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user_selection);

        findViewById(R.id.btnStudent).setOnClickListener(v -> navigateToLogin("Student"));
        findViewById(R.id.btnFaculty).setOnClickListener(v -> navigateToLogin("Faculty"));
        findViewById(R.id.btnDriver).setOnClickListener(v -> navigateToLogin("Driver"));
        findViewById(R.id.btnAdmin).setOnClickListener(v -> navigateToLogin("Admin"));
    }

    private void navigateToLogin(String userType) {
        Intent intent = new Intent(this, LoginActivity.class);
        intent.putExtra("USER_TYPE", userType);
        startActivity(intent);
    }
}