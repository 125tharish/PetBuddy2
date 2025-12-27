package com.example.petbuddy.ui.theme.home

import android.content.Intent
import android.net.Uri
import android.provider.MediaStore
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.FileProvider
import java.io.File
import java.text.SimpleDateFormat
import java.util.*

@Composable
fun AIPhotoMatchingScreen(
    onBack: () -> Unit = {},
    onCapture: () -> Unit = {},
    onUpload: () -> Unit = {},
    onEnhance: () -> Unit = {}
) {
    val context = LocalContext.current
    var imageUri by remember { mutableStateOf<Uri?>(null) }
    
    // Create a file to store the captured image - use a key to ensure it's recreated when needed
    val photoFile = remember(context) { 
        File(context.cacheDir, "pet_photo_${SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault()).format(Date())}.jpg")
    }
    
    // Get URI using FileProvider
    val photoUri = remember(context, photoFile) {
        try {
            FileProvider.getUriForFile(
                context,
                "${context.packageName}.fileprovider",
                photoFile
            )
        } catch (e: Exception) {
            null
        }
    }
    
    // Camera launcher
    val cameraLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.TakePicture()
    ) { success ->
        if (success && photoUri != null) {
            imageUri = photoUri
        }
        // Navigate to analysis screen after camera activity closes (whether photo was taken or cancelled)
        // This ensures navigation works even if user cancels camera
        onCapture()
    }
    
    // Permission launcher
    val permissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { isGranted ->
        if (isGranted && photoUri != null) {
            try {
                cameraLauncher.launch(photoUri)
            } catch (e: Exception) {
                // If camera launch fails, still navigate to analysis (user can upload photo there)
                onCapture()
            }
        }
    }
    
    fun openCamera() {
        if (photoUri != null) {
            // Request camera permission and launch camera
            permissionLauncher.launch(android.Manifest.permission.CAMERA)
        } else {
            // If file creation fails, navigate directly to analysis screen
            onCapture()
        }
    }
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
    ) {
        Column(
            modifier = Modifier.fillMaxSize()
        ) {
            // Top Section - Camera Viewfinder Area (2/3 of screen)
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(2f)
                    .background(Color(0xFF2A2A2A))
            ) {
                // Camera Frame with Orange Corners
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .fillMaxHeight()
                        .padding(horizontal = 40.dp, vertical = 60.dp),
                    contentAlignment = Alignment.Center
                ) {
                    // Rounded Rectangle Frame with light gray border
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .aspectRatio(0.75f)
                            .border(
                                width = 2.dp,
                                color = Color(0xFFCCCCCC),
                                shape = RoundedCornerShape(20.dp)
                            )
                    ) {
                        // Orange corner indicators - positioned at corners
                        // Top-left corner
                        Box(
                            modifier = Modifier
                                .size(24.dp, 24.dp)
                                .align(Alignment.TopStart)
                        ) {
                            // Horizontal line
                            Box(
                                modifier = Modifier
                                    .width(20.dp)
                                    .height(3.dp)
                                    .background(Color(0xFFFF8A50))
                                    .align(Alignment.TopStart)
                            )
                            // Vertical line
                            Box(
                                modifier = Modifier
                                    .width(3.dp)
                                    .height(20.dp)
                                    .background(Color(0xFFFF8A50))
                                    .align(Alignment.TopStart)
                            )
                        }
                        
                        // Top-right corner
                        Box(
                            modifier = Modifier
                                .size(24.dp, 24.dp)
                                .align(Alignment.TopEnd)
                        ) {
                            // Horizontal line
                            Box(
                                modifier = Modifier
                                    .width(20.dp)
                                    .height(3.dp)
                                    .background(Color(0xFFFF8A50))
                                    .align(Alignment.TopEnd)
                            )
                            // Vertical line
                            Box(
                                modifier = Modifier
                                    .width(3.dp)
                                    .height(20.dp)
                                    .background(Color(0xFFFF8A50))
                                    .align(Alignment.TopEnd)
                            )
                        }
                        
                        // Bottom-left corner
                        Box(
                            modifier = Modifier
                                .size(24.dp, 24.dp)
                                .align(Alignment.BottomStart)
                        ) {
                            // Horizontal line
                            Box(
                                modifier = Modifier
                                    .width(20.dp)
                                    .height(3.dp)
                                    .background(Color(0xFFFF8A50))
                                    .align(Alignment.BottomStart)
                            )
                            // Vertical line
                            Box(
                                modifier = Modifier
                                    .width(3.dp)
                                    .height(20.dp)
                                    .background(Color(0xFFFF8A50))
                                    .align(Alignment.BottomStart)
                            )
                        }
                        
                        // Bottom-right corner
                        Box(
                            modifier = Modifier
                                .size(24.dp, 24.dp)
                                .align(Alignment.BottomEnd)
                        ) {
                            // Horizontal line
                            Box(
                                modifier = Modifier
                                    .width(20.dp)
                                    .height(3.dp)
                                    .background(Color(0xFFFF8A50))
                                    .align(Alignment.BottomEnd)
                            )
                            // Vertical line
                            Box(
                                modifier = Modifier
                                    .width(3.dp)
                                    .height(20.dp)
                                    .background(Color(0xFFFF8A50))
                                    .align(Alignment.BottomEnd)
                            )
                        }
                        
                        // Camera Icon in Center - rectangle with circle
                        Box(
                            modifier = Modifier.align(Alignment.Center),
                            contentAlignment = Alignment.Center
                        ) {
                            // Rectangle outline (camera body)
                            Box(
                                modifier = Modifier
                                    .size(80.dp, 60.dp)
                                    .border(2.dp, Color.White, RoundedCornerShape(8.dp))
                            )
                            // Circle in center (lens)
                            Box(
                                modifier = Modifier
                                    .size(32.dp)
                                    .border(2.dp, Color.White, CircleShape)
                            )
                        }
                    }
                }
                
                // Instruction Overlay at Bottom of Viewfinder
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .align(Alignment.BottomCenter)
                        .padding(horizontal = 32.dp, vertical = 40.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(
                                Color(0xCC000000),
                                RoundedCornerShape(12.dp)
                            )
                            .padding(16.dp)
                    ) {
                        Column {
                            Text(
                                text = "Position pet in frame",
                                fontSize = 14.sp,
                                color = Color(0xFFCCCCCC),
                                fontWeight = FontWeight.Normal
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Row(
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Star,
                                    contentDescription = null,
                                    tint = Color(0xFFFFD700),
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = "AI Photo Matching",
                                    fontSize = 16.sp,
                                    color = Color.White,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = "Take a clear photo of the pet for instant AI matching",
                                fontSize = 12.sp,
                                color = Color(0xFFCCCCCC),
                                fontWeight = FontWeight.Normal
                            )
                        }
                    }
                }
            }
            
            // Bottom Section - Control Bar (1/3 of screen)
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .background(Color.Black)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(vertical = 32.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.SpaceBetween
                ) {
                    // Control Buttons Row
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        // Upload Button (Left) - Dark gray circle
                        IconButton(
                            onClick = onUpload,
                            modifier = Modifier.size(56.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .background(Color(0xFF2A2A2A), CircleShape),
                                contentAlignment = Alignment.Center
                            ) {
                                // Upload icon - arrow pointing up
                                Icon(
                                    imageVector = Icons.Default.Add,
                                    contentDescription = "Upload",
                                    tint = Color.White,
                                    modifier = Modifier.size(24.dp)
                                )
                            }
                        }
                        
                        Spacer(modifier = Modifier.width(40.dp))
                        
                        // Capture Button (Center) - Orange circle with camera icon
                        IconButton(
                            onClick = { openCamera() },
                            modifier = Modifier.size(72.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .background(Color(0xFFFF8A50), CircleShape)
                                    .border(3.dp, Color.White, CircleShape),
                                contentAlignment = Alignment.Center
                            ) {
                                // Custom Camera Icon
                                Box(
                                    modifier = Modifier.size(36.dp),
                                    contentAlignment = Alignment.Center
                                ) {
                                    // Camera body (rounded rectangle)
                                    Box(
                                        modifier = Modifier
                                            .width(26.dp)
                                            .height(18.dp)
                                            .background(Color.White, RoundedCornerShape(3.dp))
                                    )
                                    // Camera lens (circle in center)
                                    Box(
                                        modifier = Modifier
                                            .size(10.dp)
                                            .background(Color.White, CircleShape)
                                    )
                                }
                            }
                        }
                        
                        Spacer(modifier = Modifier.width(40.dp))
                        
                        // Enhance/Sparkle Button (Right) - Dark gray circle
                        IconButton(
                            onClick = onEnhance,
                            modifier = Modifier.size(56.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .background(Color(0xFF2A2A2A), CircleShape),
                                contentAlignment = Alignment.Center
                            ) {
                                // Sparkle/magic wand icon
                                Icon(
                                    imageVector = Icons.Default.Star,
                                    contentDescription = "Enhance",
                                    tint = Color.White,
                                    modifier = Modifier.size(24.dp)
                                )
                            }
                        }
                    }
                    
                    // Instruction Text
                    Text(
                        text = "Tap to capture • Swipe for gallery",
                        fontSize = 12.sp,
                        color = Color(0xFFCCCCCC),
                        fontWeight = FontWeight.Normal
                    )
                }
            }
        }
    }
}
