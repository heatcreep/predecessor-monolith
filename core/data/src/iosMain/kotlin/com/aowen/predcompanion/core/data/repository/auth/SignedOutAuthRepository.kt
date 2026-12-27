package com.aowen.predcompanion.core.data.repository.auth

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf

/** Placeholder until iOS sign-in is built. */
internal class SignedOutAuthRepository : AuthRepository {
    override val isLoggedIn: Flow<Boolean> = flowOf(false)
    override suspend fun freshAccessToken(): String? = null
    override suspend fun signOut() = Unit
}
