package com.aowen.predcompanion.core.resources

import kotlinx.coroutines.test.runTest
import org.jetbrains.compose.resources.ExperimentalResourceApi
import org.jetbrains.compose.resources.getString
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

/** The expected text is what Android renders from the original resources. */
class SharedResourcesTest {

    @Test
    fun `strings read the same as they did on Android`() = runTest {
        assertEquals("Friends & Enemies", getString(Res.string.core_resources_player_profile_tab_friends_enemies))
        assertEquals(
            "It looks like you haven't claimed any players yet! To claim a player:",
            getString(Res.string.core_resources_player_profile_claim_player),
        )
        assertEquals(
            "Tap the 'Claim' button below the player card",
            getString(Res.string.core_resources_player_profile_claim_instructions_claim_player),
        )
        assertEquals("Visit ", getString(Res.string.core_resources_player_profile_claim_instructions_visit_predgg))
    }

    @Test
    fun `format arguments are substituted`() = runTest {
        assertEquals("2.5 KDA", getString(Res.string.core_resources_match_kda, "2.5"))
        assertEquals("120 CS", getString(Res.string.core_resources_match_minions_killed, 120))
    }

    @OptIn(ExperimentalResourceApi::class)
    @Test
    fun `every drawable is bundled and vectors need no Android resources`() = runTest {
        assertTrue(Res.allDrawableResources.size > 390)
        listOf("discord_mark_white", "add_24", "refresh_24").forEach { name ->
            val xml = Res.readBytes("drawable/$name.xml").decodeToString()
            assertTrue("@android" !in xml, "$name refers to an Android resource")
        }
    }
}
