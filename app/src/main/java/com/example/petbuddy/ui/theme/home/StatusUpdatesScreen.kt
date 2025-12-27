package com.example.petbuddy.ui.theme.home

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun StatusUpdatesScreen(
    onBack: () -> Unit = {},
    onPostUpdate: () -> Unit = {},
    onAddPhoto: () -> Unit = {},
    onAddLocation: () -> Unit = {}
) {
    var updateText by remember { mutableStateOf("") }
    
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
    ) {
        // Header
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(
                onClick = onBack,
                modifier = Modifier.size(40.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.ArrowBack,
                    contentDescription = "Back",
                    tint = Color.Black,
                    modifier = Modifier.size(24.dp)
                )
            }
            Spacer(modifier = Modifier.weight(1f))
            Text(
                text = "Status Updates",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black
            )
            Spacer(modifier = Modifier.weight(1f))
            Spacer(modifier = Modifier.width(40.dp)) // Balance the back button
        }
        
        // Scrollable Content
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp)
        ) {
            Spacer(modifier = Modifier.height(8.dp))
            
            // Recent Updates Section
            Text(
                text = "Recent Updates",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black,
                modifier = Modifier.padding(bottom = 16.dp)
            )
            
            // Update Cards
            UpdateCard(
                author = "You",
                authorInitial = "Y",
                timeAgo = "2 hours ago",
                updateText = "Still searching near Central Park. Please keep an eye out!",
                hasLocation = false,
                hasImage = false
            )
            
            Spacer(modifier = Modifier.height(12.dp))
            
            UpdateCard(
                author = "Sarah M.",
                authorInitial = "S",
                timeAgo = "5 hours ago",
                updateText = "Possible sighting reported near Oak Street.",
                location = "Oak Street",
                hasLocation = true,
                hasImage = true
            )
            
            Spacer(modifier = Modifier.height(12.dp))
            
            UpdateCard(
                author = "You",
                authorInitial = "Y",
                timeAgo = "1 day ago",
                updateText = "Max was last seen wearing his blue collar with bone tag.",
                hasLocation = false,
                hasImage = true
            )
            
            Spacer(modifier = Modifier.height(24.dp))
        }
        
        // New Update Input Section
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color.White)
                .padding(16.dp)
        ) {
            // Text Input Field
            OutlinedTextField(
                value = updateText,
                onValueChange = { updateText = it },
                placeholder = { Text("Share an update about your search...") },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(100.dp),
                maxLines = 4,
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Color(0xFFFF8A50),
                    unfocusedBorderColor = Color(0xFFE0E0E0)
                ),
                shape = RoundedCornerShape(12.dp)
            )
            
            Spacer(modifier = Modifier.height(12.dp))
            
            // Action Row
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Icon Buttons
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    // Camera Icon Button
                    IconButton(
                        onClick = onAddPhoto,
                        modifier = Modifier
                            .size(40.dp)
                            .background(Color(0xFFF5F5F5), RoundedCornerShape(8.dp))
                    ) {
                        Icon(
                            imageVector = Icons.Default.Info,
                            contentDescription = "Add Photo",
                            tint = Color(0xFFFF8A50),
                            modifier = Modifier.size(20.dp)
                        )
                    }
                    
                    // Location Icon Button
                    IconButton(
                        onClick = onAddLocation,
                        modifier = Modifier
                            .size(40.dp)
                            .background(Color(0xFFF5F5F5), RoundedCornerShape(8.dp))
                    ) {
                        Icon(
                            imageVector = Icons.Default.LocationOn,
                            contentDescription = "Add Location",
                            tint = Color(0xFFFF8A50),
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }
                
                // Post Update Button
                Button(
                    onClick = onPostUpdate,
                    modifier = Modifier.height(40.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFFFF8A50)
                    ),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text(
                        text = "Post Update",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                }
            }
        }
    }
}

@Composable
fun UpdateCard(
    author: String,
    authorInitial: String,
    timeAgo: String,
    updateText: String,
    location: String? = null,
    hasLocation: Boolean,
    hasImage: Boolean
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFF5F5F5)),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            // Author and Time Row
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Avatar
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .background(Color(0xFFFF8A50), CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = authorInitial,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                }
                
                Spacer(modifier = Modifier.width(12.dp))
                
                // Author and Time
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = author,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Black
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Box(
                        modifier = Modifier
                            .size(4.dp)
                            .background(Color.Gray, CircleShape)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = timeAgo,
                        fontSize = 12.sp,
                        color = Color.Gray
                    )
                }
            }
            
            Spacer(modifier = Modifier.height(12.dp))
            
            // Update Text
            Text(
                text = updateText,
                fontSize = 14.sp,
                color = Color.Black
            )
            
            // Location (if present)
            if (hasLocation && location != null) {
                Spacer(modifier = Modifier.height(8.dp))
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.LocationOn,
                        contentDescription = null,
                        tint = Color(0xFFE57373),
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = location,
                        fontSize = 12.sp,
                        color = Color(0xFFFF8A50),
                        fontWeight = FontWeight.Medium
                    )
                }
            }
            
            // Image (if present)
            if (hasImage) {
                Spacer(modifier = Modifier.height(12.dp))
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(150.dp)
                        .background(Color(0xFFE0E0E0), RoundedCornerShape(8.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "🐕",
                        fontSize = 64.sp
                    )
                }
            }
        }
    }
}

