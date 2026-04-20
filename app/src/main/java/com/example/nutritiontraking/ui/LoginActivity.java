package com.example.nutritiontraking.ui;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.nutritiontraking.R;
import com.example.nutritiontraking.data.AppDatabase;
import com.example.nutritiontraking.data.entities.User;

public class LoginActivity extends AppCompatActivity {
    private EditText emailEt, passwordEt;
    private AppDatabase db;
    private SharedPreferences prefs;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        prefs = getSharedPreferences("nutrition_prefs", MODE_PRIVATE);
        db = AppDatabase.getInstance(this);

        long userId = prefs.getLong("current_user_id", -1);
        if (userId != -1) {
            startActivity(new Intent(this, GoalActivity.class));
            finish();
            return;
        }

        emailEt = findViewById(R.id.email);
        passwordEt = findViewById(R.id.password);

        Button loginBtn = findViewById(R.id.loginBtn);
        Button toRegisterBtn = findViewById(R.id.toRegisterBtn);

        loginBtn.setOnClickListener(v -> login());
        toRegisterBtn.setOnClickListener(v -> startActivity(new Intent(this, RegisterActivity.class)));
    }

    private void login() {
        String email = emailEt.getText().toString();
        String password = passwordEt.getText().toString();

        new Thread(() -> {
            User user = db.userDao().login(email, password);
            runOnUiThread(() -> {
                if (user != null) {
                    prefs.edit().putLong("current_user_id", user.id).apply();
                    startActivity(new Intent(this, GoalActivity.class));
                    finish();
                } else {
                    Toast.makeText(this, "Неверный email или пароль", Toast.LENGTH_SHORT).show();
                }
            });
        }).start();
    }
}


