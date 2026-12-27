package com.aowen.predcompanion.core.data.model

import com.aowen.predcompanion.core.model.data.MatchType
import com.aowen.predcompanion.core.network.apollo.type.GameMode
import org.junit.Assert.assertEquals
import org.junit.Test

class MatchTypeMappingTest {

    @Test
    fun `game modes map to match types`() {
        assertEquals(MatchType.RANKED, GameMode.RANKED.asMatchType())
        assertEquals(MatchType.ARAM, GameMode.ARAM.asMatchType())
        assertEquals(MatchType.DAYBREAK, GameMode.DAYBREAK.asMatchType())
        assertEquals(MatchType.PRACTICE, GameMode.PRACTICE.asMatchType())
    }

    @Test
    fun `other game modes are unranked`() {
        assertEquals(MatchType.UNRANKED, GameMode.STANDARD.asMatchType())
        assertEquals(MatchType.UNRANKED, GameMode.NONE.asMatchType())
    }
}
