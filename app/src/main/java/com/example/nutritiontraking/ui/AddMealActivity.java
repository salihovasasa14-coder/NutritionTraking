package com.example.nutritiontraking.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.nutritiontraking.R;
import com.example.nutritiontraking.data.AppDatabase;
import com.example.nutritiontraking.data.entities.Food;
import com.example.nutritiontraking.data.entities.MealEntry;
import java.util.List;

public class AddMealActivity extends AppCompatActivity {

    private Spinner foodSpinner;
    private EditText gramsEt;
    private Button saveBtn, addNewFoodBtn;
    private AppDatabase db;
    private long userId;
    private String mealType;
    private List<Food> foodsList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_meal);  // ← исправлено!

        mealType = getIntent().getStringExtra("meal_type");
        userId = getSharedPreferences("nutrition_prefs", MODE_PRIVATE)
                .getLong("current_user_id", -1);
        db = AppDatabase.getInstance(this);

        foodSpinner = findViewById(R.id.foodSpinner);
        gramsEt = findViewById(R.id.grams);
        saveBtn = findViewById(R.id.saveMealBtn);
        addNewFoodBtn = findViewById(R.id.addNewFoodBtn);

        loadFoods();

        addNewFoodBtn.setOnClickListener(v -> {
            Intent intent = new Intent(AddMealActivity.this, AddFoodActivity.class);
            startActivity(intent);
        });

        saveBtn.setOnClickListener(v -> saveMeal());
    }

    private void loadFoods() {
        new Thread(() -> {
            foodsList = db.foodDao().getAllFoods(userId).getValue();
            runOnUiThread(() -> {
                if (foodsList != null && !foodsList.isEmpty()) {
                    ArrayAdapter<Food> adapter = new ArrayAdapter<>(this,
                            android.R.layout.simple_spinner_item, foodsList);
                    adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
                    foodSpinner.setAdapter(adapter);
                } else {
                    Toast.makeText(this, "Сначала добавьте продукты", Toast.LENGTH_SHORT).show();
                }
            });
        }).start();
    }

    private void saveMeal() {
        if (foodsList == null || foodsList.isEmpty()) {
            Toast.makeText(this, "Нет продуктов", Toast.LENGTH_SHORT).show();
            return;
        }

        String gramsStr = gramsEt.getText().toString();
        if (gramsStr.isEmpty()) {
            Toast.makeText(this, "Введите вес порции", Toast.LENGTH_SHORT).show();
            return;
        }

        Food selectedFood = (Food) foodSpinner.getSelectedItem();
        int grams = Integer.parseInt(gramsStr);

        MealEntry entry = new MealEntry();
        entry.foodId = selectedFood.id;
        entry.grams = grams;
        entry.userId = userId;
        entry.mealType = mealType;
        entry.timestamp = System.currentTimeMillis();

        new Thread(() -> {
            db.mealEntryDao().insert(entry);
            runOnUiThread(() -> {
                Toast.makeText(this, "Добавлено: " + selectedFood.name, Toast.LENGTH_SHORT).show();
                finish();
            });
        }).start();
    }
}



