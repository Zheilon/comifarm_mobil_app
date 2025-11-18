package com.zhei.comifarm.view.viewmodel.login_vm
import com.zhei.comifarm.data.local.dao.UserDao
import com.zhei.comifarm.view.viewmodel.BaseFactory

class LoginFactory(private val dep1: UserDao) :
    BaseFactory<LoginVM> ({
        LoginVM(userDao = dep1)
    })