package com.aowen.predcompanion.core.data.repository.auth

import kotlinx.cinterop.BetaInteropApi
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.alloc
import kotlinx.cinterop.memScoped
import kotlinx.cinterop.ptr
import kotlinx.cinterop.value
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.serialization.json.Json
import platform.CoreFoundation.CFDictionaryAddValue
import platform.CoreFoundation.CFDictionaryCreateMutable
import platform.CoreFoundation.CFDictionaryRef
import platform.CoreFoundation.CFMutableDictionaryRef
import platform.CoreFoundation.CFRelease
import platform.CoreFoundation.CFTypeRefVar
import platform.CoreFoundation.kCFBooleanTrue
import platform.CoreFoundation.kCFTypeDictionaryKeyCallBacks
import platform.CoreFoundation.kCFTypeDictionaryValueCallBacks
import platform.Foundation.CFBridgingRelease
import platform.Foundation.CFBridgingRetain
import platform.Foundation.NSData
import platform.Foundation.NSString
import platform.Foundation.NSUTF8StringEncoding
import platform.Foundation.create
import platform.Foundation.dataUsingEncoding
import platform.Security.SecItemAdd
import platform.Security.SecItemCopyMatching
import platform.Security.SecItemDelete
import platform.Security.errSecSuccess
import platform.Security.kSecAttrAccessible
import platform.Security.kSecAttrAccessibleAfterFirstUnlockThisDeviceOnly
import platform.Security.kSecAttrAccount
import platform.Security.kSecAttrService
import platform.Security.kSecClass
import platform.Security.kSecClassGenericPassword
import platform.Security.kSecMatchLimit
import platform.Security.kSecMatchLimitOne
import platform.Security.kSecReturnData
import platform.Security.kSecValueData

/** Keeps the session in the Keychain. It is excluded from backups to other devices. */
@OptIn(ExperimentalForeignApi::class, BetaInteropApi::class)
internal class KeychainSessionStore : OAuthSessionStore {

    private val state by lazy { MutableStateFlow(load()) }

    override val session: Flow<OAuthSession?> get() = state

    override suspend fun read(): OAuthSession? = state.value

    override suspend fun write(session: OAuthSession) {
        query { SecItemDelete(it) }
        val data = Json.encodeToString(OAuthSession.serializer(), session).toNSData()
        val retained = CFBridgingRetain(data)
        val status = query({
            CFDictionaryAddValue(it, kSecValueData, retained)
            CFDictionaryAddValue(it, kSecAttrAccessible, kSecAttrAccessibleAfterFirstUnlockThisDeviceOnly)
        }) { SecItemAdd(it, null) }
        CFRelease(retained)
        check(status == errSecSuccess) { "Couldn't save the sign-in (Keychain error $status)" }
        state.value = session
    }

    override suspend fun clear() {
        query { SecItemDelete(it) }
        state.value = null
    }

    private fun load(): OAuthSession? = memScoped {
        val result = alloc<CFTypeRefVar>()
        val status = query({
            CFDictionaryAddValue(it, kSecReturnData, kCFBooleanTrue)
            CFDictionaryAddValue(it, kSecMatchLimit, kSecMatchLimitOne)
        }) { SecItemCopyMatching(it, result.ptr) }
        if (status != errSecSuccess) return null

        val data = CFBridgingRelease(result.value) as? NSData ?: return null
        val json = NSString.create(data, NSUTF8StringEncoding)?.toString() ?: return null
        runCatching { Json.decodeFromString(OAuthSession.serializer(), json) }.getOrNull()
    }

    /** Runs [block] with a query for the session item, plus whatever [extend] adds. */
    private fun <R> query(
        extend: (CFMutableDictionaryRef?) -> Unit = {},
        block: (CFDictionaryRef?) -> R,
    ): R {
        val dictionary = CFDictionaryCreateMutable(
            null, 0, kCFTypeDictionaryKeyCallBacks.ptr, kCFTypeDictionaryValueCallBacks.ptr
        )
        val service = CFBridgingRetain("com.aowen.predcompanion.auth")
        val account = CFBridgingRetain("session")
        try {
            CFDictionaryAddValue(dictionary, kSecClass, kSecClassGenericPassword)
            CFDictionaryAddValue(dictionary, kSecAttrService, service)
            CFDictionaryAddValue(dictionary, kSecAttrAccount, account)
            extend(dictionary)
            return block(dictionary)
        } finally {
            CFRelease(service)
            CFRelease(account)
            CFRelease(dictionary)
        }
    }

    @Suppress("CAST_NEVER_SUCCEEDS")
    private fun String.toNSData() = (this as NSString).dataUsingEncoding(NSUTF8StringEncoding)!!
}
