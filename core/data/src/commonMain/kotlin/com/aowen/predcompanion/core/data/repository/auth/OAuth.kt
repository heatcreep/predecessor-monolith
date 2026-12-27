package com.aowen.predcompanion.core.data.repository.auth

import kotlinx.coroutines.flow.Flow
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.SerializationException
import kotlinx.serialization.json.Json

/** An [AuthRepository] that signs in through a browser. */
interface BrowserAuthRepository : AuthRepository {
    suspend fun signIn(): Result<Unit>
}

class SignInCancelledException : Exception("Sign-in was cancelled")

@Serializable
data class OAuthSession(
    val accessToken: String,
    val refreshToken: String?,
    val expiresAtEpochSeconds: Long,
)

interface OAuthSessionStore {
    val session: Flow<OAuthSession?>
    suspend fun read(): OAuthSession?
    suspend fun write(session: OAuthSession)
    suspend fun clear()
}

interface AuthorizationBrowser {
    /** Returns the callback URL, or null if the user closed the browser. */
    suspend fun authorize(url: String, callbackScheme: String): String?
}

interface TokenClient {
    suspend fun requestToken(parameters: Map<String, String>): TokenResult
}

sealed interface TokenResult {
    data class Success(
        val accessToken: String,
        val refreshToken: String?,
        val expiresInSeconds: Long,
    ) : TokenResult

    /** The server refused the grant, so trying again with it cannot work. */
    data class Rejected(val reason: String) : TokenResult

    /** No usable answer. The grant may still be good. */
    data class Unreachable(val reason: String) : TokenResult
}

@Serializable
private data class TokenResponseBody(
    @SerialName("access_token") val accessToken: String,
    @SerialName("refresh_token") val refreshToken: String? = null,
    @SerialName("expires_in") val expiresIn: Long = 0,
)

private val tokenJson = Json { ignoreUnknownKeys = true }

internal fun parseTokenResponse(status: Int, body: String): TokenResult {
    if (status == 400 || status == 401) return TokenResult.Rejected("HTTP $status $body")
    if (status !in 200..299) return TokenResult.Unreachable("HTTP $status")
    return try {
        val response = tokenJson.decodeFromString<TokenResponseBody>(body)
        TokenResult.Success(response.accessToken, response.refreshToken, response.expiresIn)
    } catch (_: SerializationException) {
        TokenResult.Unreachable("Unreadable token response")
    }
}
