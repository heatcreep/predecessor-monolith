package com.aowen.predcompanion

const val LOG_TAG = "MONOLITH_DEBUG: "

expect fun logDebug(message: String, tag: String? = LOG_TAG)
