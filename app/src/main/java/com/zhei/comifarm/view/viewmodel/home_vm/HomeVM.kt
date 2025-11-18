package com.zhei.comifarm.view.viewmodel.home_vm
import android.util.Log
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.zhei.comifarm.data.local.dao.HistoryDao
import com.zhei.comifarm.data.local.dao.PrecioLecheDao
import com.zhei.comifarm.data.local.dao.UserDao
import com.zhei.comifarm.data.local.entity.PrecioLecheEntity
import com.zhei.comifarm.utils.CURRENT_DAY
import com.zhei.comifarm.utils.CURRENT_MONTH
import com.zhei.comifarm.utils.CURRENT_YEAR
import com.zhei.comifarm.view.ui.historial_ui.ItemSelect
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class HomeVM (
    private val historyDao: HistoryDao,
    private val userDao: UserDao,
    private val precioLecheDao: PrecioLecheDao
) : ViewModel() {

    // Esta variable la utilizo para manejar cual item del
    // LazyColumn(), recibió una actualización, para luego hacer
    // un scroll automatico, al item, y lo pongo nulo pues si
    // utilizo el 0, como valor por defecto, entonces, la lista
    // siempre se desplazará hacia esa posición.
    private val _lastUpdateId = MutableStateFlow<Int?>(null)
    val lastUpdateId: StateFlow<Int?> = _lastUpdateId.asStateFlow()

    // Esta variable es la encargada de ejecutar solo una vez la
    // resaltación del item.

    // El cambio de esta variable a false será:
    // 1. Cuando presione el botón de historial
    // 2. Vendrá acompañado de un delay(dos veces a lo que dura la duración de
    // aparición del item).
    private val _wasHighlighted = MutableStateFlow(false)
    val wasHighlighted: StateFlow<Boolean> = _wasHighlighted.asStateFlow()

    private val _litros = mutableStateOf("")
    val litros: State<String> = _litros

    private val _gastoAlimentos = mutableStateOf("")
    val gastoAlimentos: State<String> = _gastoAlimentos

    private val _otrosGastos = mutableStateOf("")
    val otrosGastos: State<String> = _otrosGastos

    private val _validator = mutableStateOf(false)

    private val _username = mutableStateOf("")
    val username: State<String> = _username

    private val _precioLeche = MutableStateFlow("")
    val priceLeche: StateFlow<String> = _precioLeche.asStateFlow() // Expositor para composable

    // Esta variable la utilizo para interactuar con el TextField ()
    // que esta dentro del ModalButtonSheet().
    private val _textFieldPrecioLeche = mutableStateOf("")
    val textFieldPrecioLeche: State<String> = _textFieldPrecioLeche

    // Esta variable la utilizo para almacenar la respuesta si se estableció
    // leche para el mes actual.
    private val _currentPriceIsFill = mutableStateOf(false)
    val currentPriceIsFill: State<Boolean> = _currentPriceIsFill

    // Lista testing, para verificar la existencia de los objetos
    // insertados.
    val tempList: StateFlow<List<PrecioLecheEntity>> = precioLecheDao.getAll()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.Eagerly,
            initialValue = emptyList()
        )


    /**
     * Esta función será utilizada en el @Composable principal de la
     * función GanaderoHomeUI, se necesitará los datos conforme el
     * Composable se active.
     * */
    fun initConstant () {
        viewModelScope.launch { getUserName() }
    }

    /**
     * Actualiza las variables respecto a la enum class [ItemSelect]
     * @param element constante del [ItemSelect].
     * @param value valor proveniente del CallBack del TextField.
     * */
    fun updateVars (element: ItemSelect, value: String) {
        when (element) {
            ItemSelect.LITROS -> { _litros.value = value }
            ItemSelect.GASTOS_ALIMENTOS -> { _gastoAlimentos.value = value }
            ItemSelect.OTROS_GASTOS -> { _otrosGastos.value = value }
        }
    }

    fun updateMilkPrice(value: String) { _textFieldPrecioLeche.value = value }

    /**
     * Muestra las variables correspondientes respecto
     * al enum class [ItemSelect]
     * @return la variable del VM, en función del enum class [ItemSelect]
     * */
    fun showVars (element: ItemSelect): String = when (element) {
        ItemSelect.LITROS -> { _litros.value }
        ItemSelect.GASTOS_ALIMENTOS -> { _gastoAlimentos.value }
        ItemSelect.OTROS_GASTOS -> { _otrosGastos.value }
    }

    private fun validateFields () {
        val c1 = _litros.value.isNotEmpty()
        val c2 = _gastoAlimentos.value.isNotEmpty()
        val c3 = _otrosGastos.value.isNotEmpty()
        val c4 = (_litros.value.toDoubleOrNull() ?: 0.0) > 0.0
        val c5 = (_gastoAlimentos.value.toIntOrNull() ?: 0) > 0
        val c6 = (_otrosGastos.value.toIntOrNull() ?: 0) > 0
        _validator.value = c1 && c2 && c3 && c4 && c5 && c6
    }

    /**
     * Función encargada de guardar el movimiento en la
     * base de datos, esta trae el objeto que ya esta creado en la bd
     * con la función getOne(), para luego actualizar en
     * objeto directamente.
     * */
    fun saveRecord () {
        validateFields()
        viewModelScope.launch {
            val entity = historyDao.getOne(CURRENT_DAY, CURRENT_MONTH, CURRENT_YEAR)
            if (_validator.value) {
                // Realizo actualización InSitu, sin crear funciones aparte
                // sino actualizando el objeto creado.
                entity.litros += _litros.value.toDoubleOrNull() ?: 0.0
                entity.gastosAlimentacion += _gastoAlimentos.value.toIntOrNull() ?: 0
                entity.otrosGastos += _otrosGastos.value.toIntOrNull() ?: 0

                // Para cuando el precio de la leche es igual a (0), entonces
                // actualizo el parémtro del registro que traigo de la tabla historial.
                if (entity.precioLeche == 0)
                    entity.precioLeche = precioLecheDao.getPriceByCurrentMonth(CURRENT_MONTH, CURRENT_YEAR)

                // Realizo la inserción de la entidad actualizada.
                historyDao.update(entity)
                _lastUpdateId.value = entity.id

                clearFields()
            }
        }
    }

    /**
     * Esta la pongo dentro del composable principal para que
     * se vaya actualizando, despues de que se registre un User.
     * */
    private fun getUserName () {
        viewModelScope.launch {
            _username.value = userDao.getNameUser()
        }
    }

    /**
     * Obtiene el precio de la leche y lo guarda en la variable
     * _precioLeche
     * */
    fun getPrecioLeche () {
        viewModelScope.launch {
            _precioLeche.value = precioLecheDao.getPriceByCurrentMonth(CURRENT_MONTH, CURRENT_YEAR).toString()
        }
    }

    /**
     * Función encarga de agregar un registro para la tabla
     * precio_leche, primero utilizando un validador, el cual
     * funciona buscando el registro en función del mes actual
     * y año actual, si, es nulo retorna, si no pues sigue!
     * */
    fun insertPrecioLeche () {
        viewModelScope.launch {
            // Quickly return, si ya hay registro que tenga, mes y año actual
            // entonces la función se cancelará.
            Log.e("InsertPrecioLeche()", "Antes del return")
            if (precioLecheDao.getOne(CURRENT_MONTH, CURRENT_YEAR) != null) {
                _textFieldPrecioLeche.value = ""
                return@launch
            }

            Log.e("InsertPrecioLeche()", "Pasó el return")

            val milk = PrecioLecheEntity(
                price = _textFieldPrecioLeche.value.toIntOrNull() ?: 0,
                month = CURRENT_MONTH,
                year = CURRENT_YEAR
            )

            if (_textFieldPrecioLeche.value.isNotEmpty()) {
                precioLecheDao.insert(milk)
                _textFieldPrecioLeche.value = ""
            }


        }
    }

    /**
     * Función encargada de validar si para el mes, actual
     * se establecio leche.
     * */
    private fun currentMilkPriceIsFill () {
        viewModelScope.launch {
            _currentPriceIsFill.value = precioLecheDao.getOne(CURRENT_MONTH, CURRENT_YEAR) != null
        }
    }

    private fun clearFields () {
        listOf(_litros, _gastoAlimentos, _otrosGastos)
            .forEach { it.value = "" }
    }

}