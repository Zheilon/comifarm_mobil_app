package com.zhei.comifarm.view.ui.ganadero_home_ui
import android.util.Log
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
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
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.zhei.comifarm.ui.theme.BLUE_ONE
import com.zhei.comifarm.ui.theme.BLUE_TWO
import com.zhei.comifarm.ui.theme.GREEN_ONE
import com.zhei.comifarm.ui.theme.GREEN_TWO
import com.zhei.comifarm.utils.MyFont
import com.zhei.comifarm.utils.Tools
import com.zhei.comifarm.utils.Tools.formatMiles
import com.zhei.comifarm.view.ui.LockedOrientationScreen
import com.zhei.comifarm.view.ui.PaintMyStatusBar
import com.zhei.comifarm.view.ui.PaintNavigationBarColor
import com.zhei.comifarm.view.ui.historial_ui.ItemSelect
import com.zhei.comifarm.view.viewmodel.home_vm.HomeVM


@Composable fun GanaderoHomeUI (
    homeVM: HomeVM,
    padding: Pair<Dp, Dp>,
    onNavigate: () -> Unit
) {
    LaunchedEffect(Unit) { homeVM.initConstant() }
    homeVM.getPrecioLeche() // Lo pongo aquí para que se muestre inmediatamente the first time.

    PaintMyStatusBar(Color.Transparent, true)

    val list by homeVM.tempList.collectAsState()
    Log.e("List Prices", list.toString())

    LazyColumn (
        modifier = Modifier
            .fillMaxSize()
            .background(brush = Brush.verticalGradient(listOf(BLUE_ONE, BLUE_TWO, GREEN_ONE)))
            .padding(start = 25.dp, end = 25.dp, top = padding.first),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        item { ButtonToHistory(homeVM, onNavigate = onNavigate) }

        item { Spacer(modifier = Modifier.height(10.dp)) }

        item { ShowMilkPrice(homeVM) }

        item { Spacer(modifier = Modifier.height(20.dp)) }

        item { Registers("Litros de Leche Entregados","L", ItemSelect.LITROS, homeVM) }

        item { Spacer(modifier = Modifier.height(25.dp)) }

        item { Registers(title = "Gasto en Alimentos","$", ItemSelect.GASTOS_ALIMENTOS, homeVM) }

        item { Spacer(modifier = Modifier.height(25.dp)) }

        item { Registers("Otros Gastos","$", ItemSelect.OTROS_GASTOS, homeVM) }

        item { Spacer(modifier = Modifier.height(25.dp)) }

        item { ButtonToRegister(homeVM) }

        item { Spacer(modifier = Modifier.height(25.dp)) }

        item { ButtonForEstablishMilkPrice(homeVM) }
    }
}

@Composable private fun ShowMilkPrice(homeVM: HomeVM) {

    val price by homeVM.priceLeche.collectAsState()

    Row (
        modifier = Modifier
            .fillMaxWidth()
            .border(1.dp, Color.Black, RoundedCornerShape(50.dp))
            .background(Color.Transparent, RoundedCornerShape(5.dp))
            .padding(start = 10.dp, end = 10.dp, top = 5.dp, bottom = 5.dp)
    ) {

        Text(
            text = "Precio de leche (L), ${Tools.getCurrentMonthName()}.",
            fontSize = 13.sp
        )

        Spacer(modifier = Modifier.weight(1f))

        Text(
            text = "$ ${(price.toIntOrNull() ?: 0).formatMiles()}",
            fontSize = 17.sp,
            fontWeight = FontWeight.Bold,
            fontFamily = MyFont.workSansRegular
        )
    }
}

@Composable private fun ButtonToHistory(
    homeVM: HomeVM,
    onNavigate: () -> Unit
) {

    val rounded = RoundedCornerShape(10.dp)

    Row (
        modifier = Modifier.fillMaxWidth()
    ) {

        Button(
            colors = ButtonDefaults.buttonColors(GREEN_ONE),
            elevation = ButtonDefaults.buttonElevation(8.dp),
            shape = rounded,
            onClick = onNavigate
        ) {

            Text(
                text = "Historial",
                fontFamily = MyFont.soraSemiBold,
                color = Color.White,
                fontSize = 19.sp
            )
        }

        Spacer(modifier = Modifier.weight(1f))

        TextWelcomeUser(homeVM)
    }
}

@Composable private fun TextWelcomeUser(homeVM: HomeVM) {

    Text(
        text = buildAnnotatedString {
            withStyle(
                style = SpanStyle(
                    fontSize = 14.sp
                )
            ) { append("!Bienvenido\n") }
            withStyle(
                style = SpanStyle(
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )
            ) { append("${homeVM.username.value}!") }
        },
        fontFamily = MyFont.workSansRegular,
        lineHeight = 18.sp,
        textAlign = TextAlign.End
    )
}

