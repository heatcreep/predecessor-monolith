package com.aowen.predcompanion.feature.search.impl

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.aowen.predcompanion.core.data.repository.builds.BuildRepository
import com.aowen.predcompanion.core.data.repository.heroes.HeroRepository
import com.aowen.predcompanion.core.data.repository.items.ItemRepository
import com.aowen.predcompanion.core.data.repository.matches.MatchRepository
import com.aowen.predcompanion.core.data.repository.players.PlayerRepository
import com.aowen.predcompanion.core.data.repository.user.UserRecentSearchRepository
import com.aowen.predcompanion.core.model.data.HeroDetails
import com.aowen.predcompanion.core.model.data.ItemDetails
import com.aowen.predcompanion.core.model.data.MatchDetails
import com.aowen.predcompanion.core.model.data.PlayerInfo
import com.aowen.predcompanion.core.model.data.RecentSearch
import com.aowen.predcompanion.core.network.Resource
import com.aowen.predcompanion.core.ui.model.mapper.BuildListItemUiMapper
import com.aowen.predcompanion.core.ui.model.mapper.BuildUiListItem
import com.aowen.predcompanion.logDebug
import kotlinx.coroutines.async
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

sealed interface AllItemsState {
    data class Success(val items: List<ItemDetails>) : AllItemsState
    data class Error(val errorMessage: String?) : AllItemsState
    data object Empty : AllItemsState
    data object Loading : AllItemsState
}

sealed interface AllHeroesState {
    data class Success(val heroes: List<HeroDetails>) : AllHeroesState
    data class Error(val errorMessage: String?) : AllHeroesState
    data object Empty : AllHeroesState
    data object Loading : AllHeroesState
}

sealed interface PlayersListState {
    data class Success(val players: List<PlayerInfo.PlayerDetails>) : PlayersListState
    data class Error(val errorMessage: String?) : PlayersListState
    data object Empty : PlayersListState
    data object Loading : PlayersListState
}

sealed interface BuildsListState {
    data class Success(val builds: List<BuildUiListItem>) : BuildsListState
    data class Error(val errorMessage: String?) : BuildsListState
    data object Empty : BuildsListState
    data object Loading : BuildsListState
}

sealed interface MatchSearchState {
    data class Success(val match: MatchDetails) : MatchSearchState
    data class Error(val errorMessage: String?) : MatchSearchState
    data object None : MatchSearchState
    data object Loading : MatchSearchState
}

data class SearchScreenUiState(
    val isLoading: Boolean = true,
    val error: String? = null,
    val searchError: String? = null,
    val recentSearchError: String? = null,
    val isLoadingSearch: Boolean = true,
    val isLoadingRecentSearches: Boolean = true,
    val searchFieldValue: String = "",
    val isLoadingItemsAndHeroes: Boolean = true,
    val allItems: AllItemsState = AllItemsState.Loading,
    val filteredItems: List<ItemDetails> = emptyList(),
    val itemsError: String? = null,
    val allHeroes: AllHeroesState = AllHeroesState.Loading,
    val filteredHeroes: List<HeroDetails> = emptyList(),
    val heroesError: String? = null,
    val filteredBuilds: BuildsListState = BuildsListState.Empty,
    val buildsError: String? = null,
    val isLoadingMatchSearch: Boolean = true,
    val foundMatch: MatchSearchState = MatchSearchState.None,
    val matchesError: String? = null,
    val playersList: PlayersListState = PlayersListState.Empty,
    val savedSearches: List<RecentSearch> = emptyList(),
    val recentSearchesList: List<RecentSearchResult> = emptyList(),
)

