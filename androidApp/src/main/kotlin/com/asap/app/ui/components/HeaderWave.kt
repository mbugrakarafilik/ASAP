package com.asap.app.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun HeaderWave(
    onSettingsClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val gradientColors = listOf(
        Color(0xFFFFBF00), // Vibrant golden yellow
        Color(0xFFFFA000), // Deep orange-yellow
        Color(0xFFFF8F00)  // Rich warm orange
    )

    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(290.dp)
    ) {
        // Gradient Wave Background Canvas
        Canvas(
            modifier = Modifier
                .fillMaxWidth()
                .height(290.dp)
        ) {
            val width = size.width
            val height = size.height

            val path = Path().apply {
                moveTo(0f, 0f)
                lineTo(width, 0f)
                lineTo(width, height * 0.72f)
                // Organic wave curve matching reference image
                cubicTo(
                    width * 0.75f, height * 0.98f,
                    width * 0.35f, height * 0.65f,
                    0f, height * 0.88f
                )
                close()
            }

            drawPath(
                path = path,
                brush = Brush.verticalGradient(gradientColors)
            )
        }

        // Top Right Settings / Wrench Icon
        IconButton(
            onClick = onSettingsClick,
            modifier = Modifier
                .align(Alignment.TopEnd)
                .padding(top = 16.dp, end = 16.dp)
                .size(44.dp)
                .background(Color.White.copy(alpha = 0.25f), shape = CircleShape)
        ) {
            Icon(
                imageVector = Icons.Default.Settings,
                contentDescription = "Ayarlar",
                tint = Color.White,
                modifier = Modifier.size(26.dp)
            )
        }

        // Header Title Content
        Column(
            modifier = Modifier
                .align(Alignment.TopCenter)
                .padding(top = 40.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Main Brand Title "ASAP"
            Text(
                text = "ASAP",
                fontSize = 58.sp,
                fontWeight = FontWeight.Black,
                color = Color.White,
                fontFamily = FontFamily.SansSerif,
                letterSpacing = 2.sp
            )

            Spacer(modifier = Modifier.height(6.dp))

            // Slogan
            Text(
                text = "Automotive Sales And Parts",
                fontSize = 15.sp,
                fontWeight = FontWeight.Medium,
                color = Color(0xFF2C3E50)
            )
        }
    }
}
