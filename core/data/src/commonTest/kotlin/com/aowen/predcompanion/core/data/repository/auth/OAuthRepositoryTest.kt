package com.aowen.predcompanion.core.data.repository.auth

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertIs
import kotlin.test.assertNull
import kotlin.test.assertTrue
import kotlin.time.Instant

class OAuthRepositoryTest {

    private class FakeStore : OAuthSessionStore {
        override val session = MutableStateFlow<OAuthSession?>(null)
        override suspend fun read() = session.value
        override suspend fun write(session: OAuthSession) {
            this.session.value = session
        }
        override suspend fun clear() {
            session.value = null
        }
    }

    /** Answers with a callback built from the state the app sent. */
    private class FakeBrowser(
        var respond: (state: String) -> String? = { "com.aowen.predcompanion://login?code=the-code&state=$it" },
    ) : AuthorizationBrowser {
        var openedUrl = ""
        var scheme = ""
        override suspend fun authorize(url: String, callbackScheme: String): String? {
            openedUrl = url
            scheme = callbackScheme
            return respond(url.queryValue("state"))
        }
    }

    private class FakeTokenClient : TokenClient {
        var result: TokenResult = TokenResult.Success("access-1", "refresh-1", 3600)
        val requests = mutableListOf<Map<String, String>>()
        override suspend fun requestToken(parameters: Map<String, String>): TokenResult {
            requests += parameters
            return result
        }
    }

    private companion object {
        fun String.queryValue(name: String) = substringAfter("$name=").substringBefore('&')
    }

    private val store = FakeStore()
    private val browser = FakeBrowser()
    private val tokens = FakeTokenClient()
    private var time = Instant.fromEpochSeconds(1_000)

    // An identity "hash" keeps the challenge predictable; the real one is tested on iOS
    private val repository = OAuthRepository(
        browser = browser,
        tokenClient = tokens,
        store = store,
        sha256 = { it },
        randomBytes = { size -> ByteArray(size) { 7 } },
        now = { time },
    )

    private val saved = OAuthSession("old-access", "old-refresh", expiresAtEpochSeconds = 5_000)

    @Test
    fun `signing in asks pred gg for a code with PKCE`() = runTest {
        repository.signIn()

        val url = browser.openedUrl
        assertTrue(url.startsWith("https://pred.gg/api/oauth2/authorize?"))
        assertEquals("code", url.queryValue("response_type"))
        assertEquals("com.aowen.predcompanion%3A%2F%2Flogin", url.queryValue("redirect_uri"))
        assertTrue("guide%3Aread%20" in url.queryValue("scope"))
        assertEquals("S256", url.queryValue("code_challenge_method"))
        assertTrue(url.queryValue("code_challenge").isNotEmpty())
        assertEquals("com.aowen.predcompanion", browser.scheme)
    }

    @Test
    fun `signing in exchanges the code and saves the session`() = runTest {
        val result = repository.signIn()

        assertTrue(result.isSuccess)
        val request = tokens.requests.single()
        assertEquals("authorization_code", request["grant_type"])
        assertEquals("the-code", request["code"])
        assertEquals("com.aowen.predcompanion://login", request["redirect_uri"])
        // With the identity hash, the challenge is the verifier encoded again
        assertEquals(
            browser.openedUrl.queryValue("code_challenge"),
            codeChallenge(request.getValue("code_verifier")) { it },
        )
        assertEquals(OAuthSession("access-1", "refresh-1", 4_600), store.read())
        assertTrue(repository.isLoggedIn.first())
    }

    @Test
    fun `closing the browser leaves the user signed out`() = runTest {
        browser.respond = { null }

        val result = repository.signIn()

        assertIs<SignInCancelledException>(result.exceptionOrNull())
        assertTrue(tokens.requests.isEmpty())
        assertNull(store.read())
    }

    @Test
    fun `a callback for another request is refused`() = runTest {
        browser.respond = { "com.aowen.predcompanion://login?code=the-code&state=forged" }

        assertTrue(repository.signIn().isFailure)
        assertTrue(tokens.requests.isEmpty())
    }

    @Test
    fun `a denied authorization fails`() = runTest {
        browser.respond = { "com.aowen.predcompanion://login?error=access_denied&state=$it" }

        assertTrue(repository.signIn().isFailure)
        assertTrue(tokens.requests.isEmpty())
    }

    @Test
    fun `a failed code exchange saves nothing`() = runTest {
        tokens.result = TokenResult.Rejected("invalid_grant")

        assertTrue(repository.signIn().isFailure)
        assertNull(store.read())
    }

    @Test
    fun `a current access token is used as is`() = runTest {
        store.write(saved)

        assertEquals("old-access", repository.freshAccessToken())
        assertTrue(tokens.requests.isEmpty())
    }

    @Test
    fun `an expiring access token is refreshed and the rotation saved`() = runTest {
        store.write(saved)
        time = Instant.fromEpochSeconds(4_990)
        tokens.result = TokenResult.Success("access-2", "refresh-2", 3600)

        assertEquals("access-2", repository.freshAccessToken())
        assertEquals("old-refresh", tokens.requests.single()["refresh_token"])
        assertEquals(OAuthSession("access-2", "refresh-2", 8_590), store.read())
    }

    @Test
    fun `the refresh token is kept when the server sends no new one`() = runTest {
        store.write(saved)
        time = Instant.fromEpochSeconds(6_000)
        tokens.result = TokenResult.Success("access-2", null, 3600)

        repository.freshAccessToken()

        assertEquals("old-refresh", store.read()?.refreshToken)
    }

    @Test
    fun `a rejected refresh signs the user out`() = runTest {
        store.write(saved)
        time = Instant.fromEpochSeconds(6_000)
        tokens.result = TokenResult.Rejected("invalid_grant")

        assertNull(repository.freshAccessToken())
        assertNull(store.read())
    }

    @Test
    fun `being offline does not sign the user out`() = runTest {
        store.write(saved)
        time = Instant.fromEpochSeconds(6_000)
        tokens.result = TokenResult.Unreachable("offline")

        assertNull(repository.freshAccessToken())
        assertEquals(saved, store.read())
    }

    @Test
    fun `without a session there is no token and no request`() = runTest {
        assertNull(repository.freshAccessToken())
        assertTrue(tokens.requests.isEmpty())
    }

    @Test
    fun `signing out removes the session`() = runTest {
        store.write(saved)

        repository.signOut()

        assertNull(store.read())
    }
}
