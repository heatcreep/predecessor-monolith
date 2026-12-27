package com.aowen.predcompanion.core.data.model

import platform.Foundation.NSLocale
import platform.Foundation.NSNumber
import platform.Foundation.NSNumberFormatter
import platform.Foundation.numberWithDouble

actual fun Float?.toDecimal(pattern: String): String {
    val formatter = NSNumberFormatter()
    formatter.locale = NSLocale(localeIdentifier = "en_US_POSIX")
    formatter.positiveFormat = pattern
    formatter.minimumIntegerDigits = 1u
    return formatter.stringFromNumber(NSNumber.numberWithDouble(this?.toDouble() ?: 0.0)).orEmpty()
}
