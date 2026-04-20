package com.example.nutritiontraking.data.entities;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "meal_entries")
public class MealEntry {
    @PrimaryKey(autoGenerate = true)
    public long id;
    public long foodId;
    public int grams;
    public long timestamp;
    public String mealType;
    public long userId;
}




