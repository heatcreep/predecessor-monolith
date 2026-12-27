package com.aowen.predcompanion.core.data.repository.auth

import kotlinx.cinterop.BetaInteropApi
import kotlinx.coroutines.suspendCancellableCoroutine
import platform.Foundation.NSHTTPURLResponse
import platform.Foundation.NSMutableURLRequest
import platform.Foundation.NSString
import platform.Foundation.NSURL
import platform.Foundation.NSURLSession
import platform.Foundation.NSUTF8StringEncoding
import platform.Foundation.create
import platform.Foundation.dataTaskWithRequest
import platform.Foundation.dataUsingEncoding
import platform.Foundation.setHTTPBody
import platform.Foundation.setHTTPMethod
import platform.Foundation.setValue
import kotlin.coroutines.resume

@OptIn(BetaInteropApi::class)
internal class IosTokenClient : TokenClient {

    override suspend fun requestToken(parameters: Map<String, String>): TokenResult =
        suspendCancellableCoroutine { continuation ->
            val request = NSMutableURLRequest(uRL = requireNotNull(NSURL.URLWithString(TOKEN_URL)))
            request.setHTTPMethod("POST")
            request.setValue("application/x-www-form-urlencoded", forHTTPHeaderField = "Content-Type")
            request.setHTTPBody(formEncode(parameters).toNSData())

            val task = NSURLSession.sharedSession.dataTaskWithRequest(request) { data, response, error ->
                val status = (response as? NSHTTPURLResponse)?.statusCode?.toInt()
                continuation.resume(
                    if (status == null) {
                        TokenResult.Unreachable(error?.localizedDescription ?: "No response")
                    } else {
                        val body = data?.let { NSString.create(it, NSUTF8StringEncoding)?.toString() }
                        parseTokenResponse(status, body.orEmpty())
                    }
                )
            }
            continuation.invokeOnCancellation { task.cancel() }
            task.resume()
        }

    @Suppress("CAST_NEVER_SUCCEEDS")
    private fun String.toNSData() = (this as NSString).dataUsingEncoding(NSUTF8StringEncoding)!!

    private companion object {
        const val TOKEN_URL = "https://pred.gg/api/oauth2/token"
    }
}
