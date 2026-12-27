package com.aowen.predcompanion.core.data.repository.auth

import com.aowen.predcompanion.core.network.AuthTokenProvider

class PredGgAuthTokenProvider(
    private val authRepository: AuthRepository,
): AuthTokenProvider {
    override suspend fun freshToken(): String? = authRepository.freshAccessToken()
}