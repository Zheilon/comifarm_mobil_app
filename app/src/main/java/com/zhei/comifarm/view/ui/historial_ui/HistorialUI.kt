package com.zhei.comifarm.view.ui.historial_ui
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.zhei.comifarm.domain.model.History
import com.zhei.comifarm.ui.theme.BLUE_ONE
import com.zhei.comifarm.ui.theme.BLUE_TWO
import com.zhei.comifarm.ui.theme.BROWN_FOUR
import com.zhei.comifarm.ui.theme.GREEN_ONE
import com.zhei.comifarm.utils.MyFont
import com.zhei.comifarm.utils.Tools
import com.zhei.comifarm.utils.Tools.formatMiles
import com.zhei.comifarm.view.ui.LockedOrientationScreen
import com.zhei.comifarm.view.ui.NotOverScroll
import com.zhei.comifarm.view.ui.getDeviceWidthDp
import com.zhei.comifarm.view.viewmodel.history_vm.HistoryVM
import com.zhei.comifarm.view.viewmodel.home_vm.HomeVM
import kotlinx.coroutines.delay

enum class ItemSelect {
    LITROS, GASTOS_ALIMENTOS, OTROS_GASTOS;
}

// TODO: Tomo en ancho de la pantalla, y le resto 20.dp del
//  start del Column() principal y el end de este mismo, para
//  luego dividirlo entre 3 y para definir el tamaño.
private val tamCards: @Composable () -> Dp = { (getDeviceWidthDp() - (40.dp)) / 3 }


@Composable fun HistorialUI (
    historyVM: HistoryVM,
    homeVM: HomeVM,
    padding: Pair<Dp, Dp>
) {
    LockedOrientationScreen()

    LaunchedEffect(Unit) { historyVM.recolectValues() }

    Column (
        modifier = Modifier
            .fillMaxSize()
            .background(brush = Brush.verticalGradient(listOf(BLUE_ONE, BLUE_TWO)))
            .padding(start = 20.dp, end = 20.dp, top = padding.first, bottom = 230.dp)
    ) {
        Spacer(modifier = Modifier.height(10.dp))
        FirstHistorialTitle()

        Spacer(modifier = Modifier.height(10.dp))

        Titles()
        Spacer(modifier = Modifier.height(30.dp))

        BoxTotalBanner(historyVM)
        Spacer(modifier = Modifier.height(30.dp))

        BoxDailyBanner(historyVM, homeVM)
    }
}

@Composable private fun FirstHistorialTitle () {

    Text(
        text = "Historial ${Tools.getCurrentMonthName()}",
        fontSize = 20.sp,
        fontFamily = MyFont.workSansRegular,
        fontWeight = FontWeight.Bold,
        color = Color.Black
    )
}

@Composable private fun Titles() {

    Row (
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center
    ) {

        OneTitle("Leche entregada")

        OneTitle("Gastos en alimentación")

        OneTitle("Otros\ngastos")
    }
}

@Composable private fun OneTitle(text: String, tam: Dp = tamCards()) {

    Text(
        text = text,
        fontFamily = MyFont.workSansRegular,
        fontSize = 16.sp,
        modifier = Modifier
            .width(tam)
            .padding(top = 7.dp, bottom = 7.dp),
        color = Color.Black,
        textAlign = TextAlign.Center,
        lineHeight = 17.sp
    )
}

