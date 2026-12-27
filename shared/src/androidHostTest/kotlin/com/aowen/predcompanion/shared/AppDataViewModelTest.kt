package com.aowen.predcompanion.shared

import com.aowen.predcompanion.core.data.repository.eternals.EternalRepository
import com.aowen.predcompanion.core.data.repository.heroes.HeroRepository
import com.aowen.predcompanion.core.model.data.ItemDetails
import com.aowen.predcompanion.core.testing.fakes.repository.FakeItemRepository
import com.aowen.predcompanion.core.testing.util.MainDispatcherRule
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.every
import io.mockk.mockk
import kotlinx.coroutines.flow.MutableStateFlow
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test

class AppDataViewModelTest {

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    // Mocking ItemRepository is ambiguous: allItems and getAllItems() share a JVM name
    private val items = FakeItemRepository()
    private val heroes = mockk<HeroRepository>(relaxUnitFun = true)
    private val eternals = mockk<EternalRepository>(relaxUnitFun = true)

    private fun load(itemCount: Int = 1, heroCount: Int = 1, eternalCount: Int = 1): AppDataState {
        items.itemsToReturn = (1..itemCount).map { ItemDetails(id = "$it") }
        every { heroes.allHeroes } returns MutableStateFlow((1..heroCount).associate { "$it" to mockk() })
        every { eternals.allEternals } returns MutableStateFlow((1..eternalCount).associate { "$it" to mockk() })
        coEvery { eternals.fetchAllEternals() } returns emptyList()
        return AppDataViewModel(items, heroes, eternals).apply { loadAppData() }.appDataState.value
    }

    @Test
    fun `is ready once everything has loaded`() {
        assertEquals(AppDataState.Ready, load())
        assertEquals(1, items.getAllItems().size)
        coVerify { heroes.fetchAllHeroes(); eternals.fetchAllEternals() }
    }

    @Test
    fun `stops at the first thing that fails to load`() {
        assertEquals(AppDataState.Error("Failed to load items"), load(itemCount = 0))
        coVerify(exactly = 0) { heroes.fetchAllHeroes() }
    }

    @Test
    fun `reports a failure to load heroes or eternals`() {
        assertEquals(AppDataState.Error("Failed to load heroes"), load(heroCount = 0))
        assertEquals(AppDataState.Error("Failed to load eternals"), load(eternalCount = 0))
    }
}
