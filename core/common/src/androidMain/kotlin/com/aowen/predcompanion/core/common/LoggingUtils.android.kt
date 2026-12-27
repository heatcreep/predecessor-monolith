package com.aowen.predcompanion

import android.util.Log

actual fun logDebug(message: String, tag: String?) {
    Log.d(tag, message)
}
