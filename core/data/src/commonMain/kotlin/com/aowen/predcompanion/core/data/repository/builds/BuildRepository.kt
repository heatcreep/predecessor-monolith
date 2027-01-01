package com.aowen.predcompanion.core.data.repository.builds

import com.aowen.predcompanion.core.model.data.GamePatch
import com.aowen.predcompanion.core.model.data.HeroBuild
import com.aowen.predcompanion.core.network.Resource

interface BuildRepository {

    suspend fun fetchAllBuilds(
        name: String? = null,
        role: String? = null,
        order: String? = null,
        heroId: String? = null,
        skillOrder: Int? = null,
        versionIds: List<String>? = null,
        page: Int? = 1,
        limit: Int? = null,

        ): Resource<List<HeroBuild>>

    /** The released patches, newest first. */
    suspend fun fetchPatches(): Resource<List<GamePatch>>

    suspend fun fetchBuildById(
        buildId: String
    ): Resource<HeroBuild>
}