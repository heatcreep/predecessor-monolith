package com.aowen.predcompanion.shared

import androidx.navigation3.runtime.NavKey
import com.aowen.predcompanion.feature.builds.BuildsScreenViewModel
import com.aowen.predcompanion.feature.builds.api.navigation.BuildDetailsNavKey
import com.aowen.predcompanion.feature.builds.api.navigation.BuildsListNavKey
import com.aowen.predcompanion.feature.builds.builddetails.BuildDetailsScreenViewModel
import com.aowen.predcompanion.feature.collections.api.navigation.CollectionsNavKey
import com.aowen.predcompanion.feature.collections.api.navigation.HeroDetailsNavKey
import com.aowen.predcompanion.feature.collections.impl.CollectionsScreenViewModel
import com.aowen.predcompanion.feature.collections.impl.eternals.EternalDetailsViewModel
import com.aowen.predcompanion.feature.collections.impl.herodetails.HeroDetailsViewModel
import com.aowen.predcompanion.feature.collections.impl.itemdetails.ItemDetailsViewModel
import com.aowen.predcompanion.feature.home.api.navigation.HeroWinPickRateNavKey
import com.aowen.predcompanion.feature.home.api.navigation.HomeNavKey
import com.aowen.predcompanion.feature.home.impl.HomeScreenViewModel
import com.aowen.predcompanion.feature.home.impl.matches.matchdetails.MatchDetailsViewModel
import com.aowen.predcompanion.feature.home.impl.playerdetails.PlayerDetailsViewModel
import com.aowen.predcompanion.feature.profile.api.navigation.ProfileNavKey
import com.aowen.predcompanion.feature.profile.impl.ProfileViewModel
import com.aowen.predcompanion.feature.search.api.navigation.SearchNavKey
import com.aowen.predcompanion.feature.search.impl.SearchScreenViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.setMain
import kotlinx.serialization.PolymorphicSerializer
import kotlinx.serialization.json.Json
import org.koin.core.parameter.parametersOf
import org.koin.dsl.koinApplication
import kotlin.test.AfterTest
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull

@OptIn(ExperimentalCoroutinesApi::class)
class IosAppGraphTest {

    // View models start loading when created; a paused dispatcher keeps them off the network
    @BeforeTest
    fun setUp() = Dispatchers.setMain(StandardTestDispatcher())

    @AfterTest
    fun tearDown() = Dispatchers.resetMain()

    @Test
    fun `every view model on iOS can be created`() {
        val koin = koinApplication { modules(sharedModule, iosAppModule) }.koin

        assertNotNull(koin.get<AppDataViewModel>())
        assertNotNull(koin.get<SignInViewModel>())
        assertNotNull(koin.get<HomeScreenViewModel>())
        assertNotNull(koin.get<MatchDetailsViewModel> { parametersOf("1") })
        assertNotNull(koin.get<PlayerDetailsViewModel> { parametersOf("1") })
        assertNotNull(koin.get<CollectionsScreenViewModel>())
        assertNotNull(koin.get<SearchScreenViewModel>())
        assertNotNull(koin.get<ProfileViewModel>())
        assertNotNull(koin.get<BuildsScreenViewModel>())
        assertNotNull(koin.get<BuildDetailsScreenViewModel> { parametersOf("1") })
        assertNotNull(koin.get<HeroDetailsViewModel> { parametersOf("1") })
        assertNotNull(koin.get<ItemDetailsViewModel> { parametersOf("item") })
        assertNotNull(koin.get<EternalDetailsViewModel> { parametersOf("1") })
    }

    @Test
    fun `every key reachable from the iOS screens can be saved`() {
        val json = Json { serializersModule = sharedNavKeys }
        val serializer = PolymorphicSerializer(NavKey::class)

        listOf(HomeNavKey, HeroWinPickRateNavKey("win"), CollectionsNavKey, BuildsListNavKey, BuildDetailsNavKey("1"), HeroDetailsNavKey("1"), SearchNavKey, ProfileNavKey)
            .forEach { key ->
                assertEquals(key, json.decodeFromString(serializer, json.encodeToString(serializer, key)))
            }
    }
}
