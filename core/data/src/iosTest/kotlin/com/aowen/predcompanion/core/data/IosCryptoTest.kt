package com.aowen.predcompanion.core.data

import com.aowen.predcompanion.core.data.repository.auth.codeChallenge
import com.aowen.predcompanion.core.data.repository.auth.secureRandomBytes
import com.aowen.predcompanion.core.data.repository.auth.sha256
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse

class IosCryptoTest {

    @Test
    fun `the code challenge matches the RFC 7636 example`() {
        assertEquals(
            "E9Melhoa2OwvFrEMTJguCHaoeK1t8URWbuGJSstw-cM",
            codeChallenge("dBjftJeZ4CVP-mB92K27uhbUJU1p1r_wW1gFWFOEjXk", ::sha256),
        )
    }

    @Test
    fun `random bytes differ between calls`() {
        assertFalse(secureRandomBytes(32).contentEquals(secureRandomBytes(32)))
    }
}
