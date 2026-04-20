package com.example.nutritiontraking.data.entities;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "foods")
public class Food {
    @PrimaryKey(autoGenerate = true)
    public long id;
    public String name;
    public int calories;
    public int protein;
    public int fats;
    public int carbs;
    public long userId;

    public Food(String name, int calories, int protein, int fats, int carbs, long userId) {
        this.name = name;
        this.calories = calories;
        this.protein = protein;
        this.fats = fats;
        this.carbs = carbs;
        this.userId = userId;
    }
}