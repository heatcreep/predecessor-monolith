package com.aowen.predcompanion.core.ui.model.helpers

import kotlin.math.abs
import kotlin.math.pow
import kotlin.math.roundToLong

fun Float.toPercentageString(decimals: Int = 0): String =
    (this * 100).toDouble().toDecimalString(decimals) + "%"

/** Rounds to [decimals] places, always with a period as the separator. */
fun Double.toDecimalString(decimals: Int): String {
    val scale = 10.0.pow(decimals).toLong()
    val scaled = (abs(this) * scale).roundToLong()
    val sign = if (this < 0 && scaled != 0L) "-" else ""
    val whole = scaled / scale
    if (decimals == 0) return "$sign$whole"
    val fraction = (scaled % scale).toString().padStart(decimals, '0')
    return "$sign$whole.$fraction"
}

fun Long.toSignedString(): String = if (this < 0) "$this" else "+$this"
