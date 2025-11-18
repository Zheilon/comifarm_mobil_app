package com.zhei.comifarm.view.nav
import kotlinx.serialization.Serializable

@Serializable sealed class Scenes {

    /**
     * Esta Escena es la encarga de mostrar la
     * pantalla principal del ganadero.
     * */
    @Serializable sealed class GanaderoHome : Scenes() {

        @Serializable data object Home : GanaderoHome()
    }

    /**
     * Esta escena encargada de mostrar el historial
     * */
    @Serializable data object HistorialUI : Scenes()

}