package com.example.nutritiontraking.ui;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import com.example.nutritiontraking.R;

public class MealTypeActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_meal_type);

        Button breakfastBtn = findViewById(R.id.breakfastBtn);
        Button lunchBtn = findViewById(R.id.lunchBtn);
        Button dinnerBtn = findViewById(R.id.dinnerBtn);
        Button snackBtn = findViewById(R.id.snackBtn);

        breakfastBtn.setOnClickListener(v -> openAddMeal("Завтрак"));
        lunchBtn.setOnClickListener(v -> openAddMeal("Обед"));
        dinnerBtn.setOnClickListener(v -> openAddMeal("Ужин"));
        snackBtn.setOnClickListener(v -> openAddMeal("Перекус"));
    }

    private void openAddMeal(String mealType) {
        Intent intent = new Intent(this, AddMealActivity.class);
        intent.putExtra("meal_type", mealType);
        startActivity(intent);
    }
}



