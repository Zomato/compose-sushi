package com.zomato.sushi.compose.atoms.color

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.zomato.sushi.compose.atoms.color.SushiGradientColorSpec.LinearDirection.TopLeftToBottomRight
import com.zomato.sushi.compose.internal.SushiPreview
import kotlinx.collections.immutable.persistentListOf

@SushiPreview
@Composable
private fun SushiGradientPreview() {
    SushiPreview {
        Column {
            val colors = persistentListOf(Color.Transparent.asColorSpec(), Color.Red.asColorSpec(), Color.Blue.asColorSpec(), Color.Green.asColorSpec())
            val sweepGradientData = SushiGradientColorSpec(
                colors = colors,
                type = SushiGradientColorSpec.GradientType.Sweep()
            )
            Box(Modifier
                .background(sweepGradientData.toBrush())
                .size(200.dp)
            )
            val radialGradient = SushiGradientColorSpec(
                colors = colors,
                type = SushiGradientColorSpec.GradientType.Radial()
            )
            Box(Modifier
                .background(radialGradient.toBrush())
                .size(200.dp)
            )
            val linearGradientData = SushiGradientColorSpec(
                colors = colors,
                type = SushiGradientColorSpec.GradientType.Linear(
                    direction = TopLeftToBottomRight
                )
            )
            Box(Modifier
                .background(linearGradientData.toBrush())
                .size(200.dp)
            )
        }
    }
}