@Composable private fun BoxTotalBanner (
    historyVM: HistoryVM
) {

    val rounded = RoundedCornerShape(10.dp)

    // Column Father
    Column (
        modifier = Modifier
            .fillMaxWidth()
            .shadow(5.dp, rounded)
            .background(Color.White, rounded)
            .padding(10.dp)
    ) {

        CustomBanner("Total")

        Spacer(modifier = Modifier.height(10.dp))

        HorizontalDivider(color = Color.LightGray)

        Spacer(modifier = Modifier.height(10.dp))

        Row (
            modifier = Modifier
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {

            BoxesIntoTotal("L", ItemSelect.LITROS, historyVM)

            BoxesIntoTotal("$", ItemSelect.GASTOS_ALIMENTOS, historyVM)

            BoxesIntoTotal("$", ItemSelect.OTROS_GASTOS, historyVM)
        }
    }
}

@Composable private fun CustomBanner (title: String) {

    Text (
        text = title,
        modifier = Modifier.fillMaxWidth(), 
        textAlign = TextAlign.Center,
        fontSize = 20.sp,
        fontFamily = MyFont.workSansRegular, 
        fontWeight = FontWeight.Bold
    )
}

@Composable private fun BoxesIntoTotal (
    sufix: String,
    select: ItemSelect,
    historyVM: HistoryVM
) {

    val conditionalOne = if (sufix == "L") "L" else ""

    Text(
        text = "${historyVM.showVars(select)}$conditionalOne",
        fontSize = 18.sp,
        fontFamily = MyFont.workSansRegular,
        // TODO: ¿Qué son estos 10.dp?, son el padding del Column Father
        //  del composable BoxTotalBanner().
        modifier = Modifier.width(tamCards() - 10.dp),
        textAlign = TextAlign.Center
    )
}


@Composable private fun BoxDailyBanner (
    history: HistoryVM,
    homeVM: HomeVM
) {

    val rounded = RoundedCornerShape(10.dp)

    // Column Father
    Column (
        modifier = Modifier
            .fillMaxWidth()
            .shadow(5.dp, rounded)
            .background(Color.White, rounded)
            .padding(10.dp)
    ) {

        CustomBanner("Rendimiento Diario")
        
        Spacer(modifier = Modifier.height(10.dp))

        CustomLazyColumn(history, homeVM)
    }
}

@Composable private fun CustomLazyColumn(
    historyVM: HistoryVM,
    homeVM: HomeVM
) {
    val historyList by historyVM.listRecords.collectAsState()
    val updateId by homeVM.lastUpdateId.collectAsState()
    val listState = rememberLazyListState()

    LaunchedEffect(updateId) {
        updateId?.let { id ->
            val index = historyList.indexOfFirst { it.id == id }
            if (index != -1) listState.animateScrollToItem(index, -140)
        }
    }

    NotOverScroll {
        LazyColumn (state = listState, modifier = Modifier.fillMaxWidth()) {
            item { Spacer(modifier = Modifier.height(10.dp)) }
            items(historyList) { history -> ItemColumn(history, historyVM, updateId) }
            item { Spacer(modifier = Modifier.height(10.dp)) }
        }
    }
}

@Composable private fun ItemColumn(
    history: History,
    historyVM: HistoryVM,
    indexUpdated: Int?
) {
    Spacer(modifier = Modifier.height(5.dp))

    var highLight by remember { mutableStateOf((indexUpdated ?: -1) == history.id) }
    val background = if (highLight) BROWN_FOUR else Color.White
    val border = if (highLight) 1.dp else 0.dp
    val colorBorder = if (highLight) Color.Red else Color.Transparent

    LaunchedEffect(highLight) {
        if (highLight) delay(1500)
        highLight = false
    }

    Column (
        modifier = Modifier
            .fillMaxWidth()
            .border(border, colorBorder, RoundedCornerShape(10.dp))
    ) {
        
        Spacer(modifier = Modifier.height(5.dp))
        
        Row (
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {

            BoxesOfItem("L", history, historyVM, ItemSelect.LITROS)

            BoxesOfItem("$", history, historyVM, ItemSelect.GASTOS_ALIMENTOS)

            BoxesOfItem("$", history, historyVM, ItemSelect.OTROS_GASTOS)
        }

        BoxOfNameDay(history)
    }
    
    Spacer(modifier = Modifier.height(5.dp))

    HorizontalDivider(color = Color.LightGray)

}

@Composable private fun BoxOfNameDay (history: History) {
    Text(
        text = "${Tools.getDayName(history.day, history.month, history.year)}, ${if (history.day.toString().length == 1) "0${history.day}" else history.day}",
        fontFamily = MyFont.workSansRegular,
        fontSize = 15.sp, 
        modifier = Modifier.fillMaxWidth(), 
        textAlign = TextAlign.Center, 
        fontWeight = FontWeight.Bold
    )
}

@Composable private fun BoxesOfItem (
    sufix: String,
    history: History,
    historyVM: HistoryVM,
    itemToSelect: ItemSelect
) {
    val conditionalLitro = if (sufix == "L") "L" else ""
    val value = (historyVM.selectOne(itemToSelect, history) as Number).formatMiles()

    Text(
        text = "$value$conditionalLitro",
        fontSize = 16.sp,
        fontFamily = MyFont.workSansRegular,
        // TODO: ¿Qué son estos 10.dp?, son el padding del Column Father
        //  del composable BoxTotalBanner().
        modifier = Modifier.width(tamCards() - 10.dp),
        textAlign = TextAlign.Center
    )
}