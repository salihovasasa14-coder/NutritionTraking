package com.example.nutritiontraking.data.entities;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName  = "users")
public class User {
    @PrimaryKey(autoGenerate = true)
    public long id;
    public String email;
    public String password;
    public String name;

    public User(String email, String password, String name) {
        this.email = email;
        this.password = password;
        this.name = name;
    }
}