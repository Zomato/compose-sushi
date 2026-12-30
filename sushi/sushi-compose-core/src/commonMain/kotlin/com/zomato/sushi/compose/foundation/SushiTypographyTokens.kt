@file:OptIn(InternalSushiApi::class)

package com.zomato.sushi.compose.foundation

import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.em

/**
 * Defines the standard text style tokens used throughout the Sushi design system.
 *
 * This object contains predefined TextStyle constants that combine font size, weight,
 * family, line height, and letter spacing to create a comprehensive typography system.
 * The styles follow a consistent naming convention of [FontWeight][FontSize].
 *
 * @author gupta.anirudh@zomato.com
 */
internal object SushiTypographyTokens {
    val Light050: TextStyle = TextStyle(fontSize = SushiTextSize050, fontWeight = SushiFontWeight.Light.fontWeight(), fontFamily = OkraFontFamily, lineHeight = 1.2.em, letterSpacing = 0.00.em)
    val Light100: TextStyle = TextStyle(fontSize = SushiTextSize100, fontWeight = SushiFontWeight.Light.fontWeight(), fontFamily = OkraFontFamily, lineHeight = 1.2.em, letterSpacing = 0.00.em)
    val Light200: TextStyle = TextStyle(fontSize = SushiTextSize200, fontWeight = SushiFontWeight.Light.fontWeight(), fontFamily = OkraFontFamily, lineHeight = 1.2.em, letterSpacing = 0.00.em)
    val Light300: TextStyle = TextStyle(fontSize = SushiTextSize300, fontWeight = SushiFontWeight.Light.fontWeight(), fontFamily = OkraFontFamily, lineHeight = 1.2.em, letterSpacing = 0.00.em)
    val Light400: TextStyle = TextStyle(fontSize = SushiTextSize400, fontWeight = SushiFontWeight.Light.fontWeight(), fontFamily = OkraFontFamily, lineHeight = 1.2.em, letterSpacing = 0.00.em)
    val Light500: TextStyle = TextStyle(fontSize = SushiTextSize500, fontWeight = SushiFontWeight.Light.fontWeight(), fontFamily = OkraFontFamily, lineHeight = 1.2.em, letterSpacing = 0.00.em)
    val Light600: TextStyle = TextStyle(fontSize = SushiTextSize600, fontWeight = SushiFontWeight.Light.fontWeight(), fontFamily = OkraFontFamily, lineHeight = 1.2.em, letterSpacing = 0.00.em)
    val Light700: TextStyle = TextStyle(fontSize = SushiTextSize700, fontWeight = SushiFontWeight.Light.fontWeight(), fontFamily = OkraFontFamily, lineHeight = 1.2.em, letterSpacing = 0.00.em)
    val Light800: TextStyle = TextStyle(fontSize = SushiTextSize800, fontWeight = SushiFontWeight.Light.fontWeight(), fontFamily = OkraFontFamily, lineHeight = 1.2.em, letterSpacing = 0.00.em)
    val Light900: TextStyle = TextStyle(fontSize = SushiTextSize900, fontWeight = SushiFontWeight.Light.fontWeight(), fontFamily = OkraFontFamily, lineHeight = 1.2.em, letterSpacing = 0.00.em)
    val Regular050: TextStyle = TextStyle(fontSize = SushiTextSize050, fontWeight = SushiFontWeight.Regular.fontWeight(), fontFamily = OkraFontFamily, lineHeight = 1.2.em, letterSpacing = 0.00.em)
    val Regular100: TextStyle = TextStyle(fontSize = SushiTextSize100, fontWeight = SushiFontWeight.Regular.fontWeight(), fontFamily = OkraFontFamily, lineHeight = 1.2.em, letterSpacing = 0.00.em)
    val Regular200: TextStyle = TextStyle(fontSize = SushiTextSize200, fontWeight = SushiFontWeight.Regular.fontWeight(), fontFamily = OkraFontFamily, lineHeight = 1.2.em, letterSpacing = 0.00.em)
    val Regular300: TextStyle = TextStyle(fontSize = SushiTextSize300, fontWeight = SushiFontWeight.Regular.fontWeight(), fontFamily = OkraFontFamily, lineHeight = 1.2.em, letterSpacing = 0.00.em)
    val Regular400: TextStyle = TextStyle(fontSize = SushiTextSize400, fontWeight = SushiFontWeight.Regular.fontWeight(), fontFamily = OkraFontFamily, lineHeight = 1.2.em, letterSpacing = 0.00.em)
    val Regular500: TextStyle = TextStyle(fontSize = SushiTextSize500, fontWeight = SushiFontWeight.Regular.fontWeight(), fontFamily = OkraFontFamily, lineHeight = 1.2.em, letterSpacing = 0.00.em)
    val Regular600: TextStyle = TextStyle(fontSize = SushiTextSize600, fontWeight = SushiFontWeight.Regular.fontWeight(), fontFamily = OkraFontFamily, lineHeight = 1.2.em, letterSpacing = 0.00.em)
    val Regular700: TextStyle = TextStyle(fontSize = SushiTextSize700, fontWeight = SushiFontWeight.Regular.fontWeight(), fontFamily = OkraFontFamily, lineHeight = 1.2.em, letterSpacing = 0.00.em)
    val Regular800: TextStyle = TextStyle(fontSize = SushiTextSize800, fontWeight = SushiFontWeight.Regular.fontWeight(), fontFamily = OkraFontFamily, lineHeight = 1.2.em, letterSpacing = 0.00.em)
    val Regular900: TextStyle = TextStyle(fontSize = SushiTextSize900, fontWeight = SushiFontWeight.Regular.fontWeight(), fontFamily = OkraFontFamily, lineHeight = 1.2.em, letterSpacing = 0.00.em)
    val Medium050: TextStyle = TextStyle(fontSize = SushiTextSize050, fontWeight = SushiFontWeight.Medium.fontWeight(), fontFamily = OkraFontFamily, lineHeight = 1.2.em, letterSpacing = 0.00.em)
    val Medium100: TextStyle = TextStyle(fontSize = SushiTextSize100, fontWeight = SushiFontWeight.Medium.fontWeight(), fontFamily = OkraFontFamily, lineHeight = 1.2.em, letterSpacing = 0.00.em)
    val Medium200: TextStyle = TextStyle(fontSize = SushiTextSize200, fontWeight = SushiFontWeight.Medium.fontWeight(), fontFamily = OkraFontFamily, lineHeight = 1.2.em, letterSpacing = 0.00.em)
    val Medium300: TextStyle = TextStyle(fontSize = SushiTextSize300, fontWeight = SushiFontWeight.Medium.fontWeight(), fontFamily = OkraFontFamily, lineHeight = 1.2.em, letterSpacing = 0.00.em)
    val Medium400: TextStyle = TextStyle(fontSize = SushiTextSize400, fontWeight = SushiFontWeight.Medium.fontWeight(), fontFamily = OkraFontFamily, lineHeight = 1.2.em, letterSpacing = 0.00.em)
    val Medium500: TextStyle = TextStyle(fontSize = SushiTextSize500, fontWeight = SushiFontWeight.Medium.fontWeight(), fontFamily = OkraFontFamily, lineHeight = 1.2.em, letterSpacing = 0.00.em)
    val Medium600: TextStyle = TextStyle(fontSize = SushiTextSize600, fontWeight = SushiFontWeight.Medium.fontWeight(), fontFamily = OkraFontFamily, lineHeight = 1.2.em, letterSpacing = 0.00.em)
    val Medium700: TextStyle = TextStyle(fontSize = SushiTextSize700, fontWeight = SushiFontWeight.Medium.fontWeight(), fontFamily = OkraFontFamily, lineHeight = 1.2.em, letterSpacing = 0.00.em)
    val Medium800: TextStyle = TextStyle(fontSize = SushiTextSize800, fontWeight = SushiFontWeight.Medium.fontWeight(), fontFamily = OkraFontFamily, lineHeight = 1.2.em, letterSpacing = 0.00.em)
    val Medium900: TextStyle = TextStyle(fontSize = SushiTextSize900, fontWeight = SushiFontWeight.Medium.fontWeight(), fontFamily = OkraFontFamily, lineHeight = 1.2.em, letterSpacing = 0.00.em)
    val SemiBold050: TextStyle = TextStyle(fontSize = SushiTextSize050, fontWeight = SushiFontWeight.SemiBold.fontWeight(), fontFamily = OkraFontFamily, lineHeight = 1.2.em, letterSpacing = 0.00.em)
    val SemiBold100: TextStyle = TextStyle(fontSize = SushiTextSize100, fontWeight = SushiFontWeight.SemiBold.fontWeight(), fontFamily = OkraFontFamily, lineHeight = 1.2.em, letterSpacing = 0.00.em)
    val SemiBold200: TextStyle = TextStyle(fontSize = SushiTextSize200, fontWeight = SushiFontWeight.SemiBold.fontWeight(), fontFamily = OkraFontFamily, lineHeight = 1.2.em, letterSpacing = 0.00.em)
    val SemiBold300: TextStyle = TextStyle(fontSize = SushiTextSize300, fontWeight = SushiFontWeight.SemiBold.fontWeight(), fontFamily = OkraFontFamily, lineHeight = 1.2.em, letterSpacing = 0.00.em)
    val SemiBold400: TextStyle = TextStyle(fontSize = SushiTextSize400, fontWeight = SushiFontWeight.SemiBold.fontWeight(), fontFamily = OkraFontFamily, lineHeight = 1.2.em, letterSpacing = 0.00.em)
    val SemiBold500: TextStyle = TextStyle(fontSize = SushiTextSize500, fontWeight = SushiFontWeight.SemiBold.fontWeight(), fontFamily = OkraFontFamily, lineHeight = 1.2.em, letterSpacing = 0.00.em)
    val SemiBold600: TextStyle = TextStyle(fontSize = SushiTextSize600, fontWeight = SushiFontWeight.SemiBold.fontWeight(), fontFamily = OkraFontFamily, lineHeight = 1.2.em, letterSpacing = 0.00.em)
    val SemiBold700: TextStyle = TextStyle(fontSize = SushiTextSize700, fontWeight = SushiFontWeight.SemiBold.fontWeight(), fontFamily = OkraFontFamily, lineHeight = 1.2.em, letterSpacing = 0.00.em)
    val SemiBold800: TextStyle = TextStyle(fontSize = SushiTextSize800, fontWeight = SushiFontWeight.SemiBold.fontWeight(), fontFamily = OkraFontFamily, lineHeight = 1.2.em, letterSpacing = 0.00.em)
    val SemiBold900: TextStyle = TextStyle(fontSize = SushiTextSize900, fontWeight = SushiFontWeight.SemiBold.fontWeight(), fontFamily = OkraFontFamily, lineHeight = 1.2.em, letterSpacing = 0.00.em)
    val Bold050: TextStyle = TextStyle(fontSize = SushiTextSize050, fontWeight = SushiFontWeight.Bold.fontWeight(), fontFamily = OkraFontFamily, lineHeight = 1.2.em, letterSpacing = 0.00.em)
    val Bold100: TextStyle = TextStyle(fontSize = SushiTextSize100, fontWeight = SushiFontWeight.Bold.fontWeight(), fontFamily = OkraFontFamily, lineHeight = 1.2.em, letterSpacing = 0.00.em)
    val Bold200: TextStyle = TextStyle(fontSize = SushiTextSize200, fontWeight = SushiFontWeight.Bold.fontWeight(), fontFamily = OkraFontFamily, lineHeight = 1.2.em, letterSpacing = 0.00.em)
    val Bold300: TextStyle = TextStyle(fontSize = SushiTextSize300, fontWeight = SushiFontWeight.Bold.fontWeight(), fontFamily = OkraFontFamily, lineHeight = 1.2.em, letterSpacing = 0.00.em)
    val Bold400: TextStyle = TextStyle(fontSize = SushiTextSize400, fontWeight = SushiFontWeight.Bold.fontWeight(), fontFamily = OkraFontFamily, lineHeight = 1.2.em, letterSpacing = 0.00.em)
    val Bold500: TextStyle = TextStyle(fontSize = SushiTextSize500, fontWeight = SushiFontWeight.Bold.fontWeight(), fontFamily = OkraFontFamily, lineHeight = 1.2.em, letterSpacing = 0.00.em)
    val Bold600: TextStyle = TextStyle(fontSize = SushiTextSize600, fontWeight = SushiFontWeight.Bold.fontWeight(), fontFamily = OkraFontFamily, lineHeight = 1.2.em, letterSpacing = 0.00.em)
    val Bold700: TextStyle = TextStyle(fontSize = SushiTextSize700, fontWeight = SushiFontWeight.Bold.fontWeight(), fontFamily = OkraFontFamily, lineHeight = 1.2.em, letterSpacing = 0.00.em)
    val Bold800: TextStyle = TextStyle(fontSize = SushiTextSize800, fontWeight = SushiFontWeight.Bold.fontWeight(), fontFamily = OkraFontFamily, lineHeight = 1.2.em, letterSpacing = 0.00.em)
    val Bold900: TextStyle = TextStyle(fontSize = SushiTextSize900, fontWeight = SushiFontWeight.Bold.fontWeight(), fontFamily = OkraFontFamily, lineHeight = 1.2.em, letterSpacing = 0.00.em)
    val ExtraBold050: TextStyle = TextStyle(fontSize = SushiTextSize050, fontWeight = SushiFontWeight.ExtraBold.fontWeight(), fontFamily = OkraFontFamily, lineHeight = 1.2.em, letterSpacing = 0.00.em)
    val ExtraBold100: TextStyle = TextStyle(fontSize = SushiTextSize100, fontWeight = SushiFontWeight.ExtraBold.fontWeight(), fontFamily = OkraFontFamily, lineHeight = 1.2.em, letterSpacing = 0.00.em)
    val ExtraBold200: TextStyle = TextStyle(fontSize = SushiTextSize200, fontWeight = SushiFontWeight.ExtraBold.fontWeight(), fontFamily = OkraFontFamily, lineHeight = 1.2.em, letterSpacing = 0.00.em)
    val ExtraBold300: TextStyle = TextStyle(fontSize = SushiTextSize300, fontWeight = SushiFontWeight.ExtraBold.fontWeight(), fontFamily = OkraFontFamily, lineHeight = 1.2.em, letterSpacing = 0.00.em)
    val ExtraBold400: TextStyle = TextStyle(fontSize = SushiTextSize400, fontWeight = SushiFontWeight.ExtraBold.fontWeight(), fontFamily = OkraFontFamily, lineHeight = 1.2.em, letterSpacing = 0.00.em)
    val ExtraBold500: TextStyle = TextStyle(fontSize = SushiTextSize500, fontWeight = SushiFontWeight.ExtraBold.fontWeight(), fontFamily = OkraFontFamily, lineHeight = 1.2.em, letterSpacing = 0.00.em)
    val ExtraBold600: TextStyle = TextStyle(fontSize = SushiTextSize600, fontWeight = SushiFontWeight.ExtraBold.fontWeight(), fontFamily = OkraFontFamily, lineHeight = 1.2.em, letterSpacing = 0.00.em)
    val ExtraBold700: TextStyle = TextStyle(fontSize = SushiTextSize700, fontWeight = SushiFontWeight.ExtraBold.fontWeight(), fontFamily = OkraFontFamily, lineHeight = 1.2.em, letterSpacing = 0.00.em)
    val ExtraBold800: TextStyle = TextStyle(fontSize = SushiTextSize800, fontWeight = SushiFontWeight.ExtraBold.fontWeight(), fontFamily = OkraFontFamily, lineHeight = 1.2.em, letterSpacing = 0.00.em)
    val ExtraBold900: TextStyle = TextStyle(fontSize = SushiTextSize900, fontWeight = SushiFontWeight.ExtraBold.fontWeight(), fontFamily = OkraFontFamily, lineHeight = 1.2.em, letterSpacing = 0.00.em)
}

internal fun TextStyle.with(
    fontFamily: FontFamily
): TextStyle {
    return when {
        this.fontFamily != fontFamily -> this.copy(fontFamily = fontFamily)
        else -> this
    }
}