package com.zhei.comifarm.view.viewmodel.history_vm
import android.util.Log
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableDoubleStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.zhei.comifarm.data.local.dao.HistoryDao
import com.zhei.comifarm.domain.model.History
import com.zhei.comifarm.mappers.toDomain
import com.zhei.comifarm.utils.CURRENT_MONTH
import com.zhei.comifarm.utils.CURRENT_YEAR
import com.zhei.comifarm.utils.Tools.formatMiles
import com.zhei.comifarm.view.ui.historial_ui.ItemSelect
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

/**
 * Esta clase tendra un scope global MainActivity inicialization.
 * */
class HistoryVM(private val historyDao: HistoryDao) : ViewModel() {

    private val _totalLitros = mutableDoubleStateOf(0.0)
    val totalLitros: State<Double> = _totalLitros

    private val _totalGastoAlimentacion = mutableIntStateOf(0)
    val totalGastoAlimentacion: State<Int> = _totalGastoAlimentacion

    private val _totalOtrosGastos = mutableIntStateOf(0)
    val totalOtrosGastos: State<Int> = _totalOtrosGastos

    val listRecords: StateFlow<List<History>> = historyDao.getAllByMonthYear(CURRENT_MONTH, CURRENT_YEAR)
        .map { it.map { entity -> entity.toDomain() } }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    /**
     *
     * */
    fun selectOne (select: ItemSelect, history: History): Any = when (select) {
        ItemSelect.LITROS -> history.litros
        ItemSelect.GASTOS_ALIMENTOS -> history.gastosAlimentacion
        ItemSelect.OTROS_GASTOS -> history.otrosGastos
    }

    /**
     *
     * */
    fun recolectValues () {
        viewModelScope.launch {
            _totalLitros.doubleValue = historyDao.sumTotalLitrosByMonth(CURRENT_MONTH, CURRENT_YEAR)
            _totalGastoAlimentacion.intValue = historyDao.sumTotalGastosAlimentacionByMonth(CURRENT_MONTH, CURRENT_YEAR)
            _totalOtrosGastos.intValue = historyDao.sumTotalOtrosGastosByMonth(CURRENT_MONTH, CURRENT_YEAR)
        }
    }

    /**
     *
     * */
    fun showVars (item: ItemSelect): String = when (item) {
        ItemSelect.LITROS -> { _totalLitros.doubleValue.formatMiles() }
        ItemSelect.GASTOS_ALIMENTOS -> { _totalGastoAlimentacion.intValue.formatMiles() }
        ItemSelect.OTROS_GASTOS -> { _totalOtrosGastos.intValue.formatMiles() }
    }

}