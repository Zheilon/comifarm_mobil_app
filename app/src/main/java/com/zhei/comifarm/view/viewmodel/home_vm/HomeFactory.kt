package com.zhei.comifarm.view.viewmodel.home_vm
import com.zhei.comifarm.data.local.dao.HistoryDao
import com.zhei.comifarm.data.local.dao.PrecioLecheDao
import com.zhei.comifarm.data.local.dao.UserDao
import com.zhei.comifarm.view.viewmodel.BaseFactory

class HomeFactory (
    private val dep1: HistoryDao,
    private val dep2: UserDao,
    private val dep3: PrecioLecheDao
) :
    BaseFactory<HomeVM>({
        HomeVM(
            historyDao = dep1,
            userDao = dep2,
            precioLecheDao = dep3
        )
    })