package com.zhei.comifarm.dependencies
import androidx.lifecycle.ViewModelProvider

data class ComiFarmDependencies (
    val stateFact: ViewModelProvider.Factory,
    val initFact: ViewModelProvider.Factory,
    val userFact: ViewModelProvider.Factory,
    val loginFact: ViewModelProvider.Factory,
    val historyFact: ViewModelProvider.Factory,
    val homeFact: ViewModelProvider.Factory
)