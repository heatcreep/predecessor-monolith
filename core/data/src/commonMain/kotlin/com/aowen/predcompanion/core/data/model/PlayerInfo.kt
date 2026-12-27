package com.aowen.predcompanion.core.data.model

import com.aowen.predcompanion.core.model.data.PlayerInfo
import com.aowen.predcompanion.core.network.apollo.fragment.PlayerFragment

fun PlayerFragment.asPlayerDetails(): PlayerInfo.PlayerDetails {
    return PlayerInfo.PlayerDetails(
        playerId = this.id,
        playerName = this.name ?: "",
    )
}
