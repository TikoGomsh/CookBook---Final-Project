package com.example.cookbook

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface FoodDao {

    @Query("SELECT * FROM food")
    suspend fun getAllFoods(): List<FoodEntity>

    @Insert
    suspend fun insertFood(food: FoodEntity)
}
