package com.aowen.predcompanion.core.ui.resources

import com.aowen.predcompanion.core.resources.Res
import com.aowen.predcompanion.core.resources.core_resources_match_type_aram
import com.aowen.predcompanion.core.resources.core_resources_match_type_daybreak
import com.aowen.predcompanion.core.resources.core_resources_match_type_practice
import com.aowen.predcompanion.core.resources.core_resources_match_type_ranked
import com.aowen.predcompanion.core.resources.core_resources_match_type_unranked
import com.aowen.predcompanion.core.model.data.MatchType
import org.junit.Assert.assertEquals
import org.junit.Test

class MatchTypeStringsTest {

    @Test
    fun `every match type maps to its label`() {
        val expected = mapOf(
            MatchType.RANKED to Res.string.core_resources_match_type_ranked,
            MatchType.UNRANKED to Res.string.core_resources_match_type_unranked,
            MatchType.ARAM to Res.string.core_resources_match_type_aram,
            MatchType.DAYBREAK to Res.string.core_resources_match_type_daybreak,
            MatchType.PRACTICE to Res.string.core_resources_match_type_practice,
        )

        assertEquals(expected, MatchType.entries.associateWith { it.stringRes })
    }
}
