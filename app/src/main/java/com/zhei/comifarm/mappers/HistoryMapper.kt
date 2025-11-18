package com.zhei.comifarm.mappers
import com.zhei.comifarm.data.local.entity.HistoryEntity
import com.zhei.comifarm.domain.model.History

fun HistoryEntity.toDomain (): History =
    History(
        id = id,
        day = day,
        month = month,
        year = year,
        litros = litros,
        gastosAlimentacion = gastosAlimentacion,
        otrosGastos = otrosGastos,
        registrationDate = registrationDate
    )