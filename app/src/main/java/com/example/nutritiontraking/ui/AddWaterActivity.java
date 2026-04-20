package com.example.nutritiontraking.ui;

import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.nutritiontraking.R;

public class AddWaterActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_water);

        Toast.makeText(this, "Экран добавления воды", Toast.LENGTH_SHORT).show();
    }
}