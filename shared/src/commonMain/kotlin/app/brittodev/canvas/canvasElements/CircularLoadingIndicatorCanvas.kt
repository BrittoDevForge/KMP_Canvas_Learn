package app.brittodev.canvas.canvasElements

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
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.unit.dp


@Composable
fun CircularLoadingIndicatorCanvas(
    modifier: Modifier = Modifier
) {
    val infiniteTransition = rememberInfiniteTransition()
    val rotation by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(1000)
        )
    )
    val animatedArc by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 270f,
        animationSpec = infiniteRepeatable(
            animation = tween(2000),
            repeatMode = RepeatMode.Reverse
        )
    )
    Canvas(
        modifier = Modifier.size(500.dp).background(color = Color.Black)
    ) {
        val arcSize = Size(450f,450f)
        val x = (size.width-arcSize.width) / 2f
        val y = (size.height - arcSize.height) /2f
        val offset = Offset(x,y)

        drawCircle(
            color = Color.DarkGray,
            radius = arcSize.minDimension/2f,
            style = Stroke(width = 12f)
        )
        rotate(rotation) {
            drawArc(
                color = Color.Cyan,
                startAngle = -90f,
                sweepAngle = animatedArc,
                useCenter = false,
                style = Stroke(width = 12f, cap = StrokeCap.Round),
                size = arcSize,
                topLeft = offset
            )
        }
    }
}