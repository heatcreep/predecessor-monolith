package com.aowen.predcompanion.core.network

import com.aowen.predcompanion.core.network.apollo.VersionsQuery
import com.apollographql.apollo.api.ApolloResponse
import com.apollographql.apollo.api.Error
import com.benasher44.uuid.uuid4
import kotlinx.coroutines.test.runTest
import kotlin.test.Test
import kotlin.test.assertEquals

class SafeGraphQlCallTest {

    private val data = VersionsQuery.Data(versions = emptyList())

    private fun response(data: VersionsQuery.Data?, errors: List<Error>? = null) =
        ApolloResponse.Builder(VersionsQuery(), uuid4())
            .data(data)
            .errors(errors)
            .build()

    @Test
    fun `transforms data on success`() = runTest {
        val result = safeGraphQlCall(apiCall = { response(data) }) { "ok" }

        assertEquals(Resource.Success("ok"), result)
    }

    @Test
    fun `reports GraphQL errors`() = runTest {
        val errors = listOf(Error.Builder("first").build(), Error.Builder("second").build())

        val result = safeGraphQlCall(apiCall = { response(data, errors) }) { "ok" }

        assertEquals(Resource.NetworkError(null, "first, second"), result)
    }

    @Test
    fun `reports missing data`() = runTest {
        val result = safeGraphQlCall(apiCall = { response(null) }) { "ok" }

        assertEquals(Resource.NetworkError(null, "GraphQL response data was null"), result)
    }

    @Test
    fun `wraps thrown exceptions`() = runTest {
        val result = safeGraphQlCall<VersionsQuery.Data, String>(
            apiCall = { throw IllegalStateException("offline") },
        ) { "ok" }

        assertEquals(Resource.GenericError("offline"), result)
    }
}
