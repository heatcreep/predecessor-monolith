package com.aowen.predcompanion.core.ui.shared

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Clear
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable

/** Removes a result row from recent searches. */
@Composable
fun RemoveSearchButton(onClick: () -> Unit) {
    IconButton(onClick = onClick) {
        Icon(
            imageVector = Icons.Outlined.Clear,
            tint = MaterialTheme.colorScheme.onPrimaryContainer,
            contentDescription = "Remove from recent searches"
        )
    }
}
