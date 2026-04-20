package com.example.nutritiontraking.data.entities;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "water_entries")
public class WaterEntry {
    @PrimaryKey(autoGenerate = true)
    public long id;
    public int ml;
    public long timestamp;
    public long userId;
}