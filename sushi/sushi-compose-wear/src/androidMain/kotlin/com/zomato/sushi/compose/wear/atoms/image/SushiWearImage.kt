package com.zomato.sushi.compose.wear.atoms.image

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.painter.BrushPainter
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import com.zomato.sushi.compose.atoms.color.ColorSpec
import com.zomato.sushi.compose.foundation.SushiTheme
import com.zomato.sushi.compose.wear.internal.SushiWearPreview

/**
 * An image, for Wear OS.
 *
 * It draws the image but doesn't load it: the app does, and passes it in as [painter].
 *
 * @param painter The image to draw
 * @param contentDescription What a screen reader says, or null for an image that only decorates
 * @param modifier The modifier to be applied to the image. Sets its size
 * @param shape The shape that the image is cut to
 * @param backgroundColor The color behind the image, seen while it loads and where it is transparent
 * @param contentScale How the image fits its size. It fills it by default, and what sticks out is cut off
 */
@Composable
fun SushiWearImage(
    painter: Painter,
    contentDescription: String?,
    modifier: Modifier = Modifier,
    shape: Shape = RectangleShape,
    backgroundColor: ColorSpec? = null,
    contentScale: ContentScale = ContentScale.Crop
) {
    Image(
        painter = painter,
        contentDescription = contentDescription,
        modifier = modifier
            .clip(shape)
            .background(backgroundColor?.value ?: Color.Transparent),
        contentScale = contentScale
    )
}

@SushiWearPreview
@Composable
private fun SushiWearImagePreview() {
    val image = BrushPainter(Brush.linearGradient(listOf(Color.Yellow, Color.Red)))
    val transparentImage = BrushPainter(Brush.radialGradient(listOf(Color.White, Color.Transparent)))
    SushiWearPreview {
        Row(
            modifier = Modifier.fillMaxSize(),
            horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterHorizontally),
            verticalAlignment = Alignment.CenterVertically
        ) {
            SushiWearImage(image, contentDescription = null, Modifier.size(48.dp), CircleShape)
            SushiWearImage(image, contentDescription = null, Modifier.size(48.dp), RoundedCornerShape(12.dp))
            SushiWearImage(
                painter = transparentImage,
                contentDescription = null,
                modifier = Modifier.size(48.dp),
                shape = CircleShape,
                backgroundColor = SushiTheme.colors.surface.secondary
            )
        }
    }
}
