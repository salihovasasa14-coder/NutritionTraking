package com.example.nutritiontraking.data.entities;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "user_profile")
public class UserProfile {
    @PrimaryKey
    public long userId;
    public String goal;
    public float currentWeight;
    public float targetWeight;
    public int dailyCalorieTarget;
    public int dailyProteinTarget;
    public int dailyFatTarget;
    public int dailyCarbsTarget;
    public int dailyWaterMl;
    public float initialWeight;
}


