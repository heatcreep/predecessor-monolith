package com.aowen.predcompanion.core.data.repository.auth

import kotlinx.coroutines.flow.Flow

/** The signed-in session. How a user signs in is platform specific. */
interface AuthRepository {

    val isLoggedIn: Flow<Boolean>

    /** A valid access token, refreshed if needed; null if signed out. */
    suspend fun freshAccessToken(): String?

    suspend fun signOut()
}
