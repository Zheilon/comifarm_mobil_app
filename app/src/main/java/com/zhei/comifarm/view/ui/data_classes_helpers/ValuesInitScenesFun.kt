package com.zhei.comifarm.view.ui.data_classes_helpers
import androidx.compose.ui.unit.Dp
import com.zhei.comifarm.view.viewmodel.state_scene_vm.StateSceneVM
import com.zhei.comifarm.view.viewmodel.userVM.UserVM

data class ValuesInitScenesFun (
    val padding: Pair<Dp, Dp>,
    val stateVM: StateSceneVM,
    val userVM: UserVM
)