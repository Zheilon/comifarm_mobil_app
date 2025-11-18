package com.zhei.comifarm.data.remote.model
import com.google.firebase.Timestamp

data class ClientModel (
    val userID: String = "",
    val displayName: String = "",
    val email: String = "",
    val registrationDate: Timestamp = Timestamp.now()
)