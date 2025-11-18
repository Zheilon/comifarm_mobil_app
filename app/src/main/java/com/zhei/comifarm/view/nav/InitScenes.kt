package com.zhei.comifarm.view.nav
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalFocusManager
import com.zhei.comifarm.domain.DataBaseStates
import com.zhei.comifarm.view.ui.data_classes_helpers.ValuesInitScenesFun
import com.zhei.comifarm.view.ui.ganadero_home_ui.GanaderoHomeUI
import com.zhei.comifarm.view.ui.login_ui.LoginUI
import com.zhei.comifarm.view.ui.splash_screen_ui.SplashScreenUI
import kotlinx.coroutines.delay

/**
 * Nombre de las escenas.
 * Escenas utilizadas, ¿Por qué?.
 * - ROL: Esta escena guardo el estado, la room ya que este escena
 * solo se va a mostrar una sola vez. Además de room, los estados
 * de las variables los mantengo en el VM, para que si el user pone el
 * en LANDSCAPE, no inicie desde nuevo everything! jajajaj
 *
 * Escenas no utilizadas, ¿Por qué?
 * - SPLASH: Esta escena se muestra siempre en todos los inicios
 * de la pantalla.
 *
 * - LOGIN: Esta escena solo se muestra una vez cuando el user,
 * se loggea. Despues Google guarda el UID internamente en Android.
 *
 * Para este carechimba patrón debo determinar + Primero + que escenas
 * son [ Efímeras ] o [ Persistentes ]
 * */
enum class ScenesNames (val scene: String) {
    SPLASH("SPLASH"),
    LOGIN("LOGIN"),
    GANADERO_HOME("GANADERO_HOME")
}

/**
 * Función encargada de mostrar en orden sequencial las
 * escenas anteriores a la principal. las cuales son:
 *
 * 1. Splash Screen
 * 2. Login Screen
 * 3. Selección: Administrativo de planta o Ganadero
 *
 * Debo guardar los estados de las selecciones en una base de datos local.
 * */
@Composable fun InitScenes (
    values: ValuesInitScenesFun,
    onElse: @Composable () -> Unit
) {
    val userLogged by values.userVM.isLogged.collectAsState()

    // Indicadores
    // ------------------------------------------------------
    val showSplash by values.stateVM.stateSplash
    val showLogin by values.stateVM.stateLogin
    val showGanaderoHome by values.stateVM.ganaderoHome

    // ------------------------------------------
    // Fases iniciales de navegación en pantallas
    // ------------------------------------------

    // Validar antes que el usuario ya se loggeó en el
    // presente dispositivo.

    when {

        showSplash -> SplashScreenUI {
            values.stateVM.updateState(ScenesNames.LOGIN.scene, userLogged)
            values.stateVM.updateState(ScenesNames.SPLASH.scene, false)
        }

        showLogin -> LoginUI (
            padding = values.padding
        ) {
            values.stateVM.updateState(ScenesNames.LOGIN.scene, false)
            values.stateVM.updateStateByNameInRoom(DataBaseStates.LOGIN.state, false)
        }

        else -> onElse()
    }
}