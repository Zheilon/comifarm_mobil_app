package com.zhei.comifarm.view.nav
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.Dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.zhei.comifarm.dependencies.LocalComiFarmDependencies
import com.zhei.comifarm.view.ui.data_classes_helpers.ValuesInitScenesFun
import com.zhei.comifarm.view.ui.ganadero_home_ui.GanaderoHomeUI
import com.zhei.comifarm.view.ui.historial_ui.HistorialUI
import com.zhei.comifarm.view.ui.topAndButtonSafePadding
import com.zhei.comifarm.view.viewmodel.history_vm.HistoryVM
import com.zhei.comifarm.view.viewmodel.home_vm.HomeVM
import com.zhei.comifarm.view.viewmodel.state_scene_vm.StateSceneVM
import com.zhei.comifarm.view.viewmodel.userVM.UserVM

// Padding de la parte superior e inferior de la pantalla.
private val padding: @Composable () -> Pair<Dp, Dp> = { topAndButtonSafePadding() }

/**
 * Árbol de navegación para las pantallas principales.
 * */
@Composable fun MyNavGraph (
    stateVM: StateSceneVM,
    userVM: UserVM,
    historyVM: HistoryVM,
    homeVM: HomeVM
) {

    val nav = rememberNavController()

    // Inicialización de escenas previas a las principales.
    InitScenes(
        // Esta instancia contiene, algunas dependencias necesarias para que
        // el composable InitScenes(), funcione correctamente.
        values = ValuesInitScenesFun(padding(), stateVM, userVM),
        onElse = { NavHosting(nav, historyVM, homeVM) }
    )
}

/**
 * Inicialización del árbol de navegación NavHost() Já.
 * */
@Composable fun NavHosting (
    nav: NavHostController,
    historyVM: HistoryVM,
    homeVM: HomeVM
) {
    NavHost(navController = nav, startDestination = Scenes.GanaderoHome.Home) {

        composable<Scenes.GanaderoHome.Home> {
            GanaderoHomeUI(
                homeVM = homeVM,
                padding = padding(),
                onNavigate = { nav.navigate(Scenes.HistorialUI) { launchSingleTop = true } }
            )
        }

        composable<Scenes.HistorialUI> {
            HistorialUI(
                padding = padding(),
                historyVM = historyVM,
                homeVM = homeVM
            )
        }
    }
}