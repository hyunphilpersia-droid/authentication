package com.example.myapplication.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

@Composable
fun PersiaLogo(
    modifier: Modifier = Modifier,
    size: Dp = 220.dp
) {
    Canvas(modifier = modifier.size(size)) {
        val w = this.size.width
        val h = this.size.height

        // Colors matching Image 1
        val crossColor = Color(0xFF9E1C1C)
        val leafColorLight = Color(0xFF689F38)
        val leafColorDark = Color(0xFF33691E)
        val figureBlue = Color(0xFF1976D2)
        val figureGreen = Color(0xFF4CAF50)
        val figureYellow = Color(0xFFFBC02D)
        val figureRed = Color(0xFFE53935)

        // 1. Draw Leaves Canopy around top of cross
        val leafCenter = Offset(w * 0.5f, h * 0.28f)
        val numLeaves = 22
        val leafRadiusX = w * 0.32f
        val leafRadiusY = h * 0.22f

        for (i in 0 until numLeaves) {
            val angleDeg = (i * (360f / numLeaves))
            val angleRad = Math.toRadians(angleDeg.toDouble())
            val rx = leafCenter.x + (leafRadiusX * Math.cos(angleRad)).toFloat()
            val ry = leafCenter.y + (leafRadiusY * Math.sin(angleRad) * 0.85f).toFloat()
            val leafColor = if (i % 2 == 0) leafColorLight else leafColorDark

            rotate(degrees = angleDeg + 90f, pivot = Offset(rx, ry)) {
                val leafPath = Path().apply {
                    moveTo(rx, ry - 14f)
                    quadraticTo(rx + 9f, ry, rx, ry + 14f)
                    quadraticTo(rx - 9f, ry, rx, ry - 14f)
                    close()
                }
                drawPath(leafPath, color = leafColor)
            }
        }

        // Inner decorative leaves
        for (i in 0 until 12) {
            val angleDeg = (i * 30f) + 15f
            val angleRad = Math.toRadians(angleDeg.toDouble())
            val rx = leafCenter.x + (w * 0.20f * Math.cos(angleRad)).toFloat()
            val ry = leafCenter.y + (h * 0.15f * Math.sin(angleRad)).toFloat()
            rotate(degrees = angleDeg + 45f, pivot = Offset(rx, ry)) {
                val leafPath = Path().apply {
                    moveTo(rx, ry - 10f)
                    quadraticTo(rx + 6f, ry, rx, ry + 10f)
                    quadraticTo(rx - 6f, ry, rx, ry - 10f)
                    close()
                }
                drawPath(leafPath, color = leafColorLight)
            }
        }

        // 2. Draw Cross in Center
        val crossWidth = w * 0.13f
        val crossHeight = h * 0.58f
        val crossLeft = (w - crossWidth) / 2f
        val crossTop = h * 0.14f

        // Vertical Bar
        drawRoundRect(
            color = crossColor,
            topLeft = Offset(crossLeft, crossTop),
            size = Size(crossWidth, crossHeight),
            cornerRadius = CornerRadius(4f, 4f)
        )

        // Horizontal Bar
        val armWidth = w * 0.44f
        val armHeight = crossWidth * 0.95f
        val armLeft = (w - armWidth) / 2f
        val armTop = h * 0.25f

        drawRoundRect(
            color = crossColor,
            topLeft = Offset(armLeft, armTop),
            size = Size(armWidth, armHeight),
            cornerRadius = CornerRadius(4f, 4f)
        )

        // 3. Draw Stylized People Figures at bottom holding hands
        // Figure 1: Left Blue Figure
        drawFigure(
            headPos = Offset(w * 0.41f, h * 0.49f),
            headRadius = w * 0.042f,
            color = figureBlue,
            bodyPath = Path().apply {
                moveTo(w * 0.35f, h * 0.72f)
                cubicTo(w * 0.38f, h * 0.54f, w * 0.43f, h * 0.54f, w * 0.47f, h * 0.59f)
                cubicTo(w * 0.49f, h * 0.52f, w * 0.43f, h * 0.46f, w * 0.46f, h * 0.44f)
                cubicTo(w * 0.47f, h * 0.48f, w * 0.50f, h * 0.55f, w * 0.51f, h * 0.60f)
                cubicTo(w * 0.47f, h * 0.68f, w * 0.41f, h * 0.76f, w * 0.35f, h * 0.72f)
                close()
            }
        )

        // Figure 2: Inner-Left Green Figure
        drawFigure(
            headPos = Offset(w * 0.44f, h * 0.64f),
            headRadius = w * 0.035f,
            color = figureGreen,
            bodyPath = Path().apply {
                moveTo(w * 0.42f, h * 0.81f)
                cubicTo(w * 0.43f, h * 0.70f, w * 0.45f, h * 0.69f, w * 0.47f, h * 0.73f)
                cubicTo(w * 0.48f, h * 0.66f, w * 0.47f, h * 0.58f, w * 0.49f, h * 0.57f)
                cubicTo(w * 0.49f, h * 0.62f, w * 0.50f, h * 0.69f, w * 0.49f, h * 0.75f)
                cubicTo(w * 0.46f, h * 0.80f, w * 0.44f, h * 0.82f, w * 0.42f, h * 0.81f)
                close()
            }
        )

        // Figure 3: Inner-Right Yellow Figure
        drawFigure(
            headPos = Offset(w * 0.56f, h * 0.64f),
            headRadius = w * 0.035f,
            color = figureYellow,
            bodyPath = Path().apply {
                moveTo(w * 0.58f, h * 0.81f)
                cubicTo(w * 0.57f, h * 0.70f, w * 0.55f, h * 0.69f, w * 0.53f, h * 0.73f)
                cubicTo(w * 0.52f, h * 0.66f, w * 0.53f, h * 0.58f, w * 0.51f, h * 0.57f)
                cubicTo(w * 0.51f, h * 0.62f, w * 0.50f, h * 0.69f, w * 0.51f, h * 0.75f)
                cubicTo(w * 0.54f, h * 0.80f, w * 0.56f, h * 0.82f, w * 0.58f, h * 0.81f)
                close()
            }
        )

        // Figure 4: Right Red Figure
        drawFigure(
            headPos = Offset(w * 0.59f, h * 0.49f),
            headRadius = w * 0.042f,
            color = figureRed,
            bodyPath = Path().apply {
                moveTo(w * 0.65f, h * 0.72f)
                cubicTo(w * 0.62f, h * 0.54f, w * 0.57f, h * 0.54f, w * 0.53f, h * 0.59f)
                cubicTo(w * 0.51f, h * 0.52f, w * 0.57f, h * 0.46f, w * 0.54f, h * 0.44f)
                cubicTo(w * 0.53f, h * 0.48f, w * 0.50f, h * 0.55f, w * 0.49f, h * 0.60f)
                cubicTo(w * 0.53f, h * 0.68f, w * 0.59f, h * 0.76f, w * 0.65f, h * 0.72f)
                close()
            }
        )
    }
}

private fun DrawScope.drawFigure(
    headPos: Offset,
    headRadius: Float,
    color: Color,
    bodyPath: Path
) {
    drawCircle(
        color = color,
        radius = headRadius,
        center = headPos
    )
    drawPath(
        path = bodyPath,
        color = color
    )
}
