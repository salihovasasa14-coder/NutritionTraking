package com.example.nutritiontraking;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.LiveData;
import com.example.nutritiontraking.data.AppDatabase;
import com.example.nutritiontraking.data.entities.UserProfile;
import com.example.nutritiontraking.ui.AddWaterActivity;
import com.example.nutritiontraking.ui.MealTypeActivity;
import com.example.nutritiontraking.ui.ProgressActivity;
import java.util.Calendar;

public class MainActivity extends AppCompatActivity {

    private TextView caloriesTv, proteinTv, fatsTv, carbsTv, waterTv;
    private ProgressBar caloriesProgress;
    private AppDatabase db;
    private UserProfile profile;
    private long userId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        userId = getSharedPreferences("nutrition_prefs", MODE_PRIVATE)
                .getLong("current_user_id", -1);
        db = AppDatabase.getInstance(this);

        initViews();
        loadProfile();

        Button addMealBtn = findViewById(R.id.addMealBtn);
        Button waterBtn = findViewById(R.id.waterBtn);
        Button progressBtn = findViewById(R.id.progressBtn);

        addMealBtn.setOnClickListener(v -> startActivity(new Intent(this, MealTypeActivity.class)));
        waterBtn.setOnClickListener(v -> startActivity(new Intent(this, AddWaterActivity.class)));
        progressBtn.setOnClickListener(v -> startActivity(new Intent(this, ProgressActivity.class)));
    }

    private void loadProfile() {
        db.userProfileDao().getProfileByUserIdLive(userId).observe(this, p -> {
            if (p != null) {
                profile = p;
                updateStats();
            }
        });
    }

    private void updateStats() {
        long today = getTodayStart();

        db.mealEntryDao().getTotalCaloriesForDate(today, userId).observe(this, cal -> {
            int consumed = cal == null ? 0 : cal;
            caloriesTv.setText(consumed + " / " + profile.dailyCalorieTarget + " ккал");
            caloriesProgress.setMax(profile.dailyCalorieTarget);
            caloriesProgress.setProgress(consumed);
        });

        db.waterEntryDao().getTotalWaterForDate(today, userId).observe(this, water -> {
            int ml = water == null ? 0 : water;
            waterTv.setText(ml + " / " + profile.dailyWaterMl + " мл");
        });

        proteinTv.setText(profile.dailyProteinTarget + " г белка");
        fatsTv.setText(profile.dailyFatTarget + " г жиров");
        carbsTv.setText(profile.dailyCarbsTarget + " г углеводов");
    }

    private long getTodayStart() {
        Calendar cal = Calendar.getInstance();
        cal.set(Calendar.HOUR_OF_DAY, 0);
        cal.set(Calendar.MINUTE, 0);
        cal.set(Calendar.SECOND, 0);
        cal.set(Calendar.MILLISECOND, 0);
        return cal.getTimeInMillis();
    }

    private void initViews() {
        caloriesTv = findViewById(R.id.caloriesTv);
        proteinTv = findViewById(R.id.proteinTv);
        fatsTv = findViewById(R.id.fatsTv);
        carbsTv = findViewById(R.id.carbsTv);
        waterTv = findViewById(R.id.waterTv);
        caloriesProgress = findViewById(R.id.caloriesProgress);
    }
}


