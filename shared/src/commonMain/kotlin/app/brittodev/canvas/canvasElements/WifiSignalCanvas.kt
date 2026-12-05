package app.brittodev.canvas.canvasElements

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.inset


import androidx.compose.ui.unit.dp


@Composable
fun WifiSignalCanvas(
    modifier: Modifier = Modifier
) {
    Canvas(
        modifier = Modifier.size(300.dp, 200.dp)
    ) {
        // Outer curve
        drawArc(
            color = Color.Green,
            startAngle = 200f,
            sweepAngle = 140f,
            useCenter = false,
            topLeft = Offset(75f, 20f),
            size = Size(150f, 150f),
            style = Stroke(width = 8f)
        )

        // Middle curve
        drawArc(
            color = Color.Green,
            startAngle = 200f,
            sweepAngle = 140f,
            useCenter = false,
            topLeft = Offset(95f, 60f),
            size = Size(110f, 110f),
            style = Stroke(width = 8f)
        )

        // Inner curve
        drawArc(
            color = Color.Green,
            startAngle = 200f,
            sweepAngle = 140f,
            useCenter = false,
            topLeft = Offset(115f, 100f),
            size = Size(70f, 70f),
            style = Stroke(width = 8f)
        )
    }
}