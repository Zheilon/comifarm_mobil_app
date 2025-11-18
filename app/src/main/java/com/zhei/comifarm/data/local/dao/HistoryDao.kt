package com.zhei.comifarm.data.local.dao
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.zhei.comifarm.data.local.entity.HistoryEntity
import com.zhei.comifarm.domain.model.History
import com.zhei.comifarm.utils.CURRENT_MONTH
import com.zhei.comifarm.utils.CURRENT_YEAR
import kotlinx.coroutines.flow.Flow

@Dao
interface HistoryDao {

    @Query("SELECT * FROM history WHERE month =:month AND year =:year")
    fun getAllByMonthYear(month: Int, year: Int): Flow<List<HistoryEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(history: HistoryEntity)

    @Query("SELECT * FROM history WHERE day =:day AND month =:month AND year =:year LIMIT 1")
    suspend fun getOne(day: Int, month: Int, year: Int): HistoryEntity

    @Update
    suspend fun update(history: HistoryEntity)

    @Query("SELECT SUM(litros) FROM history WHERE month =:month AND year =:year LIMIT 1")
    suspend fun sumTotalLitrosByMonth(month: Int, year: Int): Double

    @Query("SELECT SUM(gastosAlimentacion) FROM history WHERE month =:month AND year =:year LIMIT 1")
    suspend fun sumTotalGastosAlimentacionByMonth(month: Int, year: Int): Int

    @Query("SELECT SUM(otrosGastos) FROM history WHERE month =:month AND year =:year LIMIT 1")
    suspend fun sumTotalOtrosGastosByMonth(month: Int, year: Int): Int

}