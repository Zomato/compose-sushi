package com.zomato.sushi.compose.wear.foundation

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.wear.compose.foundation.lazy.TransformingLazyColumn
import androidx.wear.compose.foundation.lazy.rememberTransformingLazyColumnState
import androidx.wear.compose.material3.Button
import androidx.wear.compose.material3.CompactButton
import androidx.wear.compose.material3.EdgeButton
import androidx.wear.compose.material3.FilledTonalButton
import androidx.wear.compose.material3.ListHeader
import androidx.wear.compose.material3.RadioButton
import androidx.wear.compose.material3.ScreenScaffold
import androidx.wear.compose.material3.Text
import androidx.wear.compose.material3.TitleCard
import com.zomato.sushi.compose.wear.internal.SushiWearPreview

/**
 * Shows the theme on Wear's own components, which take their colors and text styles from it.
 */
@SushiWearPreview
@Composable
private fun SushiWearThemePreview() {
    SushiWearPreview {
        val listState = rememberTransformingLazyColumnState()
        ScreenScaffold(
            scrollState = listState,
            edgeButton = { EdgeButton(onClick = {}) { Text("Edge button") } }
        ) { contentPadding ->
            TransformingLazyColumn(state = listState, contentPadding = contentPadding) {
                item { ListHeader { Text("Header") } }
                item {
                    TitleCard(onClick = {}, title = { Text("Card title") }, subtitle = { Text("Card subtitle") }) {
                        Text("Card text")
                    }
                }
                item {
                    RadioButton(
                        selected = true,
                        onSelect = {},
                        modifier = Modifier.fillMaxWidth(),
                        label = { Text("Selected") }
                    )
                }
                item {
                    FilledTonalButton(
                        onClick = {},
                        modifier = Modifier.fillMaxWidth(),
                        secondaryLabel = { Text("Second line") },
                        label = { Text("Grey button") }
                    )
                }
                item { Button(onClick = {}, modifier = Modifier.fillMaxWidth(), label = { Text("Red button") }) }
                item { CompactButton(onClick = {}, label = { Text("Compact button") }) }
            }
        }
    }
}
