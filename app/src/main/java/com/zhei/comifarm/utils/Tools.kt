package com.zhei.comifarm.utils
import android.content.Context
import android.util.Log
import java.text.NumberFormat
import java.time.LocalDate
import java.time.YearMonth
import java.time.format.TextStyle
import java.util.Locale

/**
 * Objeto encargado de mantener las utilidades, estas son
 * las funciones.
 *
 * @see safeClick
 * @see removeSpacesIntoNumber
 * @see daysOfTheMonth
 * @see getDayName
 * @see getCurrentMonthName
 * @see capitalizar
 * @see formatMiles
 * */
object Tools {

    /**
     * Esta función ayuda mucho, bastante! para evitar que se
     * generen más eventos, por efectos de que el usuario
     * pulse un botón varias veces seguidas.
     * */
    fun safeClick(lastClick: Long, onSure: (Long) -> Unit) {
        val now = System.currentTimeMillis()
        if (now - lastClick > 1000L) onSure(now)
    }

    /**
     * Remueve los espacios de un número, ya que este tiene
     * los patrones xxx xxx xxxx.
     * */
    fun removeSpacesIntoNumber (number: String) =
        number.replace(" ", "")

    /**
     * Me dá los días que tienen el mes actual
     * respecto el año actual.
     * @return La cantidad de días que tiene el mes.
     * */
    fun daysOfTheMonth (): Int =
        YearMonth.of(CURRENT_YEAR, CURRENT_MONTH).lengthOfMonth()

    /**
     * Me dá el nombre del día respecto, al día, mes, año.
     * @return Retorna el nombre del día.
     * */
    fun getDayName (day: Int, month: Int, year: Int) =
        LocalDate.of(year, month, day).dayOfWeek.getDisplayName(TextStyle.FULL, Locale("es")).capitalizar()

    /**
     * @return El nombre del mes actual
     * */
    fun getCurrentMonthName (): String =
        LocalDate.now().month.getDisplayName(TextStyle.FULL, Locale("es")).capitalizar()

    /**
     * Función extend para capitalizar una cadena de texto.
     * */
    fun String.capitalizar (): String =
        this.replaceFirstChar { it.uppercase() }

    /**
     * Fución extend encargada de retornar el número formateado a miles.
     * */
    fun Number.formatMiles (): String =
        NumberFormat.getInstance(Locale("es", "CO")).format(this)
}