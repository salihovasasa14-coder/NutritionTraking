package com.example.nutritiontraking.data.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import com.example.nutritiontraking.data.entities.UserProfile;

@Dao
public interface UserProfileDao {

    @Insert
    void insert(UserProfile profile);

    @Update
    void update(UserProfile profile);

    @Query("SELECT * FROM user_profile WHERE userId = :userId")
    UserProfile getProfileByUserId(long userId);

    @Query("SELECT * FROM user_profile WHERE userId = :userId")
    LiveData<UserProfile> getProfileByUserIdLive(long userId);
}