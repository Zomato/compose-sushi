package com.zomato.sushi.compose.foundation

import androidx.compose.material3.Typography

/**
 * Default Material Typography with Okra font family applied to all text styles.
 *
 * This ensures that standard Material components will use the Sushi design system's
 * primary font family while maintaining Material's typography scale.
 */
internal val MaterialTypography: Typography = Typography().let {
    it.copy(
        displayLarge = it.displayLarge.copy(fontFamily = OkraFontFamily),
        displayMedium = it.displayMedium.copy(fontFamily = OkraFontFamily),
        displaySmall = it.displaySmall.copy(fontFamily = OkraFontFamily),
        headlineLarge = it.headlineLarge.copy(fontFamily = OkraFontFamily),
        headlineMedium = it.headlineMedium.copy(fontFamily = OkraFontFamily),
        headlineSmall = it.headlineSmall.copy(fontFamily = OkraFontFamily),
        titleLarge = it.titleLarge.copy(fontFamily = OkraFontFamily),
        titleMedium = it.titleMedium.copy(fontFamily = OkraFontFamily),
        titleSmall = it.titleSmall.copy(fontFamily = OkraFontFamily),
        bodyLarge = it.bodyLarge.copy(fontFamily = OkraFontFamily),
        bodyMedium = it.bodyMedium.copy(fontFamily = OkraFontFamily),
        bodySmall = it.bodySmall.copy(fontFamily = OkraFontFamily),
        labelLarge = it.labelLarge.copy(fontFamily = OkraFontFamily),
        labelMedium = it.labelMedium.copy(fontFamily = OkraFontFamily),
        labelSmall = it.labelSmall.copy(fontFamily = OkraFontFamily)
    )
}
