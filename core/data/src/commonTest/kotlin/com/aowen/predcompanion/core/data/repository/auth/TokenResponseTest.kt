package com.aowen.predcompanion.core.data.repository.auth

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertIs

class TokenResponseTest {

    @Test
    fun `reads a token response`() {
        val body = """{"access_token":"a","refresh_token":"r","expires_in":3600,"token_type":"Bearer"}"""

        assertEquals(TokenResult.Success("a", "r", 3600), parseTokenResponse(200, body))
    }

    @Test
    fun `a refused grant is rejected`() {
        assertIs<TokenResult.Rejected>(parseTokenResponse(400, """{"error":"invalid_grant"}"""))
        assertIs<TokenResult.Rejected>(parseTokenResponse(401, ""))
    }

    @Test
    fun `server trouble keeps the grant`() {
        assertIs<TokenResult.Unreachable>(parseTokenResponse(503, "Service Unavailable"))
        assertIs<TokenResult.Unreachable>(parseTokenResponse(429, ""))
        assertIs<TokenResult.Unreachable>(parseTokenResponse(200, "<html>captive portal</html>"))
    }
}
