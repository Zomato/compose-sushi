package com.zomato.sushi.compose.wear.foundation

import androidx.compose.runtime.Composable
import androidx.wear.compose.material3.MaterialTheme
import com.zomato.sushi.compose.foundation.SushiTheme
import com.zomato.sushi.compose.foundation.SushiThemeProvider

/**
 * The Sushi theme for Wear OS.
 *
 * It supplies the Sushi values that [SushiTheme] reads, and gives Wear's own Material 3 components the same colors and
 * text styles. It is always dark, on black.
 *
 * It does not draw the background: Wear's `AppScaffold`, placed inside this theme, does.
 *
 * @param content Content to which the theming will be applied
 */
@Composable
fun SushiWearTheme(content: @Composable () -> Unit) {
    // Sushi is outside, because the Material colors are read from it
    SushiThemeProvider(
        colorScheme = SushiWearColorScheme,
        typography = SushiWearTypography
    ) {
        MaterialTheme(
            colorScheme = rememberWearMaterialColorScheme(),
            typography = WearMaterialTypography,
            content = content
        )
    }
}
