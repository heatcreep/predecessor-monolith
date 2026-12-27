package com.aowen.predcompanion.di

import android.content.Context
import net.openid.appauth.AppAuthConfiguration
import org.junit.Test
import org.koin.core.annotation.KoinExperimentalAPI
import org.koin.test.verify.verify

@OptIn(KoinExperimentalAPI::class)
class KoinGraphTest {

    @Test
    fun `every dependency in the app graph can be resolved`() {
        appModule.verify(
            extraTypes = listOf(
                // Supplied at runtime: the Android context and navigation arguments
                Context::class,
                String::class,
                // Parameters of an AuthorizationService constructor we don't call
                AppAuthConfiguration::class,
            )
        )
    }
}
