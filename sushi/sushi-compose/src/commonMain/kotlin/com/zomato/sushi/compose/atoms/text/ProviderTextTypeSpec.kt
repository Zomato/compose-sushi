package com.zomato.sushi.compose.atoms.text

import androidx.compose.runtime.Composable
import androidx.compose.runtime.Stable
import androidx.compose.ui.text.TextStyle
import kotlin.jvm.JvmInline

/**
 * @author gupta.anirudh@zomato.com
 */
@JvmInline
@Stable
private value class ProviderTextTypeSpec(
    val provider: @Composable () -> TextTypeSpec
) : TextTypeSpec {
    override val typeStyle: TextStyle
        @Composable @Stable get() {
            return provider().typeStyle
        }
}

/**
 * Creates a [TextTypeSpec] backed by a composable provider.
 *
 * This is useful when a [TextTypeSpec] is required in a non-composable context,
 * but its value depends on composable state, or when animating text size or color.
 *
 * @author gupta.anirudh@zomato.com
 */
fun textTypeSpec(provider: @Composable () -> TextTypeSpec): TextTypeSpec {
    return ProviderTextTypeSpec(provider)
}
