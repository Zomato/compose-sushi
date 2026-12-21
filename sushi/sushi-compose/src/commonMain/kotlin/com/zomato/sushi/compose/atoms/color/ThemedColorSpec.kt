package com.zomato.sushi.compose.atoms.color

import androidx.compose.runtime.Composable
import androidx.compose.runtime.Stable
import androidx.compose.ui.graphics.Color
import com.zomato.sushi.compose.foundation.SushiColorSchemeType
import com.zomato.sushi.compose.foundation.SushiTheme
import com.zomato.sushi.compose.foundation.colorSchemeType

/**
 * A [ColorSpec] that is [light] in the light color scheme and [dark] in the dark one.
 *
 * Two of these built from equal specs are equal, unlike a provider [colorSpec], whose lambda makes
 * every instance unique; so props holding one compare equal when nothing changed.
 */
@Stable
private data class ThemedColorSpec(
    private val light: ColorSpec,
    private val dark: ColorSpec,
) : ColorSpec {

    override val value: Color
        @Composable @Stable get() {
            return when (SushiTheme.colorSchemeType) {
                SushiColorSchemeType.Light -> light.value
                SushiColorSchemeType.Dark -> dark.value
            }
        }
}

/**
 * Creates a [ColorSpec] that follows the current color scheme: [light] in the light one, [dark] in the dark one.
 *
 * Specs built from equal [light] and [dark] specs are equal, so a mapping run twice on the same data
 * gives props that compare equal.
 *
 * @param light The spec to use in the light color scheme
 * @param dark The spec to use in the dark color scheme
 * @return A ColorSpec that resolves by the current color scheme
 */
fun colorSpec(
    light: ColorSpec,
    dark: ColorSpec,
): ColorSpec {
    return ThemedColorSpec(light = light, dark = dark)
}
