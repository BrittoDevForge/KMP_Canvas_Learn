package app.brittodev.canvas.canvasElements

import androidx.compose.animation.core.EaseOutCirc
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay
import java.time.LocalTime
import kotlin.math.ceil
import kotlin.time.Duration.Companion.milliseconds
import kotlin.time.Duration.Companion.seconds


@Composable
fun AnalogClockCanvas(
    modifier: Modifier = Modifier
) {
    var currentTime by remember {
        mutableStateOf(LocalTime.now())
    }

    LaunchedEffect(Unit) {
        while (true) {
            currentTime = LocalTime.now()
            delay(16.milliseconds)
        }
    }

    // clock
    val hour = currentTime.hour
    val minute = currentTime.minute
    val second = currentTime.second
    val nano = currentTime.nano

    val secondAngle = second * 6f
    val minuteAngel = minute * 6f
    val hourAngle = ((hour % 12) * 30f) + (minute * (30f / 60f))

    Canvas(
        modifier = Modifier.size(500.dp).background(color = Color.Black)
    ) {
        val strokeWidth = 10f
        val outerCircleRadius = size.minDimension / 2f - strokeWidth / 2f

        drawCircle(
            color = Color.DarkGray,
            radius = outerCircleRadius,
            style = Stroke(width = strokeWidth)
        )

        for (i in 0 until 12) {
            rotate(i * 30f) {
                drawLine(
                    color = if (i == 0) Color.Green else Color.White,
                    start = Offset(x = center.x, y = center.y - outerCircleRadius + 10.dp.toPx()),
                    end = Offset(x = center.x, y = center.y - outerCircleRadius + 25.dp.toPx()),
                    strokeWidth = 3f
                )
            }
        }
        // hour hand
        rotate(hourAngle) {
            drawLine(
                color = Color.White,
                start = center,
                end = Offset(
                    x = center.x,
                    y = center.y - outerCircleRadius * 0.5f
                )
            )
        }
        // minute hand
        rotate(minuteAngel) {
            drawLine(
                color = Color.White,
                start = center,
                end = Offset(
                    x = center.x,
                    y = center.y - outerCircleRadius * 0.75f
                )
            )
        }
        // seconds hand
        rotate(secondAngle) {
            drawLine(
                color = Color.Red,
                start = center,
                end = Offset(
                    x = center.x,
                    y = center.y - outerCircleRadius * 0.85f
                )
            )
        }

        drawCircle(
            color = Color.White,
            radius = 10f
        )
    }
}