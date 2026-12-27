package com.aowen.predcompanion.core.ui.resources

import androidx.annotation.StringRes
import com.aowen.predcompanion.core.model.data.MatchType
import com.aowen.predcompanion.core.resources.R

@get:StringRes
val MatchType.stringRes: Int
    get() = when (this) {
        MatchType.RANKED -> R.string.core_resources_match_type_ranked
        MatchType.UNRANKED -> R.string.core_resources_match_type_unranked
        MatchType.ARAM -> R.string.core_resources_match_type_aram
        MatchType.DAYBREAK -> R.string.core_resources_match_type_daybreak
        MatchType.PRACTICE -> R.string.core_resources_match_type_practice
    }
