package com.zhei.comifarm.view.ui.splash_screen_ui
import android.util.Log
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.sp
import com.zhei.comifarm.ui.theme.BLUE_ONE
import com.zhei.comifarm.ui.theme.BROWN_ONE
import com.zhei.comifarm.ui.theme.GREEN_ONE
import com.zhei.comifarm.utils.MyFont
import com.zhei.comifarm.view.ui.LockedOrientationScreen
import kotlinx.coroutines.delay


@Composable fun SplashScreenUI (onChange: () -> Unit)
{
    Log.e("Compose Messagge", "Entering SplashScreenUI")
    LockedOrientationScreen()

    NameCompanyAnime (onChange = { onChange() })
}


@Composable private fun NameCompanyAnime (onChange: () -> Unit)
{
    // Variables encargadas de almacenar los estados de
    // la duración de las animaciones.
    var stateOne by remember { mutableStateOf(false) }
    var stateTwo by remember { mutableStateOf(false) }

    val textOne = animatedMovementForL(distance = -700f, delay = 200) { stateOne = it }
    val textTwo = animatedMovementForL(distance = 700f, delay = 200) { stateTwo = it }

    // Validación para cuando ambas escenas hayan terminado.
    if (stateOne && stateTwo) onChange()

    Column (
        modifier = Modifier
            .fillMaxSize()
            .background(BLUE_ONE),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = buildAnnotatedString {
                withStyle(
                    style = SpanStyle(fontSize = 60.sp)
                ) { append("C") }

                withStyle(
                    style = SpanStyle(fontSize = 40.sp)
                ) { append("omi") }
            },
            fontFamily = MyFont.frederickaTheGreatRegular,
            color = BROWN_ONE,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.graphicsLayer { translationX = textOne }
        )

        Text(
            text = buildAnnotatedString {
                withStyle(
                    style = SpanStyle(fontSize = 50.sp)
                ) { append("F") }

                withStyle(
                    style = SpanStyle(fontSize = 30.sp)
                ) { append("arm") }
            },
            fontFamily = MyFont.frederickaTheGreatRegular,
            color = GREEN_ONE,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.graphicsLayer { translationX = textTwo; translationY = -20f }
        )
    }
}


/**
 * Función encargada de realizar un desplazamiento de
 * la posición de un composable.
 * */
@Composable private fun animatedMovementForL (distance: Float, delay: Long, onChange: (Boolean) -> Unit) : Float
{
    var init by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        delay(delay)
        init = !init
        // Delay utilizado para cuando las animaciones terminen.
        // Eyyy este delay es muy clave para el cambio de pantalla, y este
        // es totalmente diferente al de (init).
        delay(1300)
        onChange(true)
    }

    return animateFloatAsState(
        targetValue = if (init) 0f else distance,
        animationSpec = tween(600),
        label = "").value
}