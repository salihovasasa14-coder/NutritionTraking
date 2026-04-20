package com.example.nutritiontraking.data.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import com.example.nutritiontraking.data.entities.Food;
import java.util.List;

@Dao
public interface FoodDao {
    @Insert
    long insert(Food food);

    @Query("SELECT * FROM foods WHERE userId = :userId ORDER BY name")
    LiveData<List<Food>> getAllFoods(long userId);
}