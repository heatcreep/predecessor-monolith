package com.aowen.predcompanion.core.network

import kotlin.time.Instant

enum class BuildSort { Score, Newest }

/** What to ask the API for when listing builds. A null filter is not applied. */
data class BuildsRequest(
    val heroId: String?,
    val searchKey: String?,
    val role: String?,
    val hasSkillOrder: Boolean?,
    val versionIds: List<String>?,
    val sort: BuildSort,
    val scoredSince: Instant?,
    val limit: Int,
    val offset: Int,
)

data class GameVersion(
    val id: String,
    val releaseDate: Instant?,
    val isHotfix: Boolean,
    val isRolledBack: Boolean,
    val name: String? = null,
)
