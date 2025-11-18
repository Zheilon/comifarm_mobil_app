package com.zhei.comifarm.view.viewmodel.state_scene_vm
import android.util.Log
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.zhei.comifarm.data.local.dao.StateSceneDAO
import com.zhei.comifarm.domain.DataBaseStates
import com.zhei.comifarm.view.nav.ScenesNames
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.launch

class StateSceneVM (private val stateDao: StateSceneDAO) : ViewModel() {

    private val className by lazy { this::class.simpleName }

    // Variable dedicada a almacenar el estado de la Splash Scene
    // Por defecto inicializará en ( true )
    private val _stateSplash = mutableStateOf(true)
    val stateSplash: State<Boolean> = _stateSplash

    // Variable dedicada a almacenar el estado del Login Scene
    private val _stateLogin = mutableStateOf(true)
    val stateLogin: State<Boolean> = _stateLogin

    // Variable dedicada a almacenar el estado de la pantalla principal
    // del ganadero.
    private val _ganaderoHome = mutableStateOf(true)
    val ganaderoHome: State<Boolean> = _ganaderoHome



    // Este init!!!! es super importante bro, ya que me carga los estados
    // de la db, y los pone en estas variables.
    //
    // Ojo, como estas variables interactuan con la db lo correcto es
    // realizar esta operación de carga de datos en el propio VM, con es
    // recomendado hacerlo en MainActity, estos valores interactuan se
    // encargan de almacenar los valores de la bd
    //
    // Y me super sirve porque la instancia de StateSceneVM, la inicializo en la
    // clase MainActivity, desde esta inicialización desde este alcanze tan
    // superior permite a este sobrevivir a las recomposiciones.
    init { loadRegisters() }


    /**
     * Carga registros de la tabla state_scenes, utilizando
     * la enum class [DataBaseStates], el async {} se utiliza con
     * funciones suspend.
     * */
    private fun loadRegisters() {
        viewModelScope.launch {
            DataBaseStates.entries.map { async { getStateByName(it.state) } }.awaitAll()
        }
    }

    /**
     * Cambia los estados de los roles dependiendo
     * el state name ingresado.
     * */
    fun updateState (stateName: String, bool: Boolean) {
        when (stateName) {
            ScenesNames.SPLASH.scene -> { _stateSplash.value = bool }
            ScenesNames.LOGIN.scene -> { _stateLogin.value = bool }
            ScenesNames.GANADERO_HOME.scene -> { _ganaderoHome.value = bool }
        }
    }

    /**
     * Cambia los estados de los roles de la que
     * se encuentre en la base de datos de la enum class [DataBaseStates]
     * */
    private fun updateStateRooms (stateName: String, bool: Boolean) {
        when (stateName) {
            DataBaseStates.LOGIN.state -> { _stateLogin.value = bool }
        }
    }

    /**
     * Función encargada de recolectar la respuesta del
     * dao, para traer el estado de la escena con el
     * nombre, el parámetro [stateName] vendrá del enum class [DataBaseStates].
     * */
    private suspend fun getStateByName (stateName: String) {
        val entity = stateDao.getStateByName(stateName)
        val state = entity?.state ?: false
        updateStateRooms(stateName, state)
    }

    /**
     * Actualiza el parametro [state: Boolean] de la entidad
     * scene_state, según el nombre del rol, encontrado
     * en el enum class [DataBaseStates].
     *
     * @param stateName aquí estará el nombre del estado el
     * cual provendrá de la clase enum (DataBaseStates)
     * */
    fun updateStateByNameInRoom (stateName: String, newState: Boolean) {
        viewModelScope.launch {
            stateDao.updateStateByName(stateName, newState)
        }
    }
}