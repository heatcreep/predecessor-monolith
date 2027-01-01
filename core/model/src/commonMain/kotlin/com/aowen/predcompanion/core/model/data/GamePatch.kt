package com.aowen.predcompanion.core.model.data

/** A released version that is not a hotfix, with the hotfixes since. */
data class GamePatch(val name: String, val versionIds: List<String>)
