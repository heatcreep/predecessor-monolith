package com.aowen.predcompanion.core.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.modules.PolymorphicModuleBuilder
import kotlinx.serialization.modules.SerializersModule
import kotlinx.serialization.modules.polymorphic

/**
 * Registers [NavKey] classes so back stacks can be saved. iOS cannot find them by reflection.
 */
fun navKeySerializers(register: PolymorphicModuleBuilder<NavKey>.() -> Unit): SerializersModule =
    SerializersModule { polymorphic(NavKey::class, builderAction = register) }
