package com.aowen.predcompanion.core.testing.fakes.repository

import com.aowen.predcompanion.core.data.repository.builds.BuildRepository
import com.aowen.predcompanion.core.model.data.GamePatch
import com.aowen.predcompanion.core.model.data.HeroBuild
import com.aowen.predcompanion.core.network.Resource

class FakeBuildRepository : BuildRepository {

    var buildsToReturn: Resource<List<HeroBuild>> = Resource.Success(emptyList())
    var buildByIdToReturn: Resource<HeroBuild> = Resource.GenericError("Not configured")

    var requestedRole: String? = null
    var requestedVersionIds: List<String>? = null
    var patchesToReturn: Resource<List<GamePatch>> = Resource.Success(emptyList())

    override suspend fun fetchAllBuilds(
        name: String?,
        role: String?,
        order: String?,
        heroId: String?,
        skillOrder: Int?,
        versionIds: List<String>?,
        page: Int?,
        limit: Int?,
    ): Resource<List<HeroBuild>> {
        requestedRole = role
        requestedVersionIds = versionIds
        return buildsToReturn
    }

    override suspend fun fetchPatches(): Resource<List<GamePatch>> = patchesToReturn

    override suspend fun fetchBuildById(buildId: String): Resource<HeroBuild> = buildByIdToReturn
}
