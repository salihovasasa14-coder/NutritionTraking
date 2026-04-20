package com.example.nutritiontraking.ui;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import com.example.nutritiontraking.R;
import com.example.nutritiontraking.data.AppDatabase;
import com.example.nutritiontraking.data.entities.UserProfile;

public class ProgressActivity extends AppCompatActivity {

    private TextView initialWeightTv, currentWeightTv, weightChangeTv;
    private Button updateWeightBtn;
    private AppDatabase db;
    private long userId;
    private UserProfile profile;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_progress);

        userId = getSharedPreferences("nutrition_prefs", MODE_PRIVATE)
                .getLong("current_user_id", -1);
        db = AppDatabase.getInstance(this);

        initialWeightTv = findViewById(R.id.initialWeight);
        currentWeightTv = findViewById(R.id.currentWeight);
        weightChangeTv = findViewById(R.id.weightChange);
        updateWeightBtn = findViewById(R.id.updateWeightBtn);

        loadProfile();

        updateWeightBtn.setOnClickListener(v -> showUpdateWeightDialog());
    }

    private void loadProfile() {
        new Thread(() -> {
            profile = db.userProfileDao().getProfileByUserId(userId);
            runOnUiThread(() -> {
                if (profile != null) {
                    initialWeightTv.setText(String.format("%.1f кг", profile.initialWeight));
                    currentWeightTv.setText(String.format("%.1f кг", profile.currentWeight));
                    float change = profile.currentWeight - profile.initialWeight;
                    String sign = change >= 0 ? "+" : "";
                    weightChangeTv.setText(sign + String.format("%.1f кг", change));
                }
            });
        }).start();
    }

    private void showUpdateWeightDialog() {
        EditText input = new EditText(this);
        input.setHint("Введите новый вес в кг");
        input.setInputType(android.text.InputType.TYPE_CLASS_NUMBER | android.text.InputType.TYPE_NUMBER_FLAG_DECIMAL);

        new AlertDialog.Builder(this)
                .setTitle("Обновить вес")
                .setView(input)
                .setPositiveButton("Сохранить", (d, which) -> {
                    float newWeight = Float.parseFloat(input.getText().toString());
                    new Thread(() -> {
                        profile.currentWeight = newWeight;
                        db.userProfileDao().update(profile);
                        runOnUiThread(() -> {
                            Toast.makeText(this, "Вес обновлён!", Toast.LENGTH_SHORT).show();
                            loadProfile();
                        });
                    }).start();
                })
                .setNegativeButton("Отмена", null)
                .show();
    }
}



