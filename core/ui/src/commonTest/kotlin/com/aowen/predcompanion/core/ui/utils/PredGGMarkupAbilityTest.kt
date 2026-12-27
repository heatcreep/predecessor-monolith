package com.aowen.predcompanion.core.ui.utils

import kotlin.test.Test
import kotlin.test.assertEquals

class PredGGMarkupAbilityTest {

    private fun rendered(markup: String) =
        PredGGMarkup.buildMarkupAnnotatedString(PredGGMarkup.parseMarkup(markup), emptyMap()).text

    @Test
    fun `stray closing tags in ability text are not shown`() {
        val markup = "Deals 60/78 <AbilityPowerText>(+21%</></><AbilityPowerText>)</> damage.\n\nLasts longer."

        assertEquals("Deals 60/78 (+21%) damage.\n\nLasts longer.", rendered(markup))
    }
}
