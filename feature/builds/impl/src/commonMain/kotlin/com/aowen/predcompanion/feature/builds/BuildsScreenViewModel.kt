package com.aowen.predcompanion.feature.builds

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.Pager
import androidx.paging.PagingConfig
import com.aowen.predcompanion.core.data.model.HeroUiModel
import com.aowen.predcompanion.core.data.repository.builds.BuildRepository
import com.aowen.predcompanion.core.data.repository.heroes.HeroRepository
import com.aowen.predcompanion.core.model.data.GamePatch
import com.aowen.predcompanion.core.model.data.HeroRole
import com.aowen.predcompanion.core.network.Resource
import com.aowen.predcompanion.core.ui.model.mapper.BuildListItemUiMapper
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update

data class HeroDropDownUiModel(
    val id: Long,
    val name: String,
    val imageSrc: String? = null
)

data class BuildsUiState(
    val allHeroes: List<HeroUiModel> = emptyList(),
    val searchFieldValue: String = "",
    val selectedHeroFilter: HeroDropDownUiModel? = null,
    val selectedRoleFilter: HeroRole? = null,
    val selectedSortOrder: String = "Popular",
    val hasSkillOrderSelected: Boolean = false,
    val patches: List<GamePatch> = emptyList(),
    val selectedVersion: VersionFilter = VersionFilter.Latest,
    val error: String? = null
)

class BuildsScreenViewModel(
    private val omedaCityBuildRepository: BuildRepository,
    private val omedaCityHeroRepository: HeroRepository,
    private val buildListItemUiMapper: BuildListItemUiMapper
) : ViewModel() {

    private val _uiState: MutableStateFlow<BuildsUiState> = MutableStateFlow(BuildsUiState())
    val uiState: StateFlow<BuildsUiState> = combine(
        _uiState,
        omedaCityHeroRepository.allHeroes,
        flow {
            // The list is empty until the versions arrive, so nothing waits for them
            emit(emptyList())
            (omedaCityBuildRepository.fetchPatches() as? Resource.Success)
                ?.let { emit(it.data) }
        }
    ) { state, heroes, patches ->
        state.copy(
            patches = patches,
            allHeroes = heroes.values.map {
                HeroUiModel(
                    heroId = it.id.toLong(),
                    name = it.displayName,
                    imageSrc = it.imageUrl
                )
            })
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = BuildsUiState()
    )

    lateinit var buildsPagingSource: BuildsPagingSource

    val buildsPager = Pager(
        config = PagingConfig(pageSize = PAGE_SIZE)
    ) {
        // uiState lags behind _uiState, so read the filters from the source
        val filters = _uiState.value
        BuildsPagingSource(
            name = filters.searchFieldValue
                .replace(" ", "+")
                .trim(),
            role = filters.selectedRoleFilter?.name?.lowercase(),
            order = filters.selectedSortOrder.lowercase(),
            heroId = filters.selectedHeroFilter?.id?.toString(),
            skillOrder = if (filters.hasSkillOrderSelected) 1 else null,
            version = filters.selectedVersion,
            omedaCityBuildRepository = omedaCityBuildRepository,
            buildListItemUiMapper = buildListItemUiMapper

        ).also {
            buildsPagingSource = it
        }
    }.flow

    fun updateSearchField(searchFieldValue: String) {
        _uiState.update {
            it.copy(searchFieldValue = searchFieldValue)
        }
        buildsPagingSource.invalidate()
    }

    fun updateSelectedRole(role: HeroRole) {
        _uiState.update {
            it.copy(selectedRoleFilter = role)
        }
        buildsPagingSource.invalidate()
    }

    fun clearSelectedRole() {
        _uiState.update {
            it.copy(selectedRoleFilter = null)
        }
        buildsPagingSource.invalidate()
    }

    fun updateSelectedHero(heroValue: String) {
        _uiState.update { buildsUiState ->
            buildsUiState.copy(selectedHeroFilter = omedaCityHeroRepository.getHeroByName(heroValue)?.let {
                HeroDropDownUiModel(id = it.id.toLong(), name = it.displayName, imageSrc = it.imageUrl)
            })
        }
        buildsPagingSource.invalidate()
    }

    fun clearSelectedHero() {
        _uiState.update {
            it.copy(selectedHeroFilter = null)
        }
        buildsPagingSource.invalidate()
    }

    fun updateSelectedSortOrder(sortOrder: String) {
        _uiState.update {
            it.copy(selectedSortOrder = sortOrder)
        }
        buildsPagingSource.invalidate()
    }

    fun clearSelectedSortOrder() {
        _uiState.update {
            it.copy(selectedSortOrder = "Popular")
        }
        buildsPagingSource.invalidate()
    }

    fun updateHasSkillOrder(hasSkillOrderSelected: Boolean) {
        _uiState.update {
            it.copy(hasSkillOrderSelected = hasSkillOrderSelected)
        }
        buildsPagingSource.invalidate()
    }

    fun updateSelectedVersion(version: VersionFilter) {
        _uiState.update {
            it.copy(selectedVersion = version)
        }
        // The screen may not have asked for any builds yet
        if (::buildsPagingSource.isInitialized) buildsPagingSource.invalidate()
    }
}