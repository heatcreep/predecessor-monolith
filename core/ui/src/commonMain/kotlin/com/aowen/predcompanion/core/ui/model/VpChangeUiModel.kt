package com.aowen.predcompanion.core.ui.model

data class VpChangeUiModel(
    val amount: Long,
) {
    val isPositive: Boolean get() = amount >= 0
}
