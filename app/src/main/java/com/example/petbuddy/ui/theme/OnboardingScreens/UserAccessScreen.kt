package com.example.petbuddy.ui.theme.access

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun UserAccessScreen(
    onPetOwnerLogin: () -> Unit,
    onClinicOwnerLogin: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(horizontal = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        // Logo Section
        Box(
            modifier = Modifier
                .size(100.dp)
                .clip(CircleShape)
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
            // Paw Print Logo
            Box(
                modifier = Modifier.size(70.dp),
                contentAlignment = Alignment.Center
            ) {
                // Top left toe pad
                Box(
                    modifier = Modifier
                        .size(16.dp)
                        .offset(x = (-14).dp, y = (-16).dp)
                        .background(Color.White, CircleShape)
                )
                // Top right toe pad
                Box(
                    modifier = Modifier
                        .size(16.dp)
                        .offset(x = 14.dp, y = (-16).dp)
                        .background(Color.White, CircleShape)
                )
                // Bottom left toe pad
                Box(
                    modifier = Modifier
                        .size(14.dp)
                        .offset(x = (-10).dp, y = 6.dp)
                        .background(Color.White, CircleShape)
                )
                // Bottom right toe pad
                Box(
                    modifier = Modifier
                        .size(14.dp)
                        .offset(x = 10.dp, y = 6.dp)
                        .background(Color.White, CircleShape)
                )
                // Central pad (larger)
                Box(
                    modifier = Modifier
                        .size(26.dp)
                        .offset(y = 10.dp)
                        .background(Color.White, RoundedCornerShape(13.dp))
                )
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        Text(
            text = "Welcome to Pet Buddy",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF2B2B2B)
        )

        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text = "Choose how you want to continue",
            fontSize = 14.sp,
            color = Color(0xFF9E9E9E)
        )

        Spacer(modifier = Modifier.height(40.dp))

        // 🐾 PET OWNER LOGIN
        Button(
            onClick = onPetOwnerLogin,
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            shape = RoundedCornerShape(14.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFFFF8A50)
            )
        ) {
            Text(
                text = "Pet Owner Login",
                color = Color.White,
                fontSize = 16.sp
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        // 🏥 CLINIC OWNER LOGIN
        Button(
            onClick = onClinicOwnerLogin,
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            shape = RoundedCornerShape(14.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF22C55E)
            )
        ) {
            Text(
                text = "Clinic Owner Login",
                color = Color.White,
                fontSize = 16.sp
            )
        }
    }
}
