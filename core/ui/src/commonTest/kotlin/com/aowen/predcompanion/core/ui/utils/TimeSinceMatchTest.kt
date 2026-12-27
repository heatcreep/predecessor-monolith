package com.aowen.predcompanion.core.ui.utils

import com.aowen.predcompanion.ui.utils.handleTimeSinceMatch
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.time.Duration.Companion.days
import kotlin.time.Duration.Companion.hours
import kotlin.time.Duration.Companion.minutes
import kotlin.time.Duration.Companion.seconds
import kotlin.time.Instant

class TimeSinceMatchTest {

    private val now = Instant.parse("2026-03-10T12:00:00Z")

    private fun since(elapsed: kotlin.time.Duration) =
        handleTimeSinceMatch((now - elapsed).toString(), now)

    @Test
    fun `describes how long ago a match ended`() {
        assertEquals("Just now", since(3.seconds))
        assertEquals("30 sec ago", since(30.seconds))
        assertEquals("1 min ago", since(90.seconds))
        assertEquals("5 mins ago", since(5.minutes))
        assertEquals("1h ago", since(90.minutes))
        assertEquals("5hrs ago", since(5.hours))
        assertEquals("1 day ago", since(30.hours))
        assertEquals("3 days ago", since(3.days))
    }
}
