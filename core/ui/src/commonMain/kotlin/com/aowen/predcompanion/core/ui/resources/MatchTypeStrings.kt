package com.aowen.predcompanion.core.ui.resources

import org.jetbrains.compose.resources.StringResource
import com.aowen.predcompanion.core.resources.Res
import com.aowen.predcompanion.core.resources.core_resources_match_type_aram
import com.aowen.predcompanion.core.resources.core_resources_match_type_daybreak
import com.aowen.predcompanion.core.resources.core_resources_match_type_practice
import com.aowen.predcompanion.core.resources.core_resources_match_type_ranked
import com.aowen.predcompanion.core.resources.core_resources_match_type_unranked
import com.aowen.predcompanion.core.model.data.MatchType

val MatchType.stringRes: StringResource
    get() = when (this) {
        MatchType.RANKED -> Res.string.core_resources_match_type_ranked
        MatchType.UNRANKED -> Res.string.core_resources_match_type_unranked
        MatchType.ARAM -> Res.string.core_resources_match_type_aram
        MatchType.DAYBREAK -> Res.string.core_resources_match_type_daybreak
        MatchType.PRACTICE -> Res.string.core_resources_match_type_practice
    }
