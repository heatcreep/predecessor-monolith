package com.aowen.predcompanion.core.data.model

import java.text.DecimalFormat
import java.text.DecimalFormatSymbols
import java.util.Locale

actual fun Float?.toDecimal(pattern: String): String {
    val float = this?.toDouble() ?: 0.0
    val symbols = DecimalFormatSymbols(Locale.US)
    val df = DecimalFormat(pattern, symbols)
    return df.format(float)
}
