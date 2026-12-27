package com.aowen.predcompanion.shared

import androidx.compose.ui.window.ComposeUIViewController
import coil3.ImageLoader
import coil3.compose.setSingletonImageLoaderFactory
import coil3.network.ktor3.KtorNetworkFetcherFactory
import com.aowen.predcompanion.core.data.repository.auth.BrowserAuthRepository
import com.aowen.predcompanion.core.data.repository.user.UserRepository
import org.koin.core.context.startKoin

private val koin by lazy { startKoin { modules(sharedModule) }.koin }

@Suppress("unused", "FunctionName") // Called from Swift
fun MainViewController() = ComposeUIViewController {
    val userRepository = koin.get<UserRepository>()
    setSingletonImageLoaderFactory { context ->
        ImageLoader.Builder(context)
            .components { add(KtorNetworkFetcherFactory()) }
            .build()
    }
    PredCompanionApp(userRepository, koin.get<BrowserAuthRepository>())
}
