package com.aowen.predcompanion.feature.builds

import androidx.paging.PagingSource
import app.cash.turbine.test
import com.aowen.predcompanion.core.model.data.GamePatch
import com.aowen.predcompanion.core.model.data.HeroDetails
import com.aowen.predcompanion.core.model.data.HeroRole
import com.aowen.predcompanion.core.network.Resource
import com.aowen.predcompanion.core.testing.fakes.repository.FakeBuildRepository
import com.aowen.predcompanion.core.testing.fakes.repository.FakeHeroRepository
import com.aowen.predcompanion.core.testing.util.MainDispatcherRule
import com.aowen.predcompanion.core.ui.model.mapper.BuildListItemUiMapper
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test

class BuildsScreenViewModelTest {

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    private val fakeBuildRepository = FakeBuildRepository()
    private val fakeHeroRepository = FakeHeroRepository()
    private val mockBuildListItemUiMapper = mockk<BuildListItemUiMapper>(relaxed = true)

    private fun createViewModel() = BuildsScreenViewModel(
        omedaCityBuildRepository = fakeBuildRepository,
        omedaCityHeroRepository = fakeHeroRepository,
        buildListItemUiMapper = mockBuildListItemUiMapper,
    )

    @Test
    fun `a chosen filter is used even before the screen observes the state`() = runTest {
        val viewModel = createViewModel()
        viewModel.buildsPager.test {
            awaitItem()
            viewModel.updateSelectedRole(HeroRole.Jungle)
            cancelAndIgnoreRemainingEvents()
        }

        viewModel.buildsPager.test {
            awaitItem()
            cancelAndIgnoreRemainingEvents()
        }
        viewModel.buildsPagingSource.load(PagingSource.LoadParams.Refresh(null, 10, false))

        assertEquals("jungle", fakeBuildRepository.requestedRole)
    }

    @Test
    fun `initial state has default values`() = runTest {
        val viewModel = createViewModel()

        viewModel.uiState.test {
            val state = awaitItem()
            assertEquals("", state.searchFieldValue)
            assertNull(state.selectedHeroFilter)
            assertNull(state.selectedRoleFilter)
            assertEquals("Popular", state.selectedSortOrder)
            assertFalse(state.hasSkillOrderSelected)
            assertEquals(VersionFilter.Latest, state.selectedVersion)
            assertNull(state.error)
        }
    }

    @Test
    fun `heroes from repository are reflected in uiState`() = runTest {
        val heroes = listOf(
            HeroDetails(id = "1", displayName = "Dekker", imageUrl = "dekker.png"),
            HeroDetails(id = "2", displayName = "Grux", imageUrl = "grux.png"),
        )
        fakeHeroRepository.emitHeroes(heroes)

        val viewModel = createViewModel()

        viewModel.uiState.test {
            val state = awaitItem()
            assertEquals(2, state.allHeroes.size)
            assertEquals("Dekker", state.allHeroes[0].name)
            assertEquals("Grux", state.allHeroes[1].name)
        }
    }

    @Test
    fun `updateSelectedRole updates role filter`() = runTest {
        val viewModel = createViewModel()
        // Collect the pager to initialize buildsPagingSource
        viewModel.buildsPager.test {
            awaitItem()
            cancelAndIgnoreRemainingEvents()
        }

        viewModel.uiState.test {
            awaitItem()

            viewModel.updateSelectedRole(HeroRole.Carry)

            val state = awaitItem()
            assertEquals(HeroRole.Carry, state.selectedRoleFilter)
        }
    }

    @Test
    fun `clearSelectedRole clears role filter`() = runTest {
        val viewModel = createViewModel()
        viewModel.buildsPager.test {
            awaitItem()
            cancelAndIgnoreRemainingEvents()
        }

        viewModel.uiState.test {
            awaitItem()

            viewModel.updateSelectedRole(HeroRole.Support)
            awaitItem()

            viewModel.clearSelectedRole()

            val state = awaitItem()
            assertNull(state.selectedRoleFilter)
        }
    }

    @Test
    fun `updateSelectedHero sets hero filter`() = runTest {
        val heroes = listOf(
            HeroDetails(id = "1", displayName = "Dekker", imageUrl = "dekker.png"),
        )
        fakeHeroRepository.emitHeroes(heroes)

        val viewModel = createViewModel()
        viewModel.buildsPager.test {
            awaitItem()
            cancelAndIgnoreRemainingEvents()
        }

        viewModel.uiState.test {
            awaitItem()

            viewModel.updateSelectedHero("Dekker")

            val state = awaitItem()
            assertEquals("Dekker", state.selectedHeroFilter?.name)
            assertEquals(1L, state.selectedHeroFilter?.id)
        }
    }

