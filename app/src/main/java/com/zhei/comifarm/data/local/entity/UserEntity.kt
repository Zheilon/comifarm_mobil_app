package com.zhei.comifarm.data.local.entity
import androidx.room.Entity
import androidx.room.PrimaryKey
import com.google.firebase.Timestamp

@Entity(tableName = "user")
data class UserEntity (
    // El parámetro number será el más importante pues
    // este funcionará como ID.
    @PrimaryKey val number: String = "",
    // El userName se llenará más adelante.
    val userName: String = "",
    val isLogged: Boolean = false,
    val registrationDate: Timestamp = Timestamp.now()
)