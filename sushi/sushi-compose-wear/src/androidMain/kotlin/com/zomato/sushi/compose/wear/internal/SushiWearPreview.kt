package com.zomato.sushi.compose.wear.internal

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.wear.compose.material3.AppScaffold
import com.zomato.sushi.compose.wear.foundation.SushiWearTheme

/**
 * Wraps a preview in [SushiWearTheme], on the black background it has in the app.
 */
@Composable
internal fun SushiWearPreview(content: @Composable () -> Unit) {
    SushiWearTheme {
        AppScaffold {
            content()
        }
    }
}

// Written out because the constants in Devices are deprecated, and their replacement needs another library
private const val SmallRound = "id:wearos_small_round"
private const val LargeRound = "id:wearos_large_round"

/** The largest text size that a user can choose in a Wear OS watch's settings. */
private const val LargestFontScale = 1.24f

/**
 * Previews a component on a small and a large round watch, each at the normal and the largest text size.
 */
@Suppress("ComposePreviewNaming")
@Preview(name = "Small", device = SmallRound, showSystemUi = true)
@Preview(name = "Small, largest text", device = SmallRound, showSystemUi = true, fontScale = LargestFontScale)
@Preview(name = "Large", device = LargeRound, showSystemUi = true)
@Preview(name = "Large, largest text", device = LargeRound, showSystemUi = true, fontScale = LargestFontScale)
internal annotation class SushiWearPreview
