package com.zhei.comifarm.view.ui.login_ui
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.zhei.comifarm.dependencies.LocalComiFarmDependencies
import com.zhei.comifarm.dependencies.comifarmDeps
import com.zhei.comifarm.ui.theme.BLUE_ONE
import com.zhei.comifarm.ui.theme.BLUE_TWO
import com.zhei.comifarm.ui.theme.ComifarmTheme
import com.zhei.comifarm.utils.MyFont
import com.zhei.comifarm.view.viewmodel.login_vm.LoginVM
import kotlinx.coroutines.delay
import kotlin.math.log

enum class LoginEnums { INPUT_NAME, INPUT_NUMBER; }

@Preview
@Composable private fun Previewer () {
    CompositionLocalProvider (
        LocalComiFarmDependencies provides comifarmDeps(LocalContext.current)
    ) {
        ComifarmTheme {
            LoginUI (
                padding = Pair(0.dp, 0.dp)
            ) {}
        }
    }
}

/**
 * Pongo la instacia del [LoginVM] de manera local,
 * para que solo se mantenga viva si el composable
 * tambien lo esta.
 * */
@Composable fun LoginUI (
    loginVM: LoginVM = viewModel(factory = LocalComiFarmDependencies.current.loginFact),
    padding: Pair<Dp, Dp>,
    onDone: () -> Unit
) {
    val focus = LocalFocusManager.current

    Column (
        modifier = Modifier
            .fillMaxSize()
            .background(brush = Brush.verticalGradient(listOf(BLUE_TWO, Color.White)))
            .padding(
                top = padding.first,
                start = 40.dp,
                end = 40.dp,
                bottom = padding.second
            )
            .pointerInput(Unit) { detectTapGestures { focus.clearFocus() } }
            .graphicsLayer { translationY = -320f },
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        TitleInputYourName()

        Spacer(modifier = Modifier.height(20.dp))

        BoxToPutYourName(loginVM, LoginEnums.INPUT_NAME)

        Spacer(modifier = Modifier.height(20.dp))

        TitleLogin()

        Spacer(modifier = Modifier.height(20.dp))

        BoxToPutNumber(loginVM, LoginEnums.INPUT_NUMBER)

        Spacer(modifier = Modifier.height(25.dp))

        ButtonToSave (loginVM = loginVM, onDone = onDone)
    }
}

@Composable private fun TitleInputYourName() {
    Text(
        text = "¡Ingresa tu nombre!",
        fontFamily = MyFont.workSansRegular,
        fontSize = 25.sp,
        color = Color.Black,
        fontWeight = FontWeight.Bold,
        textAlign = TextAlign.Left,
        modifier = Modifier.fillMaxWidth()
    )
}

@Composable private fun TitleLogin() {
    Text(
        text = "Registrate con tu\nnúmero de teléfono",
        fontFamily = MyFont.workSansRegular,
        fontSize = 25.sp,
        color = Color.Black,
        fontWeight = FontWeight.Bold,
        textAlign = TextAlign.Left,
        modifier = Modifier.fillMaxWidth()
    )
}

@Composable private fun BoxToPutYourName(loginVM: LoginVM, type: LoginEnums) {

    val rounded = RoundedCornerShape(10.dp)

    Row (
        modifier = Modifier
            .fillMaxWidth()
            .shadow(8.dp, rounded)
            .background(Color.White, rounded)
            .padding(15.dp),
        horizontalArrangement = Arrangement.Start,
        verticalAlignment = Alignment.CenterVertically
    ) {

        TextFieldNumber(
            modifier = Modifier.weight(1f),
            loginVM = loginVM,
            type = type
        )
    }
}

@Composable private fun BoxToPutNumber(loginVM: LoginVM, type: LoginEnums) {

    val rounded = RoundedCornerShape(10.dp)

    Row (
        modifier = Modifier
            .fillMaxWidth()
            .shadow(8.dp, rounded)
            .background(Color.White, rounded)
            .padding(15.dp),
        horizontalArrangement = Arrangement.Start,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text (
            text = "+57",
            fontSize = 18.sp,
            fontFamily = MyFont.soraSemiBold,
            color = Color.Black,
            textAlign = TextAlign.Center,
        )

        Spacer(modifier = Modifier.width(10.dp))

        VerticalDivider(
            modifier = Modifier.height(30.dp),
            color = Color.LightGray,
            thickness = 2.dp
        )

        Spacer(modifier = Modifier.width(10.dp))

        TextFieldNumber(
            modifier = Modifier.weight(1f),
            loginVM = loginVM,
            type = type
        )
    }
}

@Composable private fun TextFieldNumber (
    modifier: Modifier,
    loginVM: LoginVM,
    type: LoginEnums
) {
    TextField(
        value = loginVM.showVars(type),
        onValueChange = { loginVM.updateNumber(it, type) },
        textStyle = TextStyle(
            fontSize = 20.sp,
            fontFamily = MyFont.workSansRegular, 
            color = Color.Black,
        ),
        modifier = modifier,
        colors = TextFieldDefaults.colors(
            focusedContainerColor = Color.Transparent,
            unfocusedContainerColor = Color.Transparent,
            focusedIndicatorColor = BLUE_TWO,
            unfocusedLabelColor = Color.Transparent
        ),
        keyboardOptions = KeyboardOptions(
            imeAction = ImeAction.Done,
            keyboardType = if (type == LoginEnums.INPUT_NUMBER) KeyboardType.Number else KeyboardType.Text
        )
    )
}

@Composable private fun ButtonToSave (
    loginVM: LoginVM,
    onDone: () -> Unit
) {
    val rounded = RoundedCornerShape(10.dp)

    var clicked by remember { mutableStateOf(false) }
    val focus = LocalFocusManager.current

    LaunchedEffect(clicked) {
        if (clicked) {
            delay(500)
            loginVM.saveUser(onDone = onDone)
            clicked = false
        }
    }

    Button (
        elevation = ButtonDefaults.buttonElevation(8.dp),
        colors = ButtonDefaults.buttonColors(BLUE_TWO),
        shape = rounded,
        modifier = Modifier
            .fillMaxWidth()
            .height(50.dp),
        onClick = {
            // Al momento de oprimir, clicked será igual a [ true ] y
            // despues limpio el foco del teclado.
            clicked = true
            focus.clearFocus()
        }
    ) {

        Text(text = "Siguiente", fontSize = 18.sp, color = Color.White)
    }
}