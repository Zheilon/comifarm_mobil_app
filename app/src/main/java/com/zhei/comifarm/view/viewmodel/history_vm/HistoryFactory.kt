package com.zhei.comifarm.view.viewmodel.history_vm
import com.zhei.comifarm.data.local.dao.HistoryDao
import com.zhei.comifarm.view.viewmodel.BaseFactory

class HistoryFactory(private val dep1: HistoryDao) :
    BaseFactory<HistoryVM>({
        HistoryVM(historyDao = dep1)
    })