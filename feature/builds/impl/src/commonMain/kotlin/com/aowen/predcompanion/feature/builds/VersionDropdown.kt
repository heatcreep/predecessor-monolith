package com.aowen.predcompanion.feature.builds

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MenuAnchorType
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.aowen.predcompanion.core.model.data.GamePatch

private const val ALL_VERSIONS = "All versions"

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun VersionDropdown(
    patches: List<GamePatch>,
    selected: VersionFilter,
    onSelect: (VersionFilter) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }
    val selectedName = when (selected) {
        VersionFilter.Latest -> patches.firstOrNull()?.name ?: "Latest"
        VersionFilter.All -> ALL_VERSIONS
        is VersionFilter.Patch -> selected.patch.name
    }
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = "Version",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.secondary
        )
        ExposedDropdownMenuBox(
            expanded = expanded,
            onExpandedChange = { expanded = it }
        ) {
            Row(
                modifier = Modifier
                    .menuAnchor(MenuAnchorType.PrimaryNotEditable)
                    .padding(vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = selectedName,
                    style = MaterialTheme.typography.bodyMedium.copy(
                        fontWeight = FontWeight.ExtraBold
                    ),
                    color = MaterialTheme.colorScheme.secondary
                )
                ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded)
            }
            ExposedDropdownMenu(
                containerColor = MaterialTheme.colorScheme.background,
                expanded = expanded,
                matchTextFieldWidth = false,
                onDismissRequest = { expanded = false }
            ) {
                val options = listOf(ALL_VERSIONS to VersionFilter.All) +
                        patches.map { it.name to VersionFilter.Patch(it) }
                options.forEach { (name, filter) ->
                    DropdownMenuItem(
                        text = {
                            Text(text = name, style = MaterialTheme.typography.bodyMedium)
                        },
                        onClick = {
                            onSelect(filter)
                            expanded = false
                        },
                        contentPadding = ExposedDropdownMenuDefaults.ItemContentPadding,
                    )
                }
            }
        }
    }
}
