package com.aowen.predcompanion.core.data.repository.auth

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.suspendCancellableCoroutine
import kotlinx.coroutines.withContext
import platform.AuthenticationServices.ASPresentationAnchor
import platform.AuthenticationServices.ASWebAuthenticationPresentationContextProvidingProtocol
import platform.AuthenticationServices.ASWebAuthenticationSession
import platform.AuthenticationServices.ASWebAuthenticationSessionErrorCodeCanceledLogin
import platform.Foundation.NSURL
import platform.UIKit.UIApplication
import platform.UIKit.UIWindow
import platform.darwin.NSObject
import kotlin.coroutines.resume
import kotlin.coroutines.resumeWithException

internal class IosAuthorizationBrowser : AuthorizationBrowser {

    private val presentationContext = PresentationContext()

    override suspend fun authorize(url: String, callbackScheme: String): String? =
        withContext(Dispatchers.Main) {
            suspendCancellableCoroutine { continuation ->
                val session = ASWebAuthenticationSession(
                    uRL = requireNotNull(NSURL.URLWithString(url)),
                    callbackURLScheme = callbackScheme,
                ) { callback, error ->
                    when {
                        callback != null -> continuation.resume(callback.absoluteString)
                        error?.code == ASWebAuthenticationSessionErrorCodeCanceledLogin ->
                            continuation.resume(null)
                        else -> continuation.resumeWithException(
                            IllegalStateException(error?.localizedDescription ?: "Sign-in failed")
                        )
                    }
                }
                session.presentationContextProvider = presentationContext
                continuation.invokeOnCancellation { session.cancel() }
                if (!session.start()) {
                    continuation.resumeWithException(IllegalStateException("Couldn't open the browser"))
                }
            }
        }

    private class PresentationContext :
        NSObject(), ASWebAuthenticationPresentationContextProvidingProtocol {
        override fun presentationAnchorForWebAuthenticationSession(
            session: ASWebAuthenticationSession
        ): ASPresentationAnchor = UIApplication.sharedApplication.windows
            .filterIsInstance<UIWindow>()
            .first { it.isKeyWindow() }
    }
}
