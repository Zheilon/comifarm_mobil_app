package com.zhei.comifarm.view.viewmodel.userVM

import com.zhei.comifarm.data.local.dao.UserDao
import com.zhei.comifarm.view.viewmodel.BaseFactory

class UserFactory (private val dep1: UserDao) :
    BaseFactory<UserVM>({
        UserVM(dep1)
    })