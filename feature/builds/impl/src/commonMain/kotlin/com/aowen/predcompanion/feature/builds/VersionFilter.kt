package com.aowen.predcompanion.feature.builds

import com.aowen.predcompanion.core.model.data.GamePatch

/** Which game versions builds may be for. */
sealed interface VersionFilter {
    /** The newest patch, whichever it turns out to be. */
    data object Latest : VersionFilter
    data object All : VersionFilter
    data class Patch(val patch: GamePatch) : VersionFilter
}