class SearchScreenViewModel(
    private val omedaCityBuildRepository: BuildRepository,
    private val omedaCityHeroRepository: HeroRepository,
    private val omedaCityItemRepository: ItemRepository,
    private val omedaCityMatchRepository: MatchRepository,
    private val omedaCityPlayerRepository: PlayerRepository,
    private val userRecentSearchesRepository: UserRecentSearchRepository,
    private val buildListItemUiMapper: BuildListItemUiMapper
) : ViewModel() {

    private val _uiState = MutableStateFlow(SearchScreenUiState())
    val uiState: StateFlow<SearchScreenUiState> = combine(
        _uiState,
        omedaCityItemRepository.allItems,
        omedaCityHeroRepository.allHeroes
    ) { state, items, heroes ->
        state.copy(
            allItems = if (items.isEmpty()) AllItemsState.Empty else AllItemsState.Success(items.values.toList()),
            allHeroes = if (heroes.isEmpty()) AllHeroesState.Empty else AllHeroesState.Success(
                heroes.values.toList()
            ),
            // Entries whose hero or item no longer exists are left out
            recentSearchesList = state.savedSearches.mapNotNull { search ->
                search.toResult(items.values, heroes)
            }
        )
    }.stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(5_000),
        initialValue = SearchScreenUiState()
    )

    init {
        initViewModel()
    }

    fun initViewModel() {
        viewModelScope.launch {
            val recentSearchesDeferredResult =
                async { userRecentSearchesRepository.getRecentSearches() }

            val recentSearches = recentSearchesDeferredResult.await()

            _uiState.update {
                it.copy(
                    isLoading = false,
                    isLoadingRecentSearches = false,
                    isLoadingItemsAndHeroes = false,
                    savedSearches = recentSearches,
                )
            }
        }
    }

    fun setSearchValue(text: String) {
        _uiState.update {
            it.copy(
                searchFieldValue = text
            )
        }
    }

    fun handleClearSearch() {
        _uiState.update {
            it.copy(
                searchFieldValue = "",
                playersList = PlayersListState.Empty,
                searchError = null
            )
        }
    }

    fun handleClearSingleRecentSearch(search: RecentSearch) {
        updateRecentSearches { removeRecentSearch(search) }
    }

    fun handleClearAllRecentSearches() {
        _uiState.update { it.copy(isLoadingSearch = true) }
        viewModelScope.launch {
            try {
                val removeAllResult =
                    async { userRecentSearchesRepository.removeAllRecentSearches() }
                removeAllResult.await()
                _uiState.update {
                    it.copy(
                        savedSearches = emptyList()
                    )
                }
            } catch (e: Exception) {
                logDebug(e.toString())
            }
            _uiState.update { it.copy(isLoadingSearch = false) }
        }
    }

    fun handleAddToRecentSearch(playerDetails: PlayerInfo.PlayerDetails) {
        addRecentSearch(RecentSearch.Player(playerDetails))
    }

    fun handleAddHeroToRecentSearch(heroId: String) {
        addRecentSearch(RecentSearch.Hero(heroId))
    }

    fun handleAddItemToRecentSearch(itemName: String) {
        addRecentSearch(RecentSearch.Item(itemName))
    }

    fun handleAddBuildToRecentSearch(buildId: String) {
        // A build opened from the recent list isn't in the results, but is already saved
        val found = (_uiState.value.filteredBuilds as? BuildsListState.Success)
            ?.builds?.firstOrNull { it.buildId == buildId }
        val search = found?.toRecentSearch()
            ?: _uiState.value.savedSearches.filterIsInstance<RecentSearch.Build>()
                .firstOrNull { it.buildId == buildId }
            ?: return
        addRecentSearch(search)
    }

    private fun addRecentSearch(search: RecentSearch) {
        updateRecentSearches { addRecentSearch(search) }
    }

    private fun updateRecentSearches(change: suspend UserRecentSearchRepository.() -> Unit) {
        viewModelScope.launch {
            try {
                userRecentSearchesRepository.change()
                val saved = userRecentSearchesRepository.getRecentSearches()
                _uiState.update { it.copy(savedSearches = saved) }
            } catch (e: Exception) {
                logDebug(e.toString())
            }
        }
    }

    fun handleSubmitSearch() {
        _uiState.update { it.copy(isLoadingSearch = true, isLoadingMatchSearch = true) }
        val itemsState = (uiState.value.allItems as AllItemsState.Success)
        val heroesState = (uiState.value.allHeroes as AllHeroesState.Success)
        val fieldValue = uiState.value.searchFieldValue.trim()
        val itemsList = itemsState.items.filter { item ->
            item.displayName.contains(fieldValue, ignoreCase = true)
        }
        val heroesList = heroesState.heroes.filter { hero ->
            hero.displayName.contains(fieldValue, ignoreCase = true)
        }
        _uiState.update {
            it.copy(
                filteredHeroes = heroesList,
                filteredItems = itemsList,
                isLoadingItemsAndHeroes = false
            )
        }
        viewModelScope.launch {
            _uiState.update {
                it.copy(
                    playersList = PlayersListState.Loading,
                    filteredBuilds = BuildsListState.Loading,
                    foundMatch = MatchSearchState.Loading
                )
            }
            val playersListDeferredResult =
                async { omedaCityPlayerRepository.fetchPlayersByName(fieldValue) }
            val buildsListDeferredResult = async {
                omedaCityBuildRepository.fetchAllBuilds(
                    name = fieldValue
                )
            }
            val matchesListDeferredResult =
                async { omedaCityMatchRepository.fetchMatchById(fieldValue) }

            val playersResource = playersListDeferredResult.await()
            val buildsResource = buildsListDeferredResult.await()
            val matchesResource = matchesListDeferredResult.await()


            // Handle Players State
            val playersState = when (playersResource) {
                is Resource.Success -> {
                    if (playersResource.data.isEmpty()) {
                        PlayersListState.Empty
                    } else {
                        val filteredPlayersList = playersResource.data.filter {
                            !it.isCheater && !it.isMmrDisabled
                        }
                        PlayersListState.Success(filteredPlayersList)
                    }
                }

                is Resource.NetworkError -> {
                    PlayersListState.Error(playersResource.errorMessage)
                }

                is Resource.GenericError -> {
                    PlayersListState.Error(playersResource.errorMessage)
                }
            }

            // Handle Builds State
            val buildsListState = when (buildsResource) {
                is Resource.Success -> {
                    if (buildsResource.data.isEmpty()) {
                        BuildsListState.Empty
                    } else {
                        BuildsListState.Success(buildsResource.data.map {
                            buildListItemUiMapper.buildFrom(
                                it
                            )
                        })
                    }
                }

                is Resource.NetworkError -> {
                    BuildsListState.Error(buildsResource.errorMessage)
                }

                is Resource.GenericError -> {
                    BuildsListState.Error(buildsResource.errorMessage)
                }
            }

            // Handle Matches State
            val foundMatchState = when (matchesResource) {
                is Resource.Success -> {
                    val matchData = matchesResource.data
                    if (matchData == null) {
                        MatchSearchState.None
                    } else {
                        MatchSearchState.Success(matchData)
                    }
                }

                is Resource.NetworkError -> {
                    MatchSearchState.Error(matchesResource.errorMessage)
                }

                is Resource.GenericError -> {
                    MatchSearchState.Error(matchesResource.errorMessage)
                }
            }
            _uiState.update {
                it.copy(
                    isLoadingSearch = false,
                    isLoadingMatchSearch = false,
                    matchesError = null,
                    playersList = playersState,
                    foundMatch = foundMatchState,
                    filteredBuilds = buildsListState
                )
            }
        }
    }
}

