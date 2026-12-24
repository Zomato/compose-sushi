@file:Suppress("ComposeCompositionLocalUsage")

package com.zomato.sushi.compose.foundation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.TextUnit
import com.zomato.sushi.compose.atoms.color.ColorSpec
import com.zomato.sushi.compose.atoms.color.asColorSpec
import com.zomato.sushi.compose.atoms.icon.SushiDefaultIconSet
import com.zomato.sushi.compose.foundation.colorscheme.sushiDefaultLightColorScheme
import com.zomato.sushi.core.SushiColorToken

/**
 * Function type that maps color tokens to ColorSpec values
 *
 * @author gupta.anirudh@zomato.com
 */
typealias SushiColorTokenMapper = (colorToken: SushiColorToken) -> ColorSpec

/** Function type that applies font size scaling */
typealias SushiFontSizeMultiplier = (TextUnit) -> TextUnit

/**
 * Provides the current Sushi color scheme.
 */
internal val LocalSushiColorScheme = staticCompositionLocalOf<SushiColorScheme> { sushiDefaultLightColorScheme() }

/**
 * Provides the current Sushi typography.
 */
internal val LocalSushiTypography = staticCompositionLocalOf<SushiTypography> { sushiTypography() }

/**
 * Provides the current Sushi dimension system.
 */
internal val LocalSushiDimension = staticCompositionLocalOf<SushiDimension> { SushiDimension() }

/**
 * Provides the current font size multiplier.
 */
internal val LocalSushiFontSizeMultiplier = staticCompositionLocalOf<SushiFontSizeMultiplier> { { it } }

/**
 * Provides the font family that will be used to render icons
 */
internal val LocalSushiIconFontFamily = staticCompositionLocalOf<FontFamily> {
    WasabiFontFamily
}

/**
 * Provides the current color token mapper.
 */
internal val LocalSushiColorTokenMapper = staticCompositionLocalOf<SushiColorTokenMapper> {
    { SushiUnspecified.asColorSpec() }
}

/**
 * Provides the internal icon set used by Sushi components.
 */
internal val SushiDefaultIcons = staticCompositionLocalOf { SushiDefaultIconSet() }

/**
 * Provides access to the current theme properties in the Sushi design system.
 * 
 * The SushiTheme object serves as a gateway to access colors, typography, dimensions, and other theming properties throughout the application.
 * It uses CompositionLocal under the hood to provide theme values based on the current composition hierarchy.
 *
 * @author gupta.anirudh@zomato.com
 */
object SushiTheme {
    /**
     * Retrieves the current [SushiColorScheme] at the call site's position in the hierarchy.
     * 
     * This property provides access to the current color scheme, allowing components to adapt their appearance based on the active color scheme.
     */
    val colors: SushiColorScheme
        @Composable
        @ReadOnlyComposable
        get() = LocalSushiColorScheme.current

    /**
     * Retrieves the current [SushiTypography] at the call site's position in the hierarchy.
     * 
     * This property provides access to the current typography configuration, enabling consistent typography across the application.
     */
    val typography: SushiTypography
        @Composable
        @ReadOnlyComposable
        get() = LocalSushiTypography.current


    /**
     * Retrieves the current [SushiTypography] at the call site's position in the hierarchy.
     *
     * This property provides access to the current typography configuration, enabling consistent typography across the application.
     */
    val iconTypography: FontFamily
        @Composable
        @ReadOnlyComposable
        get() = LocalSushiIconFontFamily.current

    /**
     * Retrieves the current [SushiDimension] at the call site's position in the hierarchy.
     * 
     * This property provides access to the current dimension system, which defines standard spacing and corner radius values for the application.
     */
    val dimens: SushiDimension
        @Composable
        @ReadOnlyComposable
        get() = LocalSushiDimension.current

    /**
     * Retrieves the current font size multiplier at the call site's position in the hierarchy.
     * 
     * This property provides access to the current font size multiplier, which is applied on top of the platform's font scaling logic.
     */
    val fontSizeMultiplier: SushiFontSizeMultiplier
        @Composable
        @ReadOnlyComposable
        get() = LocalSushiFontSizeMultiplier.current

    /**
     * Retrieves the current [SushiColorTokenMapper] at the call site's position in the hierarchy.
     * 
     * This property provides access to the current color token mapper, which maps color tokens to ColorSpec values.
     */
    val colorTokenMapper: SushiColorTokenMapper
        @Composable
        @ReadOnlyComposable
        get() = LocalSushiColorTokenMapper.current

    /**
     * Retrieves the current [SushiDefaultIconSet] at the call site's position in the hierarchy.
     *
     * This property provides access to the current icon set, which defines the icon codepoints
     * used internally by Sushi components. Override via [SushiTheme] to remap icons when using
     * a custom icon font whose codepoints differ from Wasabi.
     */
    val defaultIconSet: SushiDefaultIconSet
        @Composable
        @ReadOnlyComposable
        get() = SushiDefaultIcons.current

}

/**
 * Retrieves if dark mode is enabled at the call site's position in the hierarchy.
 * 
 * This property provides a way to check if dark mode is currently enabled, allowing components to adapt their appearance accordingly.
 */
val SushiTheme.isDarkMode: Boolean
    @Composable
    @ReadOnlyComposable
    get() = SushiTheme.colorSchemeType == SushiColorSchemeType.Dark

/**
 * Retrieves the current SushiColorSchemeType at the call site's position in the hierarchy.
 * 
 * This property provides access to the current color scheme type, which differentiates between light and dark mode color schemes.
 */
val SushiTheme.colorSchemeType: SushiColorSchemeType
    @Composable
    @ReadOnlyComposable
    get() = SushiTheme.colors.schemeType

/**
 * Supplies the Sushi theme values that [SushiTheme] reads, without any Material library.
 *
 * It is the base for the theme of each component library, which wraps it and adds its own Material theme.
 * Apps should use that library's theme instead, such as `SushiTheme()` on the phone.
 *
 * @param colorScheme Color scheme to apply to the content
 * @param typography Typography configuration to apply to the content
 * @param dimens Dimension system to apply to the content
 * @param fontSizeMultiplier Function to scale font sizes
 * @param colorTokenMapper Function to map color tokens to ColorSpec values
 * @param iconFontFamily FontFamily used to render icon glyphs
 * @param defaultIconSet Icon codepoint mappings used by Sushi components
 * @param content Content to which the theme values will be supplied
 */
@Composable
fun SushiThemeProvider(
    colorScheme: SushiColorScheme = SushiTheme.colors,
    typography: SushiTypography = SushiTheme.typography,
    dimens: SushiDimension = SushiTheme.dimens,
    fontSizeMultiplier: SushiFontSizeMultiplier = SushiTheme.fontSizeMultiplier,
    colorTokenMapper: SushiColorTokenMapper = SushiTheme.colorTokenMapper,
    iconFontFamily: FontFamily = SushiTheme.iconTypography,
    defaultIconSet: SushiDefaultIconSet = SushiTheme.defaultIconSet,
    content: @Composable () -> Unit
) {
    CompositionLocalProvider(
        LocalSushiColorScheme provides colorScheme,
        LocalSushiTypography provides typography,
        LocalSushiDimension provides dimens,
        LocalSushiFontSizeMultiplier provides fontSizeMultiplier,
        LocalSushiColorTokenMapper provides colorTokenMapper,
        LocalSushiIconFontFamily provides iconFontFamily,
        SushiDefaultIcons provides defaultIconSet,
        content = content
    )
}
