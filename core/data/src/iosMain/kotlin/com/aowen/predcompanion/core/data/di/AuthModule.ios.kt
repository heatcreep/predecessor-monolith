package com.aowen.predcompanion.core.data.di

import com.aowen.predcompanion.core.data.repository.auth.AuthRepository
import com.aowen.predcompanion.core.data.repository.auth.BrowserAuthRepository
import com.aowen.predcompanion.core.data.repository.auth.IosAuthorizationBrowser
import com.aowen.predcompanion.core.data.repository.auth.IosTokenClient
import com.aowen.predcompanion.core.data.repository.auth.KeychainSessionStore
import com.aowen.predcompanion.core.data.repository.auth.OAuthRepository
import com.aowen.predcompanion.core.data.repository.auth.secureRandomBytes
import com.aowen.predcompanion.core.data.repository.auth.sha256
import org.koin.core.module.Module
import org.koin.dsl.bind
import org.koin.dsl.module

internal actual val authModule: Module = module {
    single {
        OAuthRepository(
            browser = IosAuthorizationBrowser(),
            tokenClient = IosTokenClient(),
            store = KeychainSessionStore(),
            sha256 = ::sha256,
            randomBytes = ::secureRandomBytes,
        )
    } bind BrowserAuthRepository::class
    single<AuthRepository> { get<OAuthRepository>() }
}
