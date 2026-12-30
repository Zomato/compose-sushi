package com.zomato.sushi.compose.foundation

import androidx.compose.ui.text.font.FontWeight

/**
 * Extension function to convert a SushiFontWeight to a Compose FontWeight.
 *
 * @return FontWeight corresponding to this SushiFontWeight
 */
@InternalSushiApi
inline fun SushiFontWeight.fontWeight(): FontWeight = FontWeight(this.weight)
