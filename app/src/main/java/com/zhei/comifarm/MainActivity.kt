package com.zhei.comifarm
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.CompositionLocalProvider
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import com.google.firebase.firestore.auth.User
import com.zhei.comifarm.data.remote.repository.ClientRepository
import com.zhei.comifarm.dependencies.LocalComiFarmDependencies
import com.zhei.comifarm.dependencies.comifarmDeps
import com.zhei.comifarm.ui.theme.ComifarmTheme
import com.zhei.comifarm.view.nav.MyNavGraph
import com.zhei.comifarm.view.viewmodel.history_vm.HistoryVM
import com.zhei.comifarm.view.viewmodel.home_vm.HomeVM
import com.zhei.comifarm.view.viewmodel.init_vm.InitVM
import com.zhei.comifarm.view.viewmodel.state_scene_vm.StateSceneVM
import com.zhei.comifarm.view.viewmodel.userVM.UserVM
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity () {

    // Realizo estas inicializaciones desde Scope.
    private lateinit var stateVM: StateSceneVM
    private lateinit var initVM: InitVM
    private lateinit var userVM: UserVM
    private lateinit var historyVM: HistoryVM
    private lateinit var homeVM: HomeVM

    // Inicialización unica de las dependencias.
    private val deps by lazy { comifarmDeps(this) }

    override fun onCreate(savedInstanceState: Bundle?)
    {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        // Estado del usuario dentro del dispositivo.
        // ----------------------------------------------------------------
        userVM = ViewModelProvider(this, deps.userFact)[UserVM::class.java]
        // Acciones iniciales con bd
        // ----------------------------------------------------------------
        initVM = ViewModelProvider(this, deps.initFact)[InitVM::class.java]
        // Acciones con base de datos local al momento de inicialización, utilizada para
        // el manejo de las escenas.
        // ----------------------------------------------------------------
        stateVM = ViewModelProvider(this, deps.stateFact)[StateSceneVM::class.java]
        // Inicialización global del ViewModel(), HistoryVM
        // ----------------------------------------------------------------
        historyVM = ViewModelProvider(this, deps.historyFact)[HistoryVM::class.java]
        // Inicialización global del ViewModel(), HomeVM
        // ----------------------------------------------------------------
        homeVM = ViewModelProvider(this, deps.homeFact)[HomeVM::class.java]

        setContent {
            CompositionLocalProvider(
                LocalComiFarmDependencies provides deps
            ) { ComifarmTheme { MyNavGraph(stateVM, userVM, historyVM, homeVM) } }
        }

    }
}