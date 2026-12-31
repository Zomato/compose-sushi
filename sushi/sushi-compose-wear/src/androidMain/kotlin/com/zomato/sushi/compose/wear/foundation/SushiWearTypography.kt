package com.zomato.sushi.compose.wear.foundation

import androidx.compose.ui.text.TextStyle
import androidx.wear.compose.foundation.CurvedTextStyle
import androidx.wear.compose.material3.Typography
import com.zomato.sushi.compose.foundation.OkraFontFamily
import com.zomato.sushi.compose.foundation.SushiTypography
import com.zomato.sushi.compose.foundation.sushiTypography

internal val SushiWearTypography: SushiTypography = sushiTypography()

/**
 * The Sushi text styles as the text roles that Wear's Material 3 components read.
 *
 * The large display and number styles have no Sushi size, so they keep Wear's sizes and only take the Sushi font.
 * `Typography(defaultFontFamily = …)` can't do that: Wear's own styles already name a font, so it changes nothing.
 */
internal val WearMaterialTypography: Typography = Typography().run {
    val sushi = SushiWearTypography
    copy(
        // Text along the screen's edge, such as the clock
        arcLarge = arcLarge.withSushiFont(),
        arcMedium = arcMedium.withSushiFont(),
        arcSmall = arcSmall.withSushiFont(),
        displayLarge = displayLarge.withSushiFont(),
        displayMedium = displayMedium.withSushiFont(),
        displaySmall = displaySmall.withSushiFont(),
        // Headers
        titleLarge = titleLarge.merge(sushi.semiBold500),
        titleMedium = titleMedium.merge(sushi.semiBold400),
        titleSmall = titleSmall.merge(sushi.semiBold300),
        // Buttons: large, normal, and the compact button and second line
        labelLarge = labelLarge.merge(sushi.medium600),
        labelMedium = labelMedium.merge(sushi.medium400),
        labelSmall = labelSmall.merge(sushi.medium200),
        bodyLarge = bodyLarge.merge(sushi.regular400),
        bodyMedium = bodyMedium.merge(sushi.regular300),
        bodySmall = bodySmall.merge(sushi.regular200),
        bodyExtraSmall = bodyExtraSmall.merge(sushi.regular050),
        numeralExtraLarge = numeralExtraLarge.withSushiFont(),
        numeralLarge = numeralLarge.withSushiFont(),
        numeralMedium = numeralMedium.withSushiFont(),
        numeralSmall = numeralSmall.withSushiFont(),
        numeralExtraSmall = numeralExtraSmall.withSushiFont()
    )
}

private fun TextStyle.withSushiFont(): TextStyle = copy(fontFamily = OkraFontFamily)

private fun CurvedTextStyle.withSushiFont(): CurvedTextStyle = copy(fontFamily = OkraFontFamily)