    @Test
    fun `clearSelectedHero clears hero filter`() = runTest {
        val heroes = listOf(
            HeroDetails(id = "1", displayName = "Dekker", imageUrl = "dekker.png"),
        )
        fakeHeroRepository.emitHeroes(heroes)

        val viewModel = createViewModel()
        viewModel.buildsPager.test {
            awaitItem()
            cancelAndIgnoreRemainingEvents()
        }

        viewModel.uiState.test {
            awaitItem()

            viewModel.updateSelectedHero("Dekker")
            awaitItem()

            viewModel.clearSelectedHero()

            val state = awaitItem()
            assertNull(state.selectedHeroFilter)
        }
    }

    @Test
    fun `updateSelectedSortOrder changes sort order`() = runTest {
        val viewModel = createViewModel()
        viewModel.buildsPager.test {
            awaitItem()
            cancelAndIgnoreRemainingEvents()
        }

        viewModel.uiState.test {
            awaitItem()

            viewModel.updateSelectedSortOrder("New")

            val state = awaitItem()
            assertEquals("New", state.selectedSortOrder)
        }
    }

    @Test
    fun `clearSelectedSortOrder resets to Popular`() = runTest {
        val viewModel = createViewModel()
        viewModel.buildsPager.test {
            awaitItem()
            cancelAndIgnoreRemainingEvents()
        }

        viewModel.uiState.test {
            awaitItem()

            viewModel.updateSelectedSortOrder("New")
            awaitItem()

            viewModel.clearSelectedSortOrder()

            val state = awaitItem()
            assertEquals("Popular", state.selectedSortOrder)
        }
    }

    @Test
    fun `updateHasSkillOrder toggles skill order`() = runTest {
        val viewModel = createViewModel()
        viewModel.buildsPager.test {
            awaitItem()
            cancelAndIgnoreRemainingEvents()
        }

        viewModel.uiState.test {
            val initial = awaitItem()
            assertFalse(initial.hasSkillOrderSelected)

            viewModel.updateHasSkillOrder(true)

            val state = awaitItem()
            assertTrue(state.hasSkillOrderSelected)
        }
    }

    private val patches = listOf(
        GamePatch("1.19", listOf("174", "175")),
        GamePatch("1.18", listOf("170")),
    )

    private suspend fun requestedVersions(choose: BuildsScreenViewModel.() -> Unit = {}): List<String>? {
        fakeBuildRepository.patchesToReturn = Resource.Success(patches)
        val viewModel = createViewModel()
        viewModel.choose()
        viewModel.buildsPager.test {
            awaitItem()
            cancelAndIgnoreRemainingEvents()
        }
        viewModel.buildsPagingSource.load(PagingSource.LoadParams.Refresh(null, 10, false))
        return fakeBuildRepository.requestedVersionIds
    }

    @Test
    fun `builds are from the latest patch by default`() = runTest {
        assertEquals(listOf("174", "175"), requestedVersions())
    }

    @Test
    fun `an older patch can be chosen`() = runTest {
        // The pager does not exist yet, so the choice is made on the state alone
        assertEquals(
            listOf("170"),
            requestedVersions { updateSelectedVersion(VersionFilter.Patch(patches[1])) }
        )
    }

    @Test
    fun `all versions does not filter`() = runTest {
        assertNull(requestedVersions { updateSelectedVersion(VersionFilter.All) })
    }

    @Test
    fun `the patches to choose from are in the state`() = runTest {
        fakeBuildRepository.patchesToReturn = Resource.Success(patches)
        val viewModel = createViewModel()

        viewModel.uiState.test {
            var state = awaitItem()
            while (state.patches.isEmpty()) state = awaitItem()
            assertEquals(patches, state.patches)
            assertEquals(VersionFilter.Latest, state.selectedVersion)
        }
    }

    @Test
    fun `updateSearchField updates search value`() = runTest {
        val viewModel = createViewModel()
        viewModel.buildsPager.test {
            awaitItem()
            cancelAndIgnoreRemainingEvents()
        }

        viewModel.uiState.test {
            awaitItem()

            viewModel.updateSearchField("carry build")

            val state = awaitItem()
            assertEquals("carry build", state.searchFieldValue)
        }
    }
}
