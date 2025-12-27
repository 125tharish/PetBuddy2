package com.example.petbuddy.ui.theme.splash

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(
    onSplashFinished: () -> Unit
) {
    LaunchedEffect(Unit) {
        delay(2500) // splash duration
        onSplashFinished()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFFFFA44D),
                        Color(0xFFFF7A00)
                    )
                )
            ),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {

            /* Paw Print Logo */
            Box(
                modifier = Modifier
                    .size(120.dp)
                    .clip(CircleShape)
                    .background(Color.White),
                contentAlignment = Alignment.Center
            ) {
                // Paw Print Design
                Box(
                    modifier = Modifier.size(80.dp),
                    contentAlignment = Alignment.Center
                ) {
                    // Top left toe pad
                    Box(
                        modifier = Modifier
                            .size(20.dp)
                            .offset(x = (-18).dp, y = (-20).dp)
                            .background(Color(0xFFFF8A50), CircleShape)
                    )
                    // Top right toe pad
                    Box(
                        modifier = Modifier
                            .size(20.dp)
                            .offset(x = 18.dp, y = (-20).dp)
                            .background(Color(0xFFFF8A50), CircleShape)
                    )
                    // Bottom left toe pad
                    Box(
                        modifier = Modifier
                            .size(18.dp)
                            .offset(x = (-12).dp, y = 8.dp)
                            .background(Color(0xFFFF8A50), CircleShape)
                    )
                    // Bottom right toe pad
                    Box(
                        modifier = Modifier
                            .size(18.dp)
                            .offset(x = 12.dp, y = 8.dp)
                            .background(Color(0xFFFF8A50), CircleShape)
                    )
                    // Central pad (larger)
                    Box(
                        modifier = Modifier
                            .size(32.dp)
                            .offset(y = 12.dp)
                            .background(Color(0xFFFF8A50), RoundedCornerShape(16.dp))
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = "PET BUDDY",
                color = Color.White,
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "♡  Your Pet's Best Friend",
                color = Color.White.copy(alpha = 0.9f),
                fontSize = 14.sp
            )
        }
    }
}
