package com.zhei.comifarm.data.local
import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.zhei.comifarm.data.local.dao.HistoryDao
import com.zhei.comifarm.data.local.dao.PatternDateDao
import com.zhei.comifarm.data.local.dao.PrecioLecheDao
import com.zhei.comifarm.data.local.dao.StateSceneDAO
import com.zhei.comifarm.data.local.dao.UserDao
import com.zhei.comifarm.data.local.entity.HistoryEntity
import com.zhei.comifarm.data.local.entity.PatternDateEntity
import com.zhei.comifarm.data.local.entity.PrecioLecheEntity
import com.zhei.comifarm.data.local.entity.StateSceneEntity
import com.zhei.comifarm.data.local.entity.UserEntity

@Database(
    entities = [
        StateSceneEntity::class,
        UserEntity::class,
        HistoryEntity::class,
        PatternDateEntity::class,
        PrecioLecheEntity::class
    ],
    version = 1,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class AppDataBase: RoomDatabase() {

    abstract fun stateDao (): StateSceneDAO
    abstract fun userDao (): UserDao
    abstract fun historyDao (): HistoryDao
    abstract fun patternDateDao (): PatternDateDao
    abstract fun precioLecheDao (): PrecioLecheDao

    companion object {

        @Volatile private var instance: AppDataBase? = null

        fun getInstance (context: Context) : AppDataBase {
            return instance ?: synchronized(this) {
                Room.databaseBuilder(
                    context.applicationContext,
                    AppDataBase::class.java,
                    "comifarm_database_kt"
                ).build().also { instance = it }
            }
        }
    }
}