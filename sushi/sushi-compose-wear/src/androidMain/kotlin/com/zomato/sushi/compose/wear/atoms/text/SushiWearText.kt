package com.zomato.sushi.compose.wear.atoms.text

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.wear.compose.material3.Button
import androidx.wear.compose.material3.LocalTextConfiguration
import androidx.wear.compose.material3.LocalTextStyle
import androidx.wear.compose.material3.Text
import com.zomato.sushi.compose.atoms.color.ColorSpec
import com.zomato.sushi.compose.atoms.icon.SushiIconCodes
import com.zomato.sushi.compose.atoms.icon.SushiIconSize
import com.zomato.sushi.compose.atoms.text.SushiTextType
import com.zomato.sushi.compose.atoms.text.TextTypeSpec
import com.zomato.sushi.compose.foundation.SushiTheme
import com.zomato.sushi.compose.markdown.LocalMarkdownParserProvider
import com.zomato.sushi.compose.markdown.MarkdownParserProps
import com.zomato.sushi.compose.wear.atoms.icon.SushiWearIcon
import com.zomato.sushi.compose.wear.internal.SushiWearPreview

/**
 * Text in the Sushi font, for Wear OS.
 *
 * What is left out comes from the component around it. A label in a red button is white and has the button's text
 * style, without setting either.
 *
 * @param text The text to show
 * @param modifier The modifier to be applied to the text, together with [prefix] and [suffix]
 * @param type The text style, or null for the one of the component around it
 * @param color The color, or null for the one of the component around it
 * @param isMarkdown Whether [text] holds Sushi's text markup, such as `~~₹299~~` or `{red-500|₹199}`. Text without
 * markup should leave this off, as a `*` or `_` in it would be read as markup
 * @param textAlign How the lines are aligned
 * @param maxLines The number of lines after which the text ends in an ellipsis
 * @param prefix Shown before the text, such as a [SushiWearIcon]
 * @param suffix Shown after the text, such as a [SushiWearIcon]
 */
@Composable
fun SushiWearText(
    text: String,
    modifier: Modifier = Modifier,
    type: TextTypeSpec? = null,
    color: ColorSpec? = null,
    isMarkdown: Boolean = false,
    textAlign: TextAlign? = LocalTextConfiguration.current.textAlign,
    maxLines: Int = LocalTextConfiguration.current.maxLines,
    prefix: (@Composable () -> Unit)? = null,
    suffix: (@Composable () -> Unit)? = null
) {
    if (prefix == null && suffix == null) {
        SushiWearTextImpl(text, type, color, isMarkdown, textAlign, maxLines, modifier)
    } else {
        Row(
            modifier = modifier,
            horizontalArrangement = Arrangement.spacedBy(SushiTheme.dimens.spacing.micro, textAlign.toHorizontalAlignment()),
            verticalAlignment = Alignment.CenterVertically
        ) {
            prefix?.invoke()
            // Takes what the prefix and suffix leave free, so that a long text never pushes the suffix out
            SushiWearTextImpl(text, type, color, isMarkdown, textAlign, maxLines, Modifier.weight(1f, fill = false))
            suffix?.invoke()
        }
    }
}

@Composable
private fun SushiWearTextImpl(
    text: String,
    type: TextTypeSpec?,
    color: ColorSpec?,
    isMarkdown: Boolean,
    textAlign: TextAlign?,
    maxLines: Int,
    modifier: Modifier = Modifier
) {
    Text(
        text = if (isMarkdown) {
            LocalMarkdownParserProvider.current.parse(text, MarkdownParserProps.default)
        } else {
            AnnotatedString(text)
        },
        modifier = modifier,
        color = color?.value ?: Color.Unspecified,
        textAlign = textAlign,
        overflow = TextOverflow.Ellipsis,
        maxLines = maxLines,
        style = LocalTextStyle.current.merge(type?.typeStyle)
    )
}

private fun TextAlign?.toHorizontalAlignment(): Alignment.Horizontal = when (this) {
    TextAlign.Center -> Alignment.CenterHorizontally
    TextAlign.End, TextAlign.Right -> Alignment.End
    else -> Alignment.Start
}

@SushiWearPreview
@Composable
private fun SushiWearTextPreview() {
    SushiWearPreview {
        Column(
            modifier = Modifier.fillMaxSize().padding(horizontal = 24.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp, Alignment.CenterVertically),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            SushiWearText(
                text = "A long title that ends after two lines, whatever follows",
                type = SushiTextType.SemiBold400,
                textAlign = TextAlign.Center,
                maxLines = 2
            )
            SushiWearText(
                text = "~~₹299~~ {green-500|<semibold-400|₹199>}",
                type = SushiTextType.Regular200,
                color = SushiTheme.colors.text.secondary,
                isMarkdown = true
            )
            Button(onClick = {}) {
                SushiWearText("In a button")
            }
        }
    }
}

@SushiWearPreview
@Composable
private fun SushiWearTextWithIconsPreview() {
    SushiWearPreview {
        Column(
            modifier = Modifier.fillMaxSize().padding(horizontal = 24.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp, Alignment.CenterVertically)
        ) {
            SushiWearText(
                text = "Centred",
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Center,
                suffix = { SushiWearIcon(SushiIconCodes.IconSingleTick, SushiIconSize.Size400, contentDescription = null) }
            )
            SushiWearText(
                text = "A long text leaves room for the icons",
                maxLines = 1,
                prefix = { SushiWearIcon(SushiIconCodes.IconDelivery, SushiIconSize.Size400, contentDescription = null) },
                suffix = { SushiWearIcon(SushiIconCodes.IconSingleTick, SushiIconSize.Size400, contentDescription = null) }
            )
        }
    }
}
