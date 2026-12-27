package com.aowen.predcompanion

actual fun logDebug(message: String, tag: String?) {
    println("${tag.orEmpty()}$message")
}
