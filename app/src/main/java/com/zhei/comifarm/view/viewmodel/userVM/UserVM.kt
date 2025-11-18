package com.zhei.comifarm.view.viewmodel.userVM
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.zhei.comifarm.data.local.dao.UserDao
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class UserVM(private val userDao: UserDao) : ViewModel() {

    private val _isLogged = MutableStateFlow(true)
    val isLogged: StateFlow<Boolean> = _isLogged.asStateFlow()

    init {
        viewModelScope.launch {
            // Ojo con esta logica tan rara!
            // te explico: cuando la respuesta de la db room
            // sea null entoces por defecto será [ true ],
            // ¿Por qué? Este [ true ] lo usaré para afirmar que
            // no hay una entidad user creada, si, es [ true ]
            // pues entrará en la escena del LoginUI, para luego en el
            // CallBack, actualizar el state de la entidad user, a [ false ].
            _isLogged.value = userDao.userIsLogged() ?: true
        }
    }
}