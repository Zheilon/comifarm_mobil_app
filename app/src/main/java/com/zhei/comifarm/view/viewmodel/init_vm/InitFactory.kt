package com.zhei.comifarm.view.viewmodel.init_vm
import com.zhei.comifarm.data.local.dao.HistoryDao
import com.zhei.comifarm.data.local.dao.PatternDateDao
import com.zhei.comifarm.data.local.dao.StateSceneDAO
import com.zhei.comifarm.view.viewmodel.BaseFactory

class InitFactory(
    private val dep1: StateSceneDAO,
    private val dep2: HistoryDao,
    private val dep3: PatternDateDao
):
    BaseFactory<InitVM> ({
        InitVM(
            stateDao = dep1,
            historyDao = dep2,
            patternDao = dep3
        )
    })