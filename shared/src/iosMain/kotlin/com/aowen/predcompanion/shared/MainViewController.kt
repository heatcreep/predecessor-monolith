package com.aowen.predcompanion.shared

import androidx.compose.ui.window.ComposeUIViewController
import com.aowen.predcompanion.core.data.di.dataModule
import com.aowen.predcompanion.core.data.repository.auth.BrowserAuthRepository
import com.aowen.predcompanion.core.data.repository.user.UserRepository
import org.koin.core.context.startKoin

private val koin by lazy { startKoin { modules(dataModule) }.koin }

@Suppress("unused", "FunctionName") // Called from Swift
fun MainViewController() = ComposeUIViewController {
    PredCompanionApp(koin.get<UserRepository>(), koin.get<BrowserAuthRepository>())
}
