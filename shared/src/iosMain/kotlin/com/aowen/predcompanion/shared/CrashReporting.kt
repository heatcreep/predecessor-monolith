package com.aowen.predcompanion.shared

import co.touchlab.crashkios.crashlytics.enableCrashlytics
import co.touchlab.crashkios.crashlytics.setCrashlyticsUnhandledExceptionHook

/**
 * Reports an uncaught Kotlin exception with its own message and stack trace. Without this,
 * Crashlytics sees only where the app gave up. Call it after Firebase is configured.
 */
@Suppress("unused") // Called from Swift
fun startCrashReporting() {
    enableCrashlytics()
    setCrashlyticsUnhandledExceptionHook()
}
