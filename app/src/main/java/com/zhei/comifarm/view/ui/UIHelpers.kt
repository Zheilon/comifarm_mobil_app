package com.zhei.comifarm.view.ui
import android.annotation.SuppressLint
import android.app.Activity
import android.content.pm.ActivityInfo
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.LocalOverscrollConfiguration
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.systemBars
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.core.view.WindowCompat

/**
 * Calcula el Padding del system bar y el padding del navigation bar,
 * me retorna un Pair, lo hice de esta manera para lograr un poco de flexibilidad
 * */
@Composable fun topAndButtonSafePadding(): Pair<Dp, Dp> {
    val insets = WindowInsets.systemBars.asPaddingValues()
    return insets.calculateTopPadding() to insets.calculateBottomPadding()
}

/**
 * Función encarga de pintar la status bar.
 * */
@Composable fun PaintMyStatusBar(color: Color, darkIcons: Boolean) {
    val window = (LocalView.current.context as? Activity)?.window ?: return
    SideEffect {
        window.statusBarColor = color.toArgb()
        WindowCompat.getInsetsController(window, window.decorView).isAppearanceLightStatusBars = darkIcons
    }
}

/**
 * Función encargada de pintar el Navigation Bar.
 * */
@SuppressLint("ContextCastToActivity")
@Composable
fun PaintNavigationBarColor(color: Color, darkIcons: Boolean?) {
    val activity = LocalContext.current as Activity

    LaunchedEffect(color, darkIcons) {
        // Cambiar color de la barra
        activity.window.navigationBarColor = color.toArgb()

        // Cambiar color de los íconos (claros u oscuros)
        darkIcons?.let {
            WindowCompat.getInsetsController(
                activity.window,
                activity.window.decorView
            ).isAppearanceLightNavigationBars = it
        }

    }
}


/**
 * Retorna la altura total de la pantalla del user
 * en (Dp).
 * */
@Composable fun getDeviceHeightDp () : Dp =
    (LocalConfiguration.current.screenHeightDp.dp)

/**
 * Retorna el ancho total de la pantalla del user
 * en (Dp).
 * */
@Composable fun getDeviceWidthDp () : Dp =
    LocalConfiguration.current.screenWidthDp.dp

/**
 * Esta es una extensión de Modifier, utilizado para
 * dibujar una raya en el borde de abajo.
 * */
fun Modifier.bottomBorder(color: Color, width: Dp) = this.drawBehind {
    val strokeWidth = width.toPx()
    val y = size.height - strokeWidth / 2
    drawLine(
        brush = SolidColor(color),
        start = Offset(0f, y),
        end = Offset(size.width, y)
    )
}

/**
 * Bloquear orientación de la pantalla
 * */
@Composable
fun LockedOrientationScreen() {
    val context = LocalContext.current
    val activity = context as? Activity

    // Bloquear orientación cuando este Composable esté visible
    DisposableEffect(Unit) {
        val originalOrientation = activity?.requestedOrientation
        activity?.requestedOrientation = ActivityInfo.SCREEN_ORIENTATION_PORTRAIT

        onDispose {
            // Restaurar orientación original cuando se salga del Composable
            activity?.requestedOrientation = originalOrientation ?: ActivityInfo.SCREEN_ORIENTATION_UNSPECIFIED
        }
    }
}


/**
 * Se encargar de quitarle las sombras al Scroll del LazyColumn
 * y LazyRow
 * */
@OptIn(ExperimentalFoundationApi::class)
@Composable fun NotOverScroll (block: @Composable () -> Unit) {
    CompositionLocalProvider(LocalOverscrollConfiguration provides null) { block() }
}