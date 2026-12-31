package com.zomato.sushi.compose.foundation

import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import com.zomato.sushi.core.R

/**
 * Defines the Okra font family used as the primary typeface in the Sushi design system.
 *
 * @author gupta.anirudh@zomato.com
 */
actual val OkraFontFamily: FontFamily = FontFamily(
    Font(R.font.okra_thin, FontWeight(50)),
    Font(R.font.okra_thin, FontWeight.W100),
    Font(R.font.okra_extralight, FontWeight.W200),
    Font(R.font.okra_light, FontWeight.W300),
    Font(R.font.okra_regular, FontWeight.W400),
    Font(R.font.okra_regular, FontWeight.W500),
    Font(R.font.okra_medium, FontWeight.W600),
    Font(R.font.okra_semibold, FontWeight.W700),
    Font(R.font.okra_bold, FontWeight.W800),
    Font(R.font.okra_bold, FontWeight.W900)
)

/**
 * Defines the Wasabicons font family used for icons in the Sushi design system.
 *
 * This custom icon font allows rendering vector icons as text characters,
 * enabling efficient icon display with color and size control through text styling.
 */
actual val WasabiFontFamily = FontFamily(
    Font(R.font.wasabicons)
)
