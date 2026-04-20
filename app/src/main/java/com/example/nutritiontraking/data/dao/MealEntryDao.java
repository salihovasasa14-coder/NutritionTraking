package com.example.nutritiontraking.data.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import com.example.nutritiontraking.data.entities.MealEntry;

@Dao
public interface MealEntryDao {
    @Insert
    void insert(MealEntry entry);

    @Query("SELECT SUM(f.calories * m.grams / 100.0 ) FROM meal_entries m " +
            "JOIN foods f ON m.foodId = f.id " +
            "WHERE DATE(m.timestamp / 1000, 'unixepoch') = DATE(:date / 1000, 'unixepoch') " +
            "AND m.userId = :userId")
    LiveData<Integer> getTotalCaloriesForDate(long date, long userId);
}