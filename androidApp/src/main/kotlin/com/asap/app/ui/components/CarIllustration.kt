package com.asap.app.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.unit.dp

@Composable
fun CarIllustration(
    modifier: Modifier = Modifier
) {
    Canvas(
        modifier = modifier
            .fillMaxWidth()
            .height(150.dp)
    ) {
        val width = size.width
        val height = size.height
        val centerX = width / 2f
        val centerY = height / 2f + 10f

        // Colors matching reference image
        val blueCarColor = Color(0xFF2C5E8A)
        val blueCarWindow = Color(0xFF90CAF9)
        val yellowCarColor = Color(0xFFF4C430)
        val yellowCarShadow = Color(0xFFD4A017)
        val yellowCarWindow = Color(0xFFE3F2FD)
        val wheelOuterColor = Color(0xFF2E3E4E)
        val wheelInnerColor = Color(0xFFFFFFFF)
        val groundShadow = Color(0x1F000000)

        // Ground shadow oval under cars
        drawOval(
            color = groundShadow,
            topLeft = Offset(centerX - 170f, height - 12f),
            size = Size(340f, 12f)
        )

        // --- BLUE CAR (BEHIND, OFFSET RIGHT) ---
        val blueOffsetX = centerX + 15f
        val blueOffsetY = centerY - 32f
        val blueScale = 1.25f

        val blueBodyPath = Path().apply {
            moveTo(blueOffsetX - 80f * blueScale, blueOffsetY + 25f * blueScale)
            cubicTo(
                blueOffsetX - 70f * blueScale, blueOffsetY - 15f * blueScale,
                blueOffsetX - 30f * blueScale, blueOffsetY - 25f * blueScale,
                blueOffsetX + 30f * blueScale, blueOffsetY - 25f * blueScale
            )
            cubicTo(
                blueOffsetX + 70f * blueScale, blueOffsetY - 25f * blueScale,
                blueOffsetX + 90f * blueScale, blueOffsetY + 5f * blueScale,
                blueOffsetX + 110f * blueScale, blueOffsetY + 25f * blueScale
            )
            lineTo(blueOffsetX - 80f * blueScale, blueOffsetY + 25f * blueScale)
            close()
        }
        drawPath(blueBodyPath, color = blueCarColor)

        // Blue Car Windows
        val blueWindowPath = Path().apply {
            moveTo(blueOffsetX - 45f * blueScale, blueOffsetY + 5f * blueScale)
            lineTo(blueOffsetX - 25f * blueScale, blueOffsetY - 18f * blueScale)
            lineTo(blueOffsetX + 30f * blueScale, blueOffsetY - 18f * blueScale)
            lineTo(blueOffsetX + 50f * blueScale, blueOffsetY + 5f * blueScale)
            close()
        }
        drawPath(blueWindowPath, color = blueCarWindow)

        // Blue Car Wheels
        drawCircle(
            color = wheelOuterColor,
            radius = 18f,
            center = Offset(blueOffsetX - 35f * blueScale, blueOffsetY + 28f * blueScale)
        )
        drawCircle(
            color = wheelInnerColor,
            radius = 9f,
            center = Offset(blueOffsetX - 35f * blueScale, blueOffsetY + 28f * blueScale)
        )
        drawCircle(
            color = wheelOuterColor,
            radius = 18f,
            center = Offset(blueOffsetX + 70f * blueScale, blueOffsetY + 28f * blueScale)
        )
        drawCircle(
            color = wheelInnerColor,
            radius = 9f,
            center = Offset(blueOffsetX + 70f * blueScale, blueOffsetY + 28f * blueScale)
        )


        // --- YELLOW CAR (IN FRONT, OFFSET LEFT) ---
        val yellowOffsetX = centerX - 40f
        val yellowOffsetY = centerY - 5f
        val yellowScale = 1.35f

        // Main Yellow Body
        val yellowBodyPath = Path().apply {
            // Front bumper
            moveTo(yellowOffsetX - 110f * yellowScale, yellowOffsetY + 20f * yellowScale)
            // Hood & Windshield
            cubicTo(
                yellowOffsetX - 100f * yellowScale, yellowOffsetY + 0f * yellowScale,
                yellowOffsetX - 60f * yellowScale, yellowOffsetY - 30f * yellowScale,
                yellowOffsetX - 10f * yellowScale, yellowOffsetY - 32f * yellowScale
            )
            // Roof
            cubicTo(
                yellowOffsetX + 30f * yellowScale, yellowOffsetY - 32f * yellowScale,
                yellowOffsetX + 60f * yellowScale, yellowOffsetY - 30f * yellowScale,
                yellowOffsetX + 80f * yellowScale, yellowOffsetY - 10f * yellowScale
            )
            // Rear
            cubicTo(
                yellowOffsetX + 95f * yellowScale, yellowOffsetY + 0f * yellowScale,
                yellowOffsetX + 105f * yellowScale, yellowOffsetY + 10f * yellowScale,
                yellowOffsetX + 105f * yellowScale, yellowOffsetY + 25f * yellowScale
            )
            // Bottom line
            lineTo(yellowOffsetX - 110f * yellowScale, yellowOffsetY + 25f * yellowScale)
            close()
        }
        drawPath(yellowBodyPath, color = yellowCarColor)

        // Yellow Car Windows (Dual pane)
        val yellowFrontWindow = Path().apply {
            moveTo(yellowOffsetX - 50f * yellowScale, yellowOffsetY - 2f * yellowScale)
            lineTo(yellowOffsetX - 25f * yellowScale, yellowOffsetY - 24f * yellowScale)
            lineTo(yellowOffsetX + 5f * yellowScale, yellowOffsetY - 24f * yellowScale)
            lineTo(yellowOffsetX + 5f * yellowScale, yellowOffsetY - 2f * yellowScale)
            close()
        }
        drawPath(yellowFrontWindow, color = yellowCarWindow)

        val yellowRearWindow = Path().apply {
            moveTo(yellowOffsetX + 10f * yellowScale, yellowOffsetY - 2f * yellowScale)
            lineTo(yellowOffsetX + 10f * yellowScale, yellowOffsetY - 24f * yellowScale)
            lineTo(yellowOffsetX + 50f * yellowScale, yellowOffsetY - 24f * yellowScale)
            lineTo(yellowOffsetX + 65f * yellowScale, yellowOffsetY - 2f * yellowScale)
            close()
        }
        drawPath(yellowRearWindow, color = yellowCarWindow)

        // Door line & detail
        drawLine(
            color = yellowCarShadow,
            start = Offset(yellowOffsetX + 7f * yellowScale, yellowOffsetY - 24f * yellowScale),
            end = Offset(yellowOffsetX + 7f * yellowScale, yellowOffsetY + 22f * yellowScale),
            strokeWidth = 2.5f
        )
        drawLine(
            color = yellowCarShadow,
            start = Offset(yellowOffsetX - 90f * yellowScale, yellowOffsetY + 10f * yellowScale),
            end = Offset(yellowOffsetX + 95f * yellowScale, yellowOffsetY + 10f * yellowScale),
            strokeWidth = 2.5f
        )

        // Yellow Car Wheels (Front & Rear)
        // Rear Wheel
        drawCircle(
            color = wheelOuterColor,
            radius = 24f,
            center = Offset(yellowOffsetX - 60f * yellowScale, yellowOffsetY + 25f * yellowScale)
        )
        drawCircle(
            color = wheelInnerColor,
            radius = 14f,
            center = Offset(yellowOffsetX - 60f * yellowScale, yellowOffsetY + 25f * yellowScale)
        )
        drawCircle(
            color = wheelOuterColor,
            radius = 8f,
            center = Offset(yellowOffsetX - 60f * yellowScale, yellowOffsetY + 25f * yellowScale)
        )

        // Front Wheel
        drawCircle(
            color = wheelOuterColor,
            radius = 24f,
            center = Offset(yellowOffsetX + 55f * yellowScale, yellowOffsetY + 25f * yellowScale)
        )
        drawCircle(
            color = wheelInnerColor,
            radius = 14f,
            center = Offset(yellowOffsetX + 55f * yellowScale, yellowOffsetY + 25f * yellowScale)
        )
        drawCircle(
            color = wheelOuterColor,
            radius = 8f,
            center = Offset(yellowOffsetX + 55f * yellowScale, yellowOffsetY + 25f * yellowScale)
        )
    }
}
