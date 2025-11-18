package com.zhei.comifarm.utils
import java.time.LocalDate
import java.time.format.DateTimeFormatter

val CURRENT_DAY: Int = LocalDate.now().format(DateTimeFormatter.ofPattern("d")).toIntOrNull() ?: 0
val CURRENT_MONTH: Int = LocalDate.now().format(DateTimeFormatter.ofPattern("M")).toIntOrNull() ?: 0
val CURRENT_YEAR: Int = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy")).toIntOrNull() ?: 0