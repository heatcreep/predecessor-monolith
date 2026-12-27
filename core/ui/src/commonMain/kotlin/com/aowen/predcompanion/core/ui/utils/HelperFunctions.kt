package com.aowen.predcompanion.ui.utils

import kotlin.time.Clock
import kotlin.time.Instant

fun handleTimeSinceMatch(endTime: String): String =
    handleTimeSinceMatch(endTime, Clock.System.now())

internal fun handleTimeSinceMatch(endTime: String, now: Instant): String {

    val duration = now - Instant.parse(endTime)

    return when {
        duration.inWholeDays > 1 -> "${duration.inWholeDays} days ago"
        duration.inWholeDays == 1L -> "1 day ago"
        duration.inWholeHours >= 2 -> "${duration.inWholeHours}hrs ago"
        duration.inWholeHours == 1L -> "1h ago"
        duration.inWholeMinutes >= 2 -> "${duration.inWholeMinutes} mins ago"
        duration.inWholeMinutes == 1L -> "1 min ago"
        duration.inWholeSeconds in 5..59 -> "${duration.inWholeSeconds} sec ago"
        else -> "Just now"
    }
}
