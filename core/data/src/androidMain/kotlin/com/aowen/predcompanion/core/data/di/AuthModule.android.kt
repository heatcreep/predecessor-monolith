package com.aowen.predcompanion.core.data.di

import com.aowen.predcompanion.core.data.repository.auth.AppAuthRepository
import com.aowen.predcompanion.core.data.repository.auth.AuthRepository
import com.aowen.predcompanion.core.data.repository.auth.NewAuthRepository
import net.openid.appauth.AuthorizationService
import org.koin.android.ext.koin.androidContext
import org.koin.core.module.Module
import org.koin.core.module.dsl.bind
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.module

internal actual val authModule: Module = module {
    single { AuthorizationService(androidContext()) }
    singleOf(::AppAuthRepository) {
        bind<NewAuthRepository>()
        bind<AuthRepository>()
    }
}
