package com.ritesh.login;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {

    EditText usernameET, passwordET;
    Button loginBtn;
    TextView nameDisplay, switchToRegister;
    UserDBHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        usernameET = findViewById(R.id.loginUsername);
        passwordET = findViewById(R.id.loginPassword);
        loginBtn = findViewById(R.id.loginBtn);
        nameDisplay = findViewById(R.id.nameDisplay);
        switchToRegister = findViewById(R.id.switchToRegister);

        db = new UserDBHelper(this);

        loginBtn.setOnClickListener(v -> {
            String username = usernameET.getText().toString().trim();
            String password = passwordET.getText().toString().trim();

            if (db.validateUser(username, password)) {
                String name = db.getName(username);
                nameDisplay.setText("Welcome, " + name);

                SharedPreferences prefs = getSharedPreferences("user_prefs", MODE_PRIVATE);
                prefs.edit().putString("username", username).apply();

                Toast.makeText(this, "Login Success", Toast.LENGTH_SHORT).show();

                // 👉 Launch HomeActivity
                Intent intent = new Intent(LoginActivity.this, HomeActivity.class);
                startActivity(intent);
                finish();
            } else {
                Toast.makeText(this, "Invalid credentials", Toast.LENGTH_SHORT).show();
            }
        });

        switchToRegister.setOnClickListener(v -> {
            startActivity(new Intent(this, MainActivity.class));
            finish();
        });
    }
}
