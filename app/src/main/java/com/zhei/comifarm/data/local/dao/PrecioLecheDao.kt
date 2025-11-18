package com.zhei.comifarm.data.local.dao
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.zhei.comifarm.data.local.entity.PrecioLecheEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface PrecioLecheDao {

    @Query("SELECT * FROM precio_leche")
    fun getAll(): Flow<List<PrecioLecheEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(precio: PrecioLecheEntity)

    @Query("SELECT price FROM precio_leche WHERE month =:month AND year =:year")
    suspend fun getPriceByCurrentMonth(month: Int, year: Int): Int

    @Query("SELECT * FROM precio_leche WHERE month =:month AND year =:year")
    suspend fun getOne(month: Int, year: Int): PrecioLecheEntity?
}