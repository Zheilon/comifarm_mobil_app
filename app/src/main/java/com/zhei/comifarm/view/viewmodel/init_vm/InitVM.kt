package com.zhei.comifarm.view.viewmodel.init_vm
import android.content.Context
import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.compose.viewModel
import com.zhei.comifarm.data.local.dao.HistoryDao
import com.zhei.comifarm.data.local.dao.PatternDateDao
import com.zhei.comifarm.data.local.dao.StateSceneDAO
import com.zhei.comifarm.data.local.entity.HistoryEntity
import com.zhei.comifarm.data.local.entity.PatternDateEntity
import com.zhei.comifarm.data.local.entity.StateSceneEntity
import com.zhei.comifarm.domain.DataBaseStates
import com.zhei.comifarm.utils.CURRENT_MONTH
import com.zhei.comifarm.utils.CURRENT_YEAR
import com.zhei.comifarm.utils.Tools
import com.zhei.comifarm.view.nav.ScenesNames
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext


class InitVM(
    private val stateDao: StateSceneDAO,
    private val historyDao: HistoryDao,
    private val patternDao: PatternDateDao
) : ViewModel() {

    init {
        viewModelScope.launch { saveStateScenes() }
        viewModelScope.launch { fillHistoryTable() }
    }

    /**
     * Función encargada de primero validar si la entidad,
     * state_scenes esta vacia, si esta vacia se procederá a
     * guardar cada uno de los nombres de las escenas que
     * requieren de un estado, utilizando un forEach, sobre los
     * entries del Enum [DataBaseStates].
     * */
    private suspend fun saveStateScenes () {
        withContext(Dispatchers.IO) {
            val list = stateDao.getAllStates().first()
            if (list.isEmpty()) {
                DataBaseStates.entries.forEach {
                    val newState = StateSceneEntity(name = it.state)
                    stateDao.insertState(newState)
                }
                Log.d("Init Action SaveScenes", "Scenes Saved!")
            }
        }
    }

    /**
     * Función encargada de llenar la tabla [ HistoryEntity ]
     * con los días del mes, validando primero que esta no exista
     * para crearla,
     * */
    private suspend fun fillHistoryTable() {

        // Tabla auxiliar para registrar los meses y años
        // registrados, entity - patternDate: "22025", "mes-año", parametro(patron):
        //
        // El funcionamiento será el siguiente: se registra en la entidad
        // este patrón, cada vez que se inicialize la app, va a validar primero
        // que el patrón desarrollado este dentro de la entidad si esta ignora,
        // sino ejecuta este foreach, llena la tabla history, y añade un nuevo
        // registro a la tabla registerDate, en el parámetro: patron
        //
        // Se realizará una busqueda respecto al mes y el año, en el dao se
        // creará una función en el HistoryDao, para cumplir dicha ejecución.

        val currentPattern = "$CURRENT_MONTH$CURRENT_YEAR"

        // Quickly return.
        // Si, contiene el patron, pues la función se corta en ese instante.
        val exists = withContext(Dispatchers.IO) { patternDao.getAll().contains(PatternDateEntity(currentPattern)) }
        if (exists) return

        withContext(Dispatchers.IO) {
            (1..Tools.daysOfTheMonth()).forEach {
                val history = HistoryEntity(
                    day = it,
                    month = CURRENT_MONTH,
                    year = CURRENT_YEAR
                )
                historyDao.insert(history)
            }
            // Guardo el patrón al final.
            patternDao.insert(PatternDateEntity(currentPattern))
        }
    }

    /**
     * Imprime la lista de bd cada vez que detecta cambios
     * */
    private suspend fun printStateScenes() {
        withContext(Dispatchers.IO) {
            patternDao.getAll().forEach { scene ->
                Log.e(this@InitVM::class.simpleName, scene.toString())
            }

            historyDao.getAllByMonthYear(CURRENT_MONTH, CURRENT_YEAR).distinctUntilChanged().collect {
                it.forEach { scene ->
                    Log.e(this@InitVM::class.simpleName, scene.toString())
                }
            }
        }
    }
}