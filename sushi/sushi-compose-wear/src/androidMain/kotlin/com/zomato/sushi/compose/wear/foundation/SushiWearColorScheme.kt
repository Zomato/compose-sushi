package com.zomato.sushi.compose.wear.foundation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.wear.compose.material3.ColorScheme
import com.zomato.sushi.compose.foundation.PureBlack
import com.zomato.sushi.compose.foundation.SushiColorScheme
import com.zomato.sushi.compose.foundation.SushiTheme
import com.zomato.sushi.compose.foundation.colorscheme.sushiDefaultDarkColorScheme

/**
 * Sushi's dark colors with a black background, so that the screen blends into the watch's bezel.
 */
internal val SushiWearColorScheme: SushiColorScheme = sushiDefaultDarkColorScheme().let { dark ->
    dark.copy(
        surface = dark.surface.copy(
            backgroundPrimary = PureBlack,
            backgroundSecondary = PureBlack
        )
    )
}

/**
 * Returns the Sushi colors as the color roles that Wear's Material 3 components read.
 */
@Composable
internal fun rememberWearMaterialColorScheme(): ColorScheme {
    val colors = SushiTheme.colors

    val brand = colors.button.primaryBackground.value
    val brandDim = colors.button.primaryBackgroundPressed.value
    val onBrand = colors.button.primaryLabel.value
    val selection = colors.surface.selection.value

    val background = colors.surface.backgroundPrimary.value
    val surfaceLow = colors.grey.v050.value
    val surface = colors.surface.primary.value
    val surfaceHigh = colors.surface.secondary.value

    val text = colors.text.default.value
    val textSecondary = colors.text.secondary.value
    val textTertiary = colors.text.tertiary.value
    val textInverse = colors.text.inverse.value

    val border = colors.border.intense.value
    val borderSubtle = colors.border.moderate.value

    val error = colors.text.error.value
    val errorSurface = colors.surface.error.value

    // Remembered because MaterialTheme treats every new instance as a change and recomposes all of its content
    return remember(colors) {
        ColorScheme(
            primary = brand,
            primaryDim = brandDim,
            primaryContainer = selection,
            onPrimary = onBrand,
            onPrimaryContainer = text,
            // Sushi has no second or third brand color, so these are its greys: scroll bar, card subtitle
            secondary = textSecondary,
            secondaryDim = textTertiary,
            secondaryContainer = surfaceHigh,
            onSecondary = textInverse,
            onSecondaryContainer = text,
            tertiary = textSecondary,
            tertiaryDim = textTertiary,
            tertiaryContainer = surfaceHigh,
            onTertiary = textInverse,
            onTertiaryContainer = text,
            surfaceContainerLow = surfaceLow,
            surfaceContainer = surface,
            surfaceContainerHigh = surfaceHigh,
            onSurface = text,
            onSurfaceVariant = textSecondary,
            outline = border,
            outlineVariant = borderSubtle,
            background = background,
            onBackground = text,
            error = error,
            errorDim = error,
            errorContainer = errorSurface,
            onError = textInverse,
            onErrorContainer = text
        )
    }
}
