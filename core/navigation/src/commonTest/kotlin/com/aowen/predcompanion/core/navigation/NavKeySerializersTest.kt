package com.aowen.predcompanion.core.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.PolymorphicSerializer
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json
import kotlinx.serialization.modules.subclass
import kotlin.test.Test
import kotlin.test.assertEquals

class NavKeySerializersTest {

    @Serializable
    private data class Details(val id: String) : NavKey

    @Test
    fun `a registered key can be saved and restored`() {
        val json = Json { serializersModule = navKeySerializers { subclass(Details.serializer()) } }
        val serializer = PolymorphicSerializer(NavKey::class)

        val saved = json.encodeToString(serializer, Details("7"))

        assertEquals(Details("7"), json.decodeFromString(serializer, saved))
    }
}
