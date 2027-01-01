package com.aowen.predcompanion.core.data.helpers

import com.aowen.predcompanion.core.network.GameVersion
import kotlin.time.Instant

/** A released version that is not a hotfix, with the hotfixes since. */
internal data class Patch(val name: String, val versionIds: List<String>)

/** The released patches, oldest first. */
internal fun List<GameVersion>.patches(now: Instant): List<Patch> =
    filter { !it.isRolledBack && it.releaseDate != null && it.releaseDate!! <= now }
        .sortedBy { it.releaseDate }
        .fold(emptyList()) { patches, version ->
            if (version.isHotfix && patches.isNotEmpty()) {
                val patch = patches.last()
                patches.dropLast(1) + patch.copy(versionIds = patch.versionIds + version.id)
            } else {
                patches + Patch(version.name.orEmpty(), listOf(version.id))
            }
        }

internal fun List<GameVersion>.currentPatchIds(now: Instant): List<String> =
    patches(now).lastOrNull()?.versionIds.orEmpty()
