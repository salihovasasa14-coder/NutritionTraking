package com.example.nutritiontraking.data.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import com.example.nutritiontraking.data.entities.WaterEntry;

@Dao
public interface WaterEntryDao {
    @Insert
    void insert(WaterEntry entry);

    @Query("SELECT SUM(ml) FROM water_entries " +
            "WHERE DATE(timestamp / 1000, 'unixepoch') = DATE(:date / 1000, 'unixepoch') " +
            "AND userId = :userId")
    LiveData<Integer> getTotalWaterForDate(long date, long userId);
}


