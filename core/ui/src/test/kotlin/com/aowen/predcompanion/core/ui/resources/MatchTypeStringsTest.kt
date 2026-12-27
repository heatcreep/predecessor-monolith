package com.aowen.predcompanion.core.ui.resources

import com.aowen.predcompanion.core.model.data.MatchType
import com.aowen.predcompanion.core.resources.R
import org.junit.Assert.assertEquals
import org.junit.Test

class MatchTypeStringsTest {

    @Test
    fun `every match type maps to its label`() {
        val expected = mapOf(
            MatchType.RANKED to R.string.core_resources_match_type_ranked,
            MatchType.UNRANKED to R.string.core_resources_match_type_unranked,
            MatchType.ARAM to R.string.core_resources_match_type_aram,
            MatchType.DAYBREAK to R.string.core_resources_match_type_daybreak,
            MatchType.PRACTICE to R.string.core_resources_match_type_practice,
        )

        assertEquals(expected, MatchType.entries.associateWith { it.stringRes })
    }
}
