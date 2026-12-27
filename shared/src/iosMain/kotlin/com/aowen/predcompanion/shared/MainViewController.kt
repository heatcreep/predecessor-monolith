package com.aowen.predcompanion.shared

import platform.Foundation.NSBundle
import org.koin.dsl.module
import com.aowen.predcompanion.core.datastore.ThemePreferences
import com.aowen.predcompanion.AppVersion
import androidx.compose.runtime.remember
import androidx.compose.ui.window.ComposeUIViewController
import coil3.ImageLoader
import coil3.compose.setSingletonImageLoaderFactory
import coil3.network.ktor3.KtorNetworkFetcherFactory
import com.aowen.predcompanion.core.data.repository.auth.BrowserAuthRepository
import com.aowen.predcompanion.core.data.repository.user.UserRepository
import org.koin.core.context.startKoin

/** What only the iOS app can supply. */
internal val iosAppModule = module {
    single {
        val version = NSBundle.mainBundle.objectForInfoDictionaryKey("CFBundleShortVersionString")
        AppVersion(version as? String ?: "")
    }
}

private val koin by lazy { startKoin { modules(sharedModule, iosAppModule) }.koin }

@Suppress("unused", "FunctionName") // Called from Swift
fun MainViewController() = ComposeUIViewController {
    val userRepository = koin.get<UserRepository>()
    setSingletonImageLoaderFactory { context ->
        ImageLoader.Builder(context)
            .components { add(KtorNetworkFetcherFactory()) }
            .build()
    }
    PredCompanionApp(userRepository, koin.get<ThemePreferences>()) { finish ->
        val authRepository = koin.get<BrowserAuthRepository>()
        remember(finish) { { finish { authRepository.signIn() } } }
    }
}
