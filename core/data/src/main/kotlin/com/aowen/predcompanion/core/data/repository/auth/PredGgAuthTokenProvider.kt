package com.aowen.predcompanion.core.data.repository.auth

import com.aowen.predcompanion.core.network.AuthTokenProvider

class PredGgAuthTokenProvider(
    private val authRepository: AppAuthRepository,
): AuthTokenProvider {
    override suspend fun freshToken(): String? = authRepository.freshAccessToken()
}