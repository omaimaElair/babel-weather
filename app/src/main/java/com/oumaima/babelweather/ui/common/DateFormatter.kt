package com.oumaima.babelweather.ui.common

import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.util.Locale

fun LocalDate.toStringDate(): String{
    val formatter = DateTimeFormatter.ofPattern("EEEE, dd-MMM-yyyy", Locale.ENGLISH)
    return this.format(formatter)
}

