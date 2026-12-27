package com.aowen.predcompanion.core.network

import com.aowen.predcompanion.core.network.interceptors.AuthApolloInterceptor
import com.apollographql.apollo.api.http.HttpMethod
import com.apollographql.apollo.api.http.HttpRequest
import com.apollographql.apollo.api.http.HttpResponse
import com.apollographql.apollo.network.http.HttpInterceptorChain
import kotlinx.coroutines.test.runTest
import kotlin.test.Test
import kotlin.test.assertEquals

class AuthApolloInterceptorTest {

    private class RecordingChain : HttpInterceptorChain {
        lateinit var sent: HttpRequest
        override suspend fun proceed(request: HttpRequest): HttpResponse {
            sent = request
            return HttpResponse.Builder(200).build()
        }
    }

    private suspend fun authorizationHeaderFor(token: String?): List<String> {
        val chain = RecordingChain()
        val interceptor = AuthApolloInterceptor(object : AuthTokenProvider {
            override suspend fun freshToken() = token
        })

        interceptor.intercept(
            HttpRequest.Builder(HttpMethod.Post, "https://pred.gg/gql").build(),
            chain,
        )

        return chain.sent.headers.filter { it.name == "Authorization" }.map { it.value }
    }

    @Test
    fun `adds the bearer token when signed in`() = runTest {
        assertEquals(listOf("Bearer abc"), authorizationHeaderFor("abc"))
    }

    @Test
    fun `sends no authorization header when signed out`() = runTest {
        assertEquals(emptyList(), authorizationHeaderFor(null))
    }
}
