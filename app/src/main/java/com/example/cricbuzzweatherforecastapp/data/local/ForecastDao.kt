package com.example.cricbuzzweatherforecastapp.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface ForecastDao {

    @Query("SELECT * FROM forecast WHERE LOWER(city) = LOWER(:city)")
    fun getForecast(city: String): Flow<List<ForecastEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(list: List<ForecastEntity>)

    @Query("DELETE FROM forecast WHERE city = :city")
    suspend fun clearCity(city: String)
}
