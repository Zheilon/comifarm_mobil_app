package com.zhei.comifarm.data.local.dao
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.zhei.comifarm.data.local.entity.UserEntity

@Dao
interface UserDao {

    @Query("SELECT isLogged FROM user LIMIT 1")
    suspend fun userIsLogged (): Boolean?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertUser (user: UserEntity)

    @Query("SELECT userName FROM user LIMIT 1")
    suspend fun getNameUser(): String

}