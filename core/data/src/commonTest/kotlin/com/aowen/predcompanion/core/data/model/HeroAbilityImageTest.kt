package com.aowen.predcompanion.core.data.model

import com.aowen.predcompanion.core.network.apollo.fragment.HeroFragment
import com.aowen.predcompanion.core.network.apollo.type.AbilityKey
import kotlin.test.Test
import kotlin.test.assertEquals

class HeroAbilityImageTest {

    private val hero = HeroFragment(
        id = "1",
        name = "hero",
        generalStatistic = null,
        data = HeroFragment.Data(
            displayName = "Hero",
            defaultSkin = null,
            icon = "heroIcon",
            classes = emptyList(),
            roles = emptyList(),
            mainAttributes = HeroFragment.MainAttributes(0, 0, 0, 0),
            abilities = listOf(
                HeroFragment.Ability(
                    key = AbilityKey.entries.first(),
                    displayName = "Ability",
                    icon = "abilityIcon",
                    gameDescription = "",
                    menuDescription = "",
                    cooldown = emptyList(),
                    cost = emptyList(),
                )
            ),
            attributes = emptyList(),
        ),
    )

    private val expected = "https://pred.gg/assets/abilityIcon.webp"

    @Test
    fun `an ability image is a full url`() {
        assertEquals(expected, hero.asHeroDetails().abilities.single().image)
    }

    @Test
    fun `a saved ability image is a full url`() {
        assertEquals(expected, hero.asEntity()?.abilities?.single()?.image)
    }
}