@Composable private fun Registers(
    title: String,
    textValue: String,
    select: ItemSelect,
    homeVM: HomeVM
) {

    val rounded = RoundedCornerShape(20.dp)

    Column (
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.White, rounded)
            .padding(top = 10.dp, bottom = 10.dp, start = 30.dp, end = 30.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        TitleInRegisters(title)

        Spacer(modifier = Modifier.height(10.dp))

        Box (
            modifier = Modifier.fillMaxWidth(),
            contentAlignment = Alignment.Center
        ) {

            HorizontalDivider(color = BLUE_TWO, thickness = 3.dp)

            Row (
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {

                TextFieldData(Modifier.width(200.dp), select, homeVM)

                Spacer(modifier = Modifier.weight(1f))

                TextValue(textValue)
            }
        }
    }
}

@Composable private fun TitleInRegisters(title: String) {

    val rounded = RoundedCornerShape(10.dp)

    Text(
        text = title,
        color = Color.Black,
        textAlign = TextAlign.Center,
        fontSize = 18.sp,
        fontFamily = MyFont.workSansRegular,
        fontWeight = FontWeight.Bold,
        modifier = Modifier
            .shadow(0.5.dp, rounded)
            .background(Color.White, rounded)
            .padding(start = 10.dp, end = 10.dp)
    )
}

@Composable private fun TextFieldData (
    modifier: Modifier,
    select: ItemSelect,
    homeVM: HomeVM
) {
    TextField(
        value = homeVM.showVars(select),
        onValueChange = { homeVM.updateVars(select, it) },
        modifier = modifier,
        textStyle = TextStyle(
            fontSize = 21.sp,
            fontFamily = MyFont.workSansRegular,
            color = Color.Black,
        ),
        colors = TextFieldDefaults.colors(
            focusedContainerColor = Color.White,
            unfocusedContainerColor = BLUE_ONE,
            focusedIndicatorColor = GREEN_ONE,
            unfocusedIndicatorColor = Color.White,
        ),
        keyboardOptions = KeyboardOptions(
            imeAction = ImeAction.Done,
            keyboardType = KeyboardType.Number
        ),
        shape = RoundedCornerShape(20.dp),

    )
}

@Composable private fun TextValue(value: String) {

    val rounded = RoundedCornerShape(10.dp)

    Text(
        text = value,
        modifier = Modifier
            .shadow(8.dp, rounded)
            .background(BLUE_TWO, rounded)
            .padding(top = 10.dp, bottom = 10.dp, start = 15.dp, end = 15.dp),
        color = Color.White
    )
}

@Composable private fun ButtonToRegister(homeVM: HomeVM) {

    val focus = LocalFocusManager.current
    val rounded = RoundedCornerShape(10.dp)

    Button (
        modifier = Modifier.fillMaxWidth(),
        colors = ButtonDefaults.buttonColors(GREEN_ONE),
        elevation = ButtonDefaults.buttonElevation(8.dp),
        shape = rounded,
        onClick = { homeVM.saveRecord(); focus.clearFocus() }
    ) {

        Text(
            text = "Registrar Información",
            fontFamily = MyFont.soraSemiBold,
            color = Color.White,
            fontSize = 17.sp
        )
    }
}

@Composable private fun ButtonForEstablishMilkPrice (homeVM: HomeVM) {

    val rounded = RoundedCornerShape(10.dp)
    var changeState by remember { mutableStateOf(false) }

    var isClicked by remember { mutableStateOf(false) }
    if (isClicked) PaintNavigationBarColor(color = Color.White, darkIcons = null) else
        PaintNavigationBarColor(color = GREEN_ONE, darkIcons = null)

    Button (
        modifier = Modifier.fillMaxWidth(),
        colors = ButtonDefaults.buttonColors(GREEN_ONE),
        elevation = ButtonDefaults.buttonElevation(8.dp),
        shape = rounded,
        onClick = { changeState = true; isClicked = true }
    ) {

        Text(
            text = "Establecer precio de leche",
            fontFamily = MyFont.soraSemiBold,
            color = Color.White,
            fontSize = 17.sp
        )
    }

    // Este if es super importante para usar ModalBottomSheet(), ya que
    // se encarga de regular la aparición de este.
    if (changeState) CustomModalBottom(homeVM) { changeState = it; isClicked = it }
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable private fun CustomModalBottom (
    homeVM: HomeVM,
    onChange: (Boolean) -> Unit
) {

    val state = rememberModalBottomSheetState()

    ModalBottomSheet(
        scrimColor = Color.Transparent,
        containerColor = Color.White,
        onDismissRequest = { onChange(false) },
        sheetState = state
    ) {

        Column (
            modifier = Modifier
                .fillMaxWidth()
                .background(Color.White)
                .padding(start = 20.dp, bottom = 10.dp)
        ) {

            ModalBottomItem(
                homeVM = homeVM,
                onChange = { onChange(it) }
            )
        }
    }
}

@Composable private fun ModalBottomItem(
    homeVM: HomeVM,
    onChange: (Boolean) -> Unit
) {

    Column (
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = "Ingresa el precio de leche",
            fontSize = 18.sp,
            fontFamily = MyFont.workSansRegular,
            fontWeight = FontWeight.Bold,
            color = Color.Black
        )

        Row (
            modifier = Modifier
                .fillMaxWidth()
                .height(55.dp)
        ) {

            TextField(
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = Color.White,
                    unfocusedContainerColor = Color.White,
                    focusedIndicatorColor = Color.Black,
                    unfocusedIndicatorColor = Color.Black
                ),
                value = homeVM.textFieldPrecioLeche.value,
                onValueChange = { homeVM.updateMilkPrice(it) },
                keyboardOptions = KeyboardOptions(
                    imeAction = ImeAction.Done,
                    keyboardType = KeyboardType.Number
                ),
                textStyle = TextStyle(
                    color = Color.Black,
                    fontFamily = MyFont.workSansRegular,
                    fontSize = 18.sp,
                )
            )

            Row (
                modifier = Modifier
                    .fillMaxSize()
                    .padding(start = 15.dp, end = 15.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {

                Button(
                    colors = ButtonDefaults.buttonColors(GREEN_ONE),
                    modifier = Modifier.fillMaxSize(),
                    shape = RoundedCornerShape(10.dp),
                    onClick = { // En este onClick, cambio de precio pues!!
                        homeVM.insertPrecioLeche()
                        onChange(false)
                    }
                ) {

                    Icon(
                        imageVector = Icons.Default.Check,
                        contentDescription = "check",
                        modifier = Modifier.size(30.dp),
                        tint = Color.White
                    )
                }
            }
        }
    }
}
