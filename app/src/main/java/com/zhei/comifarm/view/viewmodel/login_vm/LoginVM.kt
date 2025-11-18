package com.zhei.comifarm.view.viewmodel.login_vm
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.room.util.joinIntoString
import com.zhei.comifarm.data.local.dao.UserDao
import com.zhei.comifarm.data.local.entity.UserEntity
import com.zhei.comifarm.utils.Tools
import com.zhei.comifarm.view.ui.login_ui.LoginEnums
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch

class LoginVM(private val userDao: UserDao) : ViewModel() {

    private val _number = mutableStateOf("")
    val number: State<String> = _number

    private val _yourName = mutableStateOf("")
    val yourName: State<String> = _yourName

    // Variable encargada de guardar el estado de el
    // momento de actuación, del botón si ya es posible guardar.
    private val _isValid = mutableStateOf(false)


    fun updateNumber (value: String, enums: LoginEnums) {
        // Pospongo esta condición, sigo.
        // if (_number.value.replace(" ", "").length < 10) {}
        when (enums) {
            LoginEnums.INPUT_NUMBER -> { _number.value = value }
            LoginEnums.INPUT_NAME -> { _yourName.value = value }
        }
    }

    /**
     * Muestra las variables del ViewModel(), respecto al [LoginEnums] del parámetro.
     * */
    fun showVars (type: LoginEnums): String = when (type) {
        LoginEnums.INPUT_NAME -> _yourName.value
        LoginEnums.INPUT_NUMBER -> _number.value
    }

    /**
     * Se encarga de dar formato tipo: xxx xxx xxxx, al
     * número que se esta escribiendo.
     * */
    fun showNumberWithFormat (digits: String) {
        _number.value = digits
            .filter { it.isDigit() }
            .chunked(3)
            .joinToString(" ")
    }

    /**
     * Validaciones correspondientes antes de guardar
     * esta se pondrá en la principio de la función con un LaunchEffect.
     * */
    private fun validateLogin () {
        // Longitud que debe tener el número sin espacios.
        val numLen = Tools.removeSpacesIntoNumber(_number.value).length == 10
        val numIsNotEmpty = _number.value.isNotEmpty()
        val yourNameIsNotEmpty = _yourName.value.isNotEmpty()
        _isValid.value = numLen && numIsNotEmpty && yourNameIsNotEmpty
    }

    /**
     * Función encargada de guardar el usuario en la
     * base de datos local y cuando haya internet.
     * Una función especial a tener en cuenta y es que cuando
     * haya internet este se subirá al servidor.
     * */
    fun saveUser (onDone: () -> Unit) {
        validateLogin()
        viewModelScope.launch {
            if (_isValid.value) {
                val user = UserEntity(
                    number = Tools.removeSpacesIntoNumber(_number.value),
                    userName = _yourName.value
                )
                userDao.insertUser(user)
                cleanField()
                onDone()
            }
        }
    }

    private fun cleanField () { _number.value = ""; _yourName.value = "" }
}