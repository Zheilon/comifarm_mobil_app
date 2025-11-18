package com.zhei.comifarm.data.local.entity
import androidx.room.Entity
import androidx.room.PrimaryKey
import com.google.firebase.Timestamp

@Entity(tableName = "precio_leche")
data class PrecioLecheEntity (
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val price: Int = 0,
    val month: Int = 0,
    val year: Int = 0,
    val registrationDate: Timestamp = Timestamp.now()
)