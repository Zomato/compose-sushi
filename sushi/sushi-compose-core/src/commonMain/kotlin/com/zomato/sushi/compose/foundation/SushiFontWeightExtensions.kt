package com.zomato.sushi.compose.foundation

import androidx.compose.ui.text.font.FontWeight

/**
 * Extension function to convert a SushiFontWeight to a Compose FontWeight.
 *
 * @return FontWeight corresponding to this SushiFontWeight
 */
internal inline fun SushiFontWeight.fontWeight(): FontWeight = FontWeight(this.weight)
