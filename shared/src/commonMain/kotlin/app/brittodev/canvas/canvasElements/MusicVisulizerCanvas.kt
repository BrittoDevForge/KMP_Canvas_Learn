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
import androidx.compose.ui.unit.dp


@Composable
fun MusicVisualizerCanvas(
    modifier: Modifier = Modifier
) {
    val barHeightList = listOf(30f,50f,150f,170f,65f,120f,45f)
    val infiniteTransition = rememberInfiniteTransition()

    val animatedBarHeight = barHeightList.mapIndexed { index, height ->
        val animatedHeight by infiniteTransition.animateFloat(
            initialValue = 20f,
            targetValue = height,
            animationSpec = infiniteRepeatable(
                animation = tween(500 + index * 100),
                repeatMode = RepeatMode.Reverse
            )
        )
        return@mapIndexed animatedHeight
    }

    Canvas(
        modifier = Modifier.size(width = 300.dp, height = 200.dp).background(Color.Black)
    ) {
        for (i in 0 until 7) {
            val x = 20f + (i * 40f)
            val y = size.height - animatedBarHeight[i]
            drawRect(
                color = Color.Cyan,
                topLeft = Offset(x,y),
                size = Size(width = 20.dp.toPx(), height = animatedBarHeight[i])
            )
        }
    }
}