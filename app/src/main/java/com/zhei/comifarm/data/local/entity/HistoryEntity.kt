package com.zhei.comifarm.data.local.entity
import androidx.room.Entity
import androidx.room.PrimaryKey
import com.google.firebase.Timestamp
import com.google.firebase.firestore.FieldValue

@Entity(tableName = "history")
data class HistoryEntity (
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val day: Int = 0,
    val month: Int = 0,
    val year: Int = 0,
    var litros: Double = 0.0,
    var gastosAlimentacion: Int = 0,
    var otrosGastos: Int = 0,
    var precioLeche: Int = 0,
    val registrationDate: Timestamp = Timestamp.now()
)