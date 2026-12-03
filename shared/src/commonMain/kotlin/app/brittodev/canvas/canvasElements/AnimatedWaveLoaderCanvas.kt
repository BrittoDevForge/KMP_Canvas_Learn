package app.brittodev.canvas.canvasElements

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.dp


@Composable
fun AnimatedWaveLoaderCanvas(
    modifier: Modifier = Modifier
) {
    val infiniteTransition = rememberInfiniteTransition()
    val offset by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 20f,
        animationSpec = infiniteRepeatable(
            animation = tween(
                durationMillis = 1000,
                easing = LinearEasing
            ),
            repeatMode = RepeatMode.Reverse
        )
    )
    val horizontalOffset by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 100f,
        animationSpec = infiniteRepeatable(
            animation = tween(
                durationMillis = 2000,
                easing = LinearEasing
            ),
            repeatMode = RepeatMode.Restart
        )
    )
    Canvas(
        modifier = Modifier
            .size(400.dp,200.dp)
            .background(color = Color.Black)
    ) {

        val sectionCount = 10
        val sectionWidth = size.width/sectionCount

        val centerY = size.height / 2f
        val amplitude = 50f

        val path = Path().apply {
            moveTo(0f,size.height/2f)

            for (i in 0 until sectionCount) {
                val startX = i * sectionWidth
                val controlX = startX + sectionWidth/2f
                val endX = startX + sectionWidth
                val controlY = if (i % 2 == 0) {
                    centerY - amplitude
                } else {
                    centerY + amplitude
                }
                quadraticTo(
                    controlX,
                    controlY,
                    endX,
                    centerY
                )
            }
        }

        drawPath(
            color = Color.Green,
            path = path,
            style = Stroke(width = 5f)
        )
    }
}