package com.aowen.predcompanion.ui

import androidx.navigation3.runtime.NavKey
import com.aowen.predcompanion.feature.auth.api.navigation.AuthNavKey
import com.aowen.predcompanion.feature.builds.api.navigation.BuildDetailsNavKey
import com.aowen.predcompanion.feature.builds.api.navigation.BuildsListNavKey
import com.aowen.predcompanion.feature.collections.api.navigation.CollectionsNavKey
import com.aowen.predcompanion.feature.collections.api.navigation.EternalDetailsNavKey
import com.aowen.predcompanion.feature.collections.api.navigation.HeroDetailsNavKey
import com.aowen.predcompanion.feature.collections.api.navigation.ItemDetailsNavKey
import com.aowen.predcompanion.feature.home.api.navigation.HeroWinPickRateNavKey
import com.aowen.predcompanion.feature.home.api.navigation.HomeNavKey
import com.aowen.predcompanion.feature.home.api.navigation.MatchDetailsNavKey
import com.aowen.predcompanion.feature.home.api.navigation.PlayerDetailsNavKey
import com.aowen.predcompanion.feature.profile.api.navigation.ProfileNavKey
import com.aowen.predcompanion.feature.search.api.navigation.SearchNavKey
import kotlinx.serialization.PolymorphicSerializer
import kotlinx.serialization.json.Json
import org.junit.Assert.assertEquals
import org.junit.Test

/** A key missing from the registrations crashes the app when its back stack is saved. */
class NavKeyRegistrationTest {

    @Test
    fun `every screen key can be saved and restored`() {
        val json = Json { serializersModule = predCompanionNavKeys }
        val serializer = PolymorphicSerializer(NavKey::class)
        val keys = listOf(
            AuthNavKey,
            BuildsListNavKey,
            BuildDetailsNavKey("1"),
            CollectionsNavKey,
            EternalDetailsNavKey("1"),
            HeroDetailsNavKey("1"),
            ItemDetailsNavKey("item"),
            HomeNavKey,
            HeroWinPickRateNavKey("winRate"),
            MatchDetailsNavKey("1"),
            PlayerDetailsNavKey("1"),
            ProfileNavKey,
            SearchNavKey,
        )

        keys.forEach { key ->
            assertEquals(key, json.decodeFromString(serializer, json.encodeToString(serializer, key)))
        }
    }
}
