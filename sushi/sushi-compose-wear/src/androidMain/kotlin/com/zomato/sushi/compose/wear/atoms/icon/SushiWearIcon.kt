package com.zomato.sushi.compose.wear.atoms.icon

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.role
import androidx.compose.ui.text.PlatformTextStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.LineHeightStyle
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.em
import androidx.wear.compose.material3.FilledIconButton
import androidx.wear.compose.material3.Text
import com.zomato.sushi.compose.atoms.color.ColorSpec
import com.zomato.sushi.compose.atoms.icon.IconSizeSpec
import com.zomato.sushi.compose.atoms.icon.SushiIconCode
import com.zomato.sushi.compose.atoms.icon.SushiIconCodes
import com.zomato.sushi.compose.atoms.icon.SushiIconSize
import com.zomato.sushi.compose.atoms.icon.asIconSizeSpec
import com.zomato.sushi.compose.foundation.SushiTheme
import com.zomato.sushi.compose.wear.internal.SushiWearPreview

/**
 * An icon of Sushi's icon font, for Wear OS. Shows nothing if [code] isn't a valid icon code.
 *
 * @param code The icon to show
 * @param size The size. A [SushiIconSize] grows with the user's text size, a size in dp doesn't
 * @param contentDescription What a screen reader says, or null for an icon that only decorates
 * @param modifier The modifier to be applied to the icon
 * @param color The color, or null for the one of the component around it
 */
@Composable
fun SushiWearIcon(
    code: SushiIconCode,
    size: IconSizeSpec,
    contentDescription: String?,
    modifier: Modifier = Modifier,
    color: ColorSpec? = null
) {
    val icon = code.parsedValue ?: return
    Text(
        text = icon,
        // The icon is a character without a meaning, so a screen reader must not read it out
        modifier = modifier.clearAndSetSemantics {
            if (contentDescription != null) {
                this.contentDescription = contentDescription
                role = Role.Image
            }
        },
        color = color?.value ?: Color.Unspecified,
        overflow = TextOverflow.Visible,
        softWrap = false,
        maxLines = 1,
        style = IconTextStyle.copy(fontSize = size.size, fontFamily = SushiTheme.iconTypography)
    )
}

/** Makes the icon exactly as high as its size, without the space that a line of text has above and below. */
private val IconTextStyle = TextStyle(
    lineHeight = 1.em,
    lineHeightStyle = LineHeightStyle(
        alignment = LineHeightStyle.Alignment.Center,
        trim = LineHeightStyle.Trim.None
    ),
    platformStyle = PlatformTextStyle(includeFontPadding = false)
)

@SushiWearPreview
@Composable
private fun SushiWearIconPreview() {
    SushiWearPreview {
        Row(
            modifier = Modifier.fillMaxSize(),
            horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterHorizontally),
            verticalAlignment = Alignment.CenterVertically
        ) {
            SushiWearIcon(SushiIconCodes.IconDelivery, SushiIconSize.Size500, contentDescription = null)
            SushiWearIcon(
                code = SushiIconCodes.IconDelivery,
                size = 26.dp.asIconSizeSpec(),
                contentDescription = null,
                color = SushiTheme.colors.icon.brand
            )
            FilledIconButton(onClick = {}) {
                SushiWearIcon(SushiIconCodes.IconDelivery, 26.dp.asIconSizeSpec(), contentDescription = null)
            }
        }
    }
}