private fun RecentSearch.toResult(
    items: Collection<ItemDetails>,
    heroes: Map<String, HeroDetails>
): RecentSearchResult? = when (this) {
    is RecentSearch.Player -> RecentSearchResult.Player(this)
    is RecentSearch.Hero -> heroes[heroId]?.let { RecentSearchResult.Hero(this, it) }
    is RecentSearch.Item -> items.firstOrNull { it.name == itemName }
        ?.let { RecentSearchResult.Item(this, it) }

    is RecentSearch.Build -> RecentSearchResult.Build(this, toBuildUiListItem())
}

private fun BuildUiListItem.toRecentSearch() = RecentSearch.Build(
    buildId = buildId,
    title = title,
    author = author,
    heroId = heroId,
    heroImageUrl = heroImageUrl,
    role = role,
    version = version,
    fiveStarScore = fiveStarScore,
    crestImage = crest.imageSrc,
    itemImages = buildItems.map { it.imageSrc },
)

private fun RecentSearch.Build.toBuildUiListItem() = BuildUiListItem(
    buildId = buildId,
    title = title,
    author = author,
    heroId = heroId,
    heroImageUrl = heroImageUrl,
    role = role,
    version = version,
    fiveStarScore = fiveStarScore,
    crest = ItemDetails(imageSrc = crestImage),
    buildItems = itemImages.map { ItemDetails(imageSrc = it) },
)
