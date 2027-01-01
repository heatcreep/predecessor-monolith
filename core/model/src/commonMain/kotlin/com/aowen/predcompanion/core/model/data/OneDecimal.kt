package com.aowen.predcompanion.core.model.data

import kotlin.math.abs
import kotlin.math.roundToLong

// String.format is JVM-only
fun Double.toOneDecimalString(): String {
    if (!isFinite()) return toString()
    val tenths = (abs(this) * 10).roundToLong()
    val sign = if (this < 0) "-" else ""
    return "$sign${tenths / 10}.${tenths % 10}"
}

fun Float.toOneDecimalString(): String = toDouble().toOneDecimalString()

fun Double.toTwoDecimalString(): String {
    if (!isFinite()) return toString()
    val hundredths = (abs(this) * 100).roundToLong()
    val sign = if (this < 0) "-" else ""
    return "$sign${hundredths / 100}.${(hundredths % 100).toString().padStart(2, '0')}"
}

fun Float.toTwoDecimalString(): String = toDouble().toTwoDecimalString()
