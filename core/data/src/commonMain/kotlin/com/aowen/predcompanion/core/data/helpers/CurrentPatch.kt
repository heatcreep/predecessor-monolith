package com.aowen.predcompanion.core.data.helpers

import com.aowen.predcompanion.core.model.data.GamePatch
import com.aowen.predcompanion.core.network.GameVersion
import kotlin.time.Instant

/** The released patches, oldest first. */
internal fun List<GameVersion>.patches(now: Instant): List<GamePatch> =
    filter { !it.isRolledBack && it.releaseDate != null && it.releaseDate!! <= now }
        .sortedBy { it.releaseDate }
        .fold(emptyList()) { patches, version ->
            if (version.isHotfix && patches.isNotEmpty()) {
                val patch = patches.last()
                patches.dropLast(1) + patch.copy(versionIds = patch.versionIds + version.id)
            } else {
                patches + GamePatch(version.name.orEmpty(), listOf(version.id))
            }
        }
