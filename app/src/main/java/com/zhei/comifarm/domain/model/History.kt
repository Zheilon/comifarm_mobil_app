package com.zhei.comifarm.domain.model
import com.google.firebase.Timestamp

data class History (
    val id: Int = 0,
    val day: Int = 0,
    val month: Int = 0,
    val year: Int = 0,
    val litros: Double = 0.0,
    val gastosAlimentacion: Int = 0,
    val otrosGastos: Int = 0,
    val registrationDate: Timestamp
)