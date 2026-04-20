package com.example.nutritiontraking.ui;

import com.example.nutritiontraking.MainActivity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.nutritiontraking.R;
import com.example.nutritiontraking.data.AppDatabase;
import com.example.nutritiontraking.data.entities.UserProfile;

public class GoalActivity extends AppCompatActivity {
    private RadioGroup goalGroup;
    private EditText currentWeightEt, targetWeightEt;
    private AppDatabase db;
    private long userId;
    private String selectedGoal = "weight_loss";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_goal);

        SharedPreferences prefs = getSharedPreferences("nutrition_prefs", MODE_PRIVATE);
        userId = prefs.getLong("current_user_id", -1);
        db = AppDatabase.getInstance(this);

        goalGroup = findViewById(R.id.goalGroup);
        currentWeightEt = findViewById(R.id.currentWeight);
        targetWeightEt = findViewById(R.id.targetWeight);

        goalGroup.setOnCheckedChangeListener((group, checkedId) -> {
            if (checkedId == R.id.weightLoss) {
                selectedGoal = "weight_loss";
            } else if (checkedId == R.id.maintenance) {
                selectedGoal = "maintenance";
            } else if (checkedId == R.id.weightGain) {
                selectedGoal = "weight_gain";
            }
        });

        Button continueBtn = findViewById(R.id.continueBtn);
        continueBtn.setOnClickListener(v -> saveGoalAndProceed());
    }

    private void saveGoalAndProceed() {
        float current = Float.parseFloat(currentWeightEt.getText().toString());
        float target = Float.parseFloat(targetWeightEt.getText().toString());

        new Thread(() -> {
            UserProfile profile = db.userProfileDao().getProfileByUserId(userId);
            if (profile == null) {
                profile = new UserProfile();
                profile.userId = userId;
            }
            profile.goal = selectedGoal;
            profile.currentWeight = current;
            profile.targetWeight = target;
            profile.initialWeight = current;

            int calories;
            if (selectedGoal.equals("weight_loss")) {
                calories = (int)(current * 25);
            } else if (selectedGoal.equals("weight_gain")) {
                calories = (int)(current * 35);
            } else {
                calories = (int)(current * 30);
            }

            profile.dailyCalorieTarget = calories;
            profile.dailyProteinTarget = (int)(calories * 0.3 / 4);
            profile.dailyFatTarget = (int)(calories * 0.25 / 9);
            profile.dailyCarbsTarget = (int)(calories * 0.45 / 4);
            profile.dailyWaterMl = 2000;

            db.userProfileDao().update(profile);

            runOnUiThread(() -> {
                Toast.makeText(GoalActivity.this, "Цель сохранена!", Toast.LENGTH_SHORT).show();
                startActivity(new Intent(this, MainActivity.class));
                finish();
            });
        }).start();
    }
}



