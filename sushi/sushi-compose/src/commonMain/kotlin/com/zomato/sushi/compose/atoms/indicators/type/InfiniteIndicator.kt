package com.zomato.sushi.compose.atoms.indicators.type

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.takeOrElse
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.util.lerp
import com.zomato.sushi.compose.atoms.indicators.model.DotGraphic
import com.zomato.sushi.compose.foundation.SushiTheme
import kotlin.math.absoluteValue
import kotlin.math.roundToInt

/** Reads the offset only while drawing, so a swipe does not recompose it. */
@Composable
internal fun InfiniteIndicator(
    offsetProvider: () -> Float,
    dotSpacing: Dp,
    dotsGraphic: DotGraphic,
    selectedColor: Color,
    visibleDotCount: Int,
    edgeSizeFactor: Float,
    modifier: Modifier = Modifier,
) {
    val color = dotsGraphic.color.takeOrElse { SushiTheme.colors.base.theme.v500.value }
    val dotsToEdge = visibleDotCount / 2
    Canvas(modifier.size(width = dotsGraphic.size * visibleDotCount + dotSpacing * (visibleDotCount - 1), height = dotsGraphic.size)) {
        val offset = offsetProvider()
        val selectedDot = offset.roundToInt()
        // One more on each side, for the dots that come in and go out.
        for (dot in selectedDot - dotsToEdge - 1..selectedDot + dotsToEdge + 1) {
            val distance = dot - offset
            drawCircle(
                color = if (dot == selectedDot) selectedColor else color,
                radius = dotsGraphic.size.toPx() / 2 * sizeFactor(distance.absoluteValue, dotsToEdge, edgeSizeFactor),
                center = Offset(center.x + distance * (dotsGraphic.size + dotSpacing).toPx(), center.y)
            )
        }
    }
}

/** Full up to the dot before the edge, [edgeSizeFactor] at the edge, and nothing one dot further. */
private fun sizeFactor(distance: Float, dotsToEdge: Int, edgeSizeFactor: Float): Float =
    if (distance <= dotsToEdge) {
        lerp(1f, edgeSizeFactor, (distance - (dotsToEdge - 1)).coerceAtLeast(0f))
    } else {
        lerp(edgeSizeFactor, 0f, (distance - dotsToEdge).coerceAtMost(1f))
    }
