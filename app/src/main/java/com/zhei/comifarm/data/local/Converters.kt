package com.zhei.comifarm.data.local
import androidx.room.TypeConverter
import com.google.firebase.Timestamp
import java.util.Date

class Converters {

    @TypeConverter
    fun fromTimeStamp(value: Timestamp?): Long? = value?.toDate()?.time

    @TypeConverter
    fun toTimeStamp(value: Long?): Timestamp? = value?.let { Timestamp(Date(it)) }
}