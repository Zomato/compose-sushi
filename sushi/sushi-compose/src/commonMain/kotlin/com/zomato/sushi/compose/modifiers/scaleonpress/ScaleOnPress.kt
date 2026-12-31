package com.zomato.sushi.compose.modifiers.scaleonpress

import androidx.compose.animation.core.Animatable
import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.drawscope.ContentDrawScope
import androidx.compose.ui.graphics.drawscope.scale
import androidx.compose.ui.input.pointer.PointerEvent
import androidx.compose.ui.input.pointer.PointerEventPass
import androidx.compose.ui.input.pointer.PointerEventType
import androidx.compose.ui.input.pointer.isOutOfBounds
import androidx.compose.ui.node.DrawModifierNode
import androidx.compose.ui.node.ModifierNodeElement
import androidx.compose.ui.node.PointerInputModifierNode
import androidx.compose.ui.unit.IntSize
import com.zomato.sushi.compose.atoms.button.SushiButton
import com.zomato.sushi.compose.atoms.button.SushiButtonProps
import com.zomato.sushi.compose.atoms.text.SushiText
import com.zomato.sushi.compose.atoms.text.SushiTextProps
import com.zomato.sushi.compose.internal.SushiPreview
import com.zomato.sushi.compose.modifiers.invisibleIf
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

private const val PRESSED_SCALE = 0.95f

/**
 * Modifier that provides a scale animation when the component is pressed.
 * 
 * This creates an interactive visual feedback by slightly reducing the size of
 * the component when pressed, then returning to normal size when released.
 *
 * @author gupta.anirudh@zomato.com
 */

/**
 * Applies a scale-on-press effect to a composable.
 * 
 * When the composable is pressed, it scales down slightly to provide visual feedback,
 * then returns to its normal size when released. This creates a satisfying press effect
 * for interactive elements.
 *
 * @param enabled Whether the scale effect is enabled
 * @param delayMs Optional delay before the scale animation starts (in milliseconds)
 * @return A modifier with the scale-on-press behavior
 */
/**
 * Applies a scale-on-press effect to a composable.
 * 
 * When the composable is pressed, it scales down slightly to provide visual feedback,
 * then returns to its normal size when released. This creates a satisfying press effect
 * for interactive elements.
 *
 * @param enabled Whether the scale effect is enabled
 * @param delayMs Optional delay before the scale animation starts (in milliseconds)
 * @param onlyOwnPress Stays still when something clickable inside is pressed. Needs the element's own click before it in the chain
 * @return A modifier with the scale-on-press behavior
 *
 * @author gupta.anirudh@zomato.com
 */
fun Modifier.scaleOnPress(
    enabled: Boolean = true,
    delayMs: Long = 0,
    onlyOwnPress: Boolean = false,
): Modifier = this.then(
    SushiScaleOnPressModifierNodeElement(
        enabled = enabled,
        delayMs = delayMs,
        onlyOwnPress = onlyOwnPress
    )
)

/**
 * Internal implementation details for the scale-on-press modifier.
 */
data class SushiScaleOnPressModifierNodeElement(
    val enabled: Boolean,
    val delayMs: Long,
    val onlyOwnPress: Boolean = false
): ModifierNodeElement<SushiScaleOnPressModifierNode>() {

    override fun create() = SushiScaleOnPressModifierNode(
        enabled = enabled,
        delayMs = delayMs,
        onlyOwnPress = onlyOwnPress
    )

    override fun update(node: SushiScaleOnPressModifierNode) {
        node.updateNode(
            enabled = enabled,
            delayMs = delayMs,
            onlyOwnPress = onlyOwnPress
        )
    }
}

/**
 * Node implementation for the scale-on-press modifier that handles
 * the animation and pointer input logic.
 */
class SushiScaleOnPressModifierNode(
    private var enabled: Boolean,
    private var delayMs: Long,
    private var onlyOwnPress: Boolean = false
) : Modifier.Node(), DrawModifierNode, PointerInputModifierNode {

    private var pressScale = Animatable(1f)
    private var scaleJob: Job? = null
    private var isPressed = false

    fun updateNode(
        enabled: Boolean,
        delayMs: Long,
        onlyOwnPress: Boolean = false
    ) {
        this.enabled = enabled
        this.delayMs = delayMs
        this.onlyOwnPress = onlyOwnPress
    }

    private fun press() {
        if (!enabled) return
        isPressed = true
        scaleJob?.cancel()
        scaleJob = coroutineScope.launch {
            delay(delayMs)
            pressScale.animateTo(PRESSED_SCALE)
        }
    }

    /** A quick tap ends before the shrink is seen, so a tap finishes it first. A scroll does not, and with a delay a quick tap shows none. */
    private fun release(isTap: Boolean) {
        if (!isPressed) return
        isPressed = false
        scaleJob?.cancel()
        scaleJob = coroutineScope.launch {
            if (isTap && delayMs == 0L) pressScale.animateTo(PRESSED_SCALE)
            pressScale.animateTo(1f)
        }
    }

    override fun ContentDrawScope.draw() {
        scale(pressScale.value, pressScale.value, center) { this@draw.drawContent() }
    }

    override fun onCancelPointerInput() = release(isTap = false)

    override fun onPointerEvent(pointerEvent: PointerEvent, pass: PointerEventPass, bounds: IntSize) {
        when (pointerEvent.type) {
            PointerEventType.Press -> if (pass == PointerEventPass.Main) {
                // What is inside gets the press first, and a clickable takes it.
                val isTakenInside = pointerEvent.changes.any { it.isConsumed }
                if (!onlyOwnPress || !isTakenInside) press()
            }
            PointerEventType.Release -> if (pass == PointerEventPass.Main) release(isTap = true)
            PointerEventType.Scroll -> release(isTap = false)
            // A finger never lies quite still. Only once a list scrolls with it, or it leaves, is it no press any more.
            PointerEventType.Move -> if (pass == PointerEventPass.Final) {
                val hasLeft = pointerEvent.changes.any { it.isConsumed || it.isOutOfBounds(bounds, Size.Zero) }
                if (hasLeft) release(isTap = false)
            }
        }
    }

    override fun onDetach() {
        isPressed = false
        pressScale = Animatable(1f)
    }
}

@SushiPreview
@Composable
private fun ScaleOnPressPreview1() {
    SushiPreview {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            val show = remember { mutableStateOf(false) }
            SushiButton(
                SushiButtonProps(
                    text = "Scaling Sample"
                ),
                onClick = {
                    show.value = true
                },
                modifier = Modifier
                    .scaleOnPress(enabled = true)
            )
            if (show.value) {
                SushiText(
                    SushiTextProps(text = "Click working :)"),
                    Modifier.invisibleIf(!show.value)
                )
            }
        }
    }
}