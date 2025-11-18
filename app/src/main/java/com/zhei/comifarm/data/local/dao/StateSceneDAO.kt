package com.zhei.comifarm.data.local.dao
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.zhei.comifarm.data.local.entity.StateSceneEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface StateSceneDAO {

    @Query("SELECT * FROM state_scene")
    fun getAllStates() : Flow<List<StateSceneEntity>>

    @Query("SELECT * FROM state_scene WHERE name =:nameState LIMIT 1")
    suspend fun getStateByName(nameState: String) : StateSceneEntity?

    @Query("UPDATE state_scene SET state =:newState WHERE name =:nameState")
    suspend fun updateStateByName(nameState: String, newState: Boolean)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertState(state: StateSceneEntity)

}