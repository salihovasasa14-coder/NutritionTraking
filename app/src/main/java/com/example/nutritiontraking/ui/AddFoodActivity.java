package com.example.nutritiontraking.ui;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.nutritiontraking.R;
import com.example.nutritiontraking.data.AppDatabase;
import com.example.nutritiontraking.data.entities.Food;

public class AddFoodActivity extends AppCompatActivity {

    private EditText nameEt, caloriesEt, proteinEt, fatsEt, carbsEt;
    private Button saveBtn;
    private AppDatabase db;
    private long userId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_food);

        // Получаем ID пользователя
        userId = getSharedPreferences("nutrition_prefs", MODE_PRIVATE)
                .getLong("current_user_id", -1);
        db = AppDatabase.getInstance(this);

        nameEt = findViewById(R.id.foodName);
        caloriesEt = findViewById(R.id.foodCalories);
        proteinEt = findViewById(R.id.foodProtein);
        fatsEt = findViewById(R.id.foodFats);
        carbsEt = findViewById(R.id.foodCarbs);
        saveBtn = findViewById(R.id.saveFoodBtn);

        saveBtn.setOnClickListener(v -> saveFood());
    }

    private void saveFood() {
        String name = nameEt.getText().toString();
        if (name.isEmpty()) {
            Toast.makeText(this, "Введите название продукта", Toast.LENGTH_SHORT).show();
            return;
        }

        int calories = Integer.parseInt(caloriesEt.getText().toString());
        int protein = Integer.parseInt(proteinEt.getText().toString());
        int fats = Integer.parseInt(fatsEt.getText().toString());
        int carbs = Integer.parseInt(carbsEt.getText().toString());

        Food food = new Food(name, calories, protein, fats, carbs, userId);

        new Thread(() -> {
            db.foodDao().insert(food);
            runOnUiThread(() -> {
                Toast.makeText(this, "Продукт добавлен!", Toast.LENGTH_SHORT).show();
                finish();
            });
        }).start();
    }
}


