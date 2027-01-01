package com.aowen.predcompanion.feature.builds

import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.aowen.predcompanion.core.data.repository.builds.BuildRepository
import com.aowen.predcompanion.core.network.getOrThrow
import com.aowen.predcompanion.core.ui.model.mapper.BuildListItemUiMapper
import com.aowen.predcompanion.core.ui.model.mapper.BuildUiListItem

const val PAGE_SIZE = 10

class BuildsPagingSource(
    private val name: String? = null,
    private val role: String? = null,
    private val order: String? = null,
    private val heroId: String? = null,
    private val skillOrder: Int? = null,
    private val version: VersionFilter = VersionFilter.Latest,
    private val omedaCityBuildRepository: BuildRepository,
    private val buildListItemUiMapper: BuildListItemUiMapper,
) : PagingSource<Int, BuildUiListItem>() {

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, BuildUiListItem> {
        return try {
            val page = params.key ?: 1
            val response = omedaCityBuildRepository.fetchAllBuilds(
                name = name,
                role = role,
                order = order,
                heroId = heroId,
                skillOrder = skillOrder,
                versionIds = when (version) {
                    VersionFilter.Latest -> omedaCityBuildRepository.fetchPatches()
                        .getOrThrow().firstOrNull()?.versionIds
                    VersionFilter.All -> null
                    is VersionFilter.Patch -> version.patch.versionIds
                },
                page = page
            ).getOrThrow()
            val nextKey = if(response.isEmpty()) null else page + 1

            LoadResult.Page(
                data = response.map { buildListItemUiMapper.buildFrom(it) },
                prevKey = if (page == 1) null else page - 1,
                nextKey = nextKey
            )
        } catch (e: Exception) {
            LoadResult.Error(e)
        }
    }


    override fun getRefreshKey(state: PagingState<Int, BuildUiListItem>): Int? =
        state.anchorPosition?.let { anchorPosition ->
            state.closestPageToPosition(anchorPosition)?.prevKey?.plus(1)
                ?: state.closestPageToPosition(anchorPosition)?.nextKey?.minus(1)
        }
}