package com.zhei.comifarm.view.viewmodel.state_scene_vm
import com.zhei.comifarm.data.local.dao.StateSceneDAO
import com.zhei.comifarm.view.viewmodel.BaseFactory

class StateSceneFactory (private val stateDao: StateSceneDAO) :
    BaseFactory<StateSceneVM> ( { StateSceneVM(stateDao) } )