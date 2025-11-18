package com.zhei.comifarm.dependencies
import android.content.Context
import com.zhei.comifarm.data.local.AppDataBase
import com.zhei.comifarm.data.remote.repository.ClientRepository
import com.zhei.comifarm.view.viewmodel.history_vm.HistoryFactory
import com.zhei.comifarm.view.viewmodel.home_vm.HomeFactory
import com.zhei.comifarm.view.viewmodel.init_vm.InitFactory
import com.zhei.comifarm.view.viewmodel.login_vm.LoginFactory
import com.zhei.comifarm.view.viewmodel.state_scene_vm.StateSceneFactory
import com.zhei.comifarm.view.viewmodel.userVM.UserFactory

fun comifarmDeps (context: Context): ComiFarmDependencies {

    // Instacia de db
    // ---------------------------------------------------
    val instance = AppDataBase.getInstance(context)

    // Init local database
    // ---------------------------------------------------
    val stateDao = instance.stateDao()
    val userDao = instance.userDao()
    val historyDao = instance.historyDao()
    val patternDao = instance.patternDateDao()
    val precioLecheDao = instance.precioLecheDao()

    // Remote - Repositories
    // ---------------------------------------------------
    val clientRepo = ClientRepository()

    // Important ViewModel Factories
    // ---------------------------------------------------
    val stateFactory = StateSceneFactory(stateDao)
    val userFactory = UserFactory(userDao)
    val loginFactory = LoginFactory(userDao)
    val historyFactory = HistoryFactory(historyDao)
    val homeFactory = HomeFactory(historyDao, userDao, precioLecheDao)

    // initialize actions factory
    // ---------------------------------------------------
    val initFactory = InitFactory(stateDao, historyDao, patternDao)


    return ComiFarmDependencies(
        stateFact = stateFactory,
        initFact = initFactory,
        userFact = userFactory,
        loginFact = loginFactory,
        historyFact = historyFactory,
        homeFact = homeFactory
    )
}