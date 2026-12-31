package com.zomato.sushi.compose.foundation

import androidx.compose.foundation.LocalIndication
import androidx.compose.foundation.text.selection.LocalTextSelectionColors
import androidx.compose.foundation.text.selection.TextSelectionColors
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.Dp
import com.zomato.sushi.compose.atoms.icon.SushiDefaultIconSet

/**
 * Creates a SushiDimension instance with the provided spacing and corner radius or defaults.
 * 
 * This function allows for customization of the dimension system used throughout the Sushi design system.
 * It takes in a spacing configuration and a corner radius, returning a fully configured SushiDimension instance.
 *
 * @param spacing Spacing configuration for the dimension system
 * @param cornerRadius Standard corner radius for rounded shapes
 * @return A configured SushiDimension instance
 */
fun sushiDimension(
    spacing: SushiDimension.Spacing = SushiDimension.Spacing(),
    cornerRadius: Dp = SushiCornerRadius
): SushiDimension = SushiDimension(
    spacing = spacing,
    cornerRadius = cornerRadius
)

// Created once: MaterialTheme treats every new instance as a change and recomposes all of its content.
private val MaterialLightColorScheme = lightColorScheme()
private val MaterialDarkColorScheme = darkColorScheme()

/**
 * Returns the Material colors that match the given Sushi color scheme type.
 */
private fun defaultMaterialColorScheme(type: SushiColorSchemeType): ColorScheme = when (type) {
    SushiColorSchemeType.Light -> MaterialLightColorScheme
    SushiColorSchemeType.Dark -> MaterialDarkColorScheme
}

/**
 * Composable function that provides Sushi theming to its content.
 * 
 * This function sets up Sushi-specific theming (for Sushi design system components).
 * It supplies the Sushi values through [SushiThemeProvider] and adds Material 3 on top.
 * It allows customization of colors, typography, dimensions, and other theme attributes.
 *
 * @param colorScheme Color scheme to apply to the content
 * @param typography Typography configuration to apply to the content
 * @param dimens Dimension system to apply to the content
 * @param fontSizeMultiplier Function to scale font sizes
 * @param colorTokenMapper Function to map color tokens to ColorSpec values
 * @param iconFontFamily FontFamily used to render icon glyphs; override when using a custom icon font
 * @param defaultIconSet Icon codepoint mappings used by Sushi components; override when custom icon font codepoints differ from Wasabi
 * @param materialColorScheme Colors for the Material components inside [content]; light or dark to match [colorScheme] by default, not inherited from an outer [SushiTheme]
 * @param materialTypography Text styles for the Material components inside [content]
 * @param content Content to which the theming will be applied
 *
 * @author gupta.anirudh@zomato.com
 */
@Composable
fun SushiTheme(
    colorScheme: SushiColorScheme = SushiTheme.colors,
    typography: SushiTypography = SushiTheme.typography,
    dimens: SushiDimension = SushiTheme.dimens,
    fontSizeMultiplier: SushiFontSizeMultiplier = SushiTheme.fontSizeMultiplier,
    colorTokenMapper: SushiColorTokenMapper = SushiTheme.colorTokenMapper,
    iconFontFamily: FontFamily = SushiTheme.iconTypography,
    defaultIconSet: SushiDefaultIconSet = SushiTheme.defaultIconSet,
    materialColorScheme: ColorScheme = defaultMaterialColorScheme(colorScheme.schemeType),
    materialTypography: Typography = MaterialTypography,
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = materialColorScheme,
        shapes = MaterialTheme.shapes,
        typography = materialTypography
    ) {
        val textSelectionColors = TextSelectionColors(
            handleColor = colorScheme.theme.v500.value,
            backgroundColor = colorScheme.theme.v200.value
        )
        CompositionLocalProvider(
            LocalIndication provides noIndication(),
            LocalTextSelectionColors provides textSelectionColors
        ) {
            SushiThemeProvider(
                colorScheme = colorScheme,
                typography = typography,
                dimens = dimens,
                fontSizeMultiplier = fontSizeMultiplier,
                colorTokenMapper = colorTokenMapper,
                iconFontFamily = iconFontFamily,
                defaultIconSet = defaultIconSet,
                content = content
            )
        }
    }
}
