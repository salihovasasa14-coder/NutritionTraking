package com.example.nutritiontraking.ui;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.nutritiontraking.R;
import com.example.nutritiontraking.data.AppDatabase;
import com.example.nutritiontraking.data.entities.User;
import com.example.nutritiontraking.data.entities.UserProfile;

public class RegisterActivity extends AppCompatActivity {
    private EditText emailEt, passwordEt, nameEt;
    private AppDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        db = AppDatabase.getInstance(this);

        emailEt = findViewById(R.id.email);
        passwordEt = findViewById(R.id.password);
        nameEt = findViewById(R.id.name);

        Button registerBtn = findViewById(R.id.registerBtn);
        Button toLoginBtn = findViewById(R.id.toLoginBtn);

        registerBtn.setOnClickListener(v -> register());
        toLoginBtn.setOnClickListener(v -> finish());
    }

    private void register() {
        String email = emailEt.getText().toString();
        String password = passwordEt.getText().toString();
        String name = nameEt.getText().toString();

        if (email.isEmpty() || password.isEmpty() || name.isEmpty()) {
            Toast.makeText(this, "Заполните все поля", Toast.LENGTH_SHORT).show();
            return;
        }

        new Thread(() -> {
            User existing = db.userDao().getUserByEmail(email);
            if (existing != null) {
                runOnUiThread(() -> Toast.makeText(this, "Email уже используется", Toast.LENGTH_SHORT).show());
                return;
            }

            long userId = db.userDao().insert(new User(email, password, name));

            UserProfile profile = new UserProfile();
            profile.userId = userId;
            profile.currentWeight = 0;
            profile.targetWeight = 0;
            profile.dailyWaterMl = 2000;
            db.userProfileDao().insert(profile);

            runOnUiThread(() -> {
                Toast.makeText(this, "Регистрация успешна!", Toast.LENGTH_SHORT).show();
                finish();
            });
        }).start();
    }
}