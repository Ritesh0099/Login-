package com.ritesh.login;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.ritesh.login.LoginActivity;

public class HomeActivity extends AppCompatActivity {

    TextView greetingText;
    Button logoutBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        greetingText = findViewById(R.id.greetingText);
        logoutBtn = findViewById(R.id.logoutBtn);

        SharedPreferences prefs = getSharedPreferences("user_prefs", Context.MODE_PRIVATE);
        String username = prefs.getString("username", "User");

        greetingText.setText("Hello, " + username);

        logoutBtn.setOnClickListener(v -> {
            // Clear session and go back to login
            prefs.edit().clear().apply();
            startActivity(new Intent(HomeActivity.this, LoginActivity.class));
            finish();
        });
    }
}
