package com.aowen.predcompanion.core.data.helpers

import com.aowen.predcompanion.core.network.GameVersion
import com.aowen.predcompanion.core.model.data.GamePatch
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull
import kotlin.time.Instant

class CurrentPatchTest {

    private val now = Instant.parse("2026-12-31T00:00:00Z")

    private fun version(id: String, name: String, released: String, hotfix: Boolean = false) =
        GameVersion(id, Instant.parse("${released}T00:00:00Z"), hotfix, isRolledBack = false, name = name)

    private val versions = listOf(
        version("1", "1.18", "2026-11-03"),
        version("2", "1.18.2", "2026-11-24"),
        version("3", "1.19", "2026-12-15"),
        version("4", "1.19.1", "2026-12-17", hotfix = true),
        version("5", "1.20", "2027-02-01"),
    )

    @Test
    fun `the previous patch is the one before the current patch and its hotfixes`() {
        assertEquals(GamePatch("1.19", listOf("3", "4")), versions.patches(now).last())
        assertEquals(GamePatch("1.18.2", listOf("2")), versions.patches(now).let { it[it.lastIndex - 1] })
    }

    @Test
    fun `with no versions there is no current patch`() {
        assertNull(emptyList<GameVersion>().patches(now).lastOrNull())
    }
}
