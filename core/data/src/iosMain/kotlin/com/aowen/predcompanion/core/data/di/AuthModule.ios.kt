package com.aowen.predcompanion.core.data.di

import com.aowen.predcompanion.core.data.repository.auth.AuthRepository
import com.aowen.predcompanion.core.data.repository.auth.SignedOutAuthRepository
import org.koin.core.module.Module
import org.koin.dsl.module

internal actual val authModule: Module = module {
    single<AuthRepository> { SignedOutAuthRepository() }
}
