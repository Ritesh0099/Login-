package com.ritesh.login;

import android.content.Intent;
import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText nameET, usernameET, passwordET;
    Button registerBtn;
    TextView switchToLogin;
    UserDBHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        nameET = findViewById(R.id.nameInput);
        usernameET = findViewById(R.id.usernameInput);
        passwordET = findViewById(R.id.passwordInput);
        registerBtn = findViewById(R.id.registerBtn);
        switchToLogin = findViewById(R.id.switchToLogin);

        db = new UserDBHelper(this);

        registerBtn.setOnClickListener(v -> {
            String name = nameET.getText().toString().trim();
            String username = usernameET.getText().toString().trim();
            String password = passwordET.getText().toString().trim();

            if (name.isEmpty() || username.isEmpty() || password.length() < 6) {
                Toast.makeText(this, "Fill all fields. Password min 6 chars", Toast.LENGTH_SHORT).show();
            } else if (db.userExists(username)) {
                Toast.makeText(this, "Account already exists", Toast.LENGTH_SHORT).show();
            } else {
                boolean success = db.registerUser(username, password, name);
                if (success) {
                    Toast.makeText(this, "Registered successfully", Toast.LENGTH_SHORT).show();
                    startActivity(new Intent(this, com.ritesh.login.LoginActivity.class));
                    finish();
                } else {
                    Toast.makeText(this, "Registration failed", Toast.LENGTH_SHORT).show();
                }
            }
        });

        switchToLogin.setOnClickListener(v -> {
            startActivity(new Intent(this, com.ritesh.login .LoginActivity.class));
            finish();
        });
    }
}
