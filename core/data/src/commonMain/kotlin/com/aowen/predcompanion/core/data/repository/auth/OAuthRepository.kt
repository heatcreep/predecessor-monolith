package com.aowen.predcompanion.core.data.repository.auth

import com.aowen.predcompanion.core.network.PredGGAuthConfig
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlin.io.encoding.Base64
import kotlin.time.Clock
import kotlin.time.Instant

/** OAuth authorization code flow with PKCE for a public client. */
class OAuthRepository(
    private val browser: AuthorizationBrowser,
    private val tokenClient: TokenClient,
    private val store: OAuthSessionStore,
    private val sha256: (ByteArray) -> ByteArray,
    private val randomBytes: (Int) -> ByteArray,
    private val now: () -> Instant = Clock.System::now,
) : BrowserAuthRepository {

    // Keeps two callers from spending the same single-use refresh token
    private val sessionMutex = Mutex()

    override val isLoggedIn: Flow<Boolean> = store.session.map { it != null }

    override suspend fun signIn(): Result<Unit> = runCatching {
        val state = randomToken()
        val verifier = randomToken()
        val url = AUTHORIZATION_URL + "?" + mapOf(
            "response_type" to "code",
            "client_id" to PredGGAuthConfig.CLIENT_ID,
            "redirect_uri" to PredGGAuthConfig.REDIRECT_URI,
            "scope" to PredGGAuthConfig.SCOPE,
            "state" to state,
            "code_challenge" to codeChallenge(verifier, sha256),
            "code_challenge_method" to "S256",
        ).let(::formEncode)

        val callback = browser.authorize(url, PredGGAuthConfig.REDIRECT_URI.substringBefore(':'))
            ?: throw SignInCancelledException()
        val parameters = queryParameters(callback)
        check(parameters["state"] == state) { "The sign-in response did not match the request" }
        parameters["error"]?.let { error("Sign-in failed: $it") }
        val code = checkNotNull(parameters["code"]) { "The sign-in response had no code" }

        val result = tokenClient.requestToken(
            mapOf(
                "grant_type" to "authorization_code",
                "code" to code,
                "redirect_uri" to PredGGAuthConfig.REDIRECT_URI,
                "client_id" to PredGGAuthConfig.CLIENT_ID,
                "code_verifier" to verifier,
            )
        )
        when (result) {
            is TokenResult.Success -> sessionMutex.withLock { save(result, previous = null) }
            is TokenResult.Rejected -> error("Sign-in was refused: ${result.reason}")
            is TokenResult.Unreachable -> error("Couldn't reach pred.gg: ${result.reason}")
        }
    }

    override suspend fun freshAccessToken(): String? = sessionMutex.withLock {
        val session = store.read() ?: return null
        if (now().epochSeconds < session.expiresAtEpochSeconds - EXPIRY_MARGIN_SECONDS) {
            return session.accessToken
        }
        val refreshToken = session.refreshToken
        if (refreshToken == null) {
            store.clear()
            return null
        }
        val result = tokenClient.requestToken(
            mapOf(
                "grant_type" to "refresh_token",
                "refresh_token" to refreshToken,
                "client_id" to PredGGAuthConfig.CLIENT_ID,
            )
        )
        when (result) {
            is TokenResult.Success -> {
                save(result, previous = session)
                result.accessToken
            }
            is TokenResult.Rejected -> {
                store.clear()
                null
            }
            is TokenResult.Unreachable -> null
        }
    }

    override suspend fun signOut() = sessionMutex.withLock { store.clear() }

    private suspend fun save(token: TokenResult.Success, previous: OAuthSession?) {
        store.write(
            OAuthSession(
                accessToken = token.accessToken,
                refreshToken = token.refreshToken ?: previous?.refreshToken,
                expiresAtEpochSeconds = now().epochSeconds + token.expiresInSeconds,
            )
        )
    }

    private fun randomToken(): String = base64Url(randomBytes(32))

    private companion object {
        const val AUTHORIZATION_URL = "https://pred.gg/api/oauth2/authorize"
        const val EXPIRY_MARGIN_SECONDS = 60
    }
}

internal fun codeChallenge(verifier: String, sha256: (ByteArray) -> ByteArray): String =
    base64Url(sha256(verifier.encodeToByteArray()))

private fun base64Url(bytes: ByteArray): String =
    Base64.UrlSafe.withPadding(Base64.PaddingOption.ABSENT).encode(bytes)

private const val UNRESERVED = "-._~"

internal fun formEncode(parameters: Map<String, String>): String =
    parameters.entries.joinToString("&") { "${it.key}=${percentEncode(it.value)}" }

private fun percentEncode(value: String): String = buildString {
    value.encodeToByteArray().forEach { byte ->
        val char = byte.toInt().toChar()
        if (byte >= 0 && (char.isLetterOrDigit() || char in UNRESERVED)) {
            append(char)
        } else {
            append('%').append((byte.toInt() and 0xFF).toString(16).padStart(2, '0').uppercase())
        }
    }
}

// Codes, states and error names are URL safe, so no decoding is needed
private fun queryParameters(url: String): Map<String, String> =
    url.substringAfter('?', "").substringBefore('#')
        .split('&')
        .filter { '=' in it }
        .associate { it.substringBefore('=') to it.substringAfter('=') }
