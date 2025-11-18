package com.zhei.comifarm.data.local.dao
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.zhei.comifarm.data.local.entity.PatternDateEntity

@Dao
interface PatternDateDao {

    @Query("SELECT * FROM pattern_date")
    suspend fun getAll(): List<PatternDateEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(pattern: PatternDateEntity)

}