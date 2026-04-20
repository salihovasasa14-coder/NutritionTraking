package com.example.nutritiontraking.data;

import android.content.Context;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import com.example.nutritiontraking.data.dao.*;
import com.example.nutritiontraking.data.entities.*;

@Database(entities = {User.class, UserProfile.class, Food.class, MealEntry.class, WaterEntry.class}, version = 1)
public abstract class AppDatabase extends RoomDatabase {
    private static volatile AppDatabase instance;

    public abstract UserDao userDao();
    public abstract UserProfileDao userProfileDao();
    public abstract FoodDao foodDao();
    public abstract MealEntryDao mealEntryDao();
    public abstract WaterEntryDao waterEntryDao();

    public static AppDatabase getInstance(Context context) {
        if (instance == null) {
            synchronized (AppDatabase.class) {
                instance = Room.databaseBuilder(context, AppDatabase.class, "nutrition_db")
                        .allowMainThreadQueries()
                        .build();
            }
        }
        return instance;
    }
}


