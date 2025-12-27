package com.example.petbuddy.ui.theme.home

import androidx.compose.foundation.background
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
fun NotificationsScreen(
    onBack: () -> Unit = {},
    onMarkAllRead: () -> Unit = {},
    onNotificationClick: (String) -> Unit = {}
) {
    var selectedTab by remember { mutableStateOf("All") }
    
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
                text = "Notifications",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black
            )
            Spacer(modifier = Modifier.weight(1f))
            // Mark All Read
            Column(
                horizontalAlignment = Alignment.End
            ) {
                Text(
                    text = "Mark All",
                    fontSize = 12.sp,
                    color = Color(0xFFFF8A50),
                    fontWeight = FontWeight.Medium,
                    modifier = Modifier.clickable { onMarkAllRead() }
                )
                Text(
                    text = "Read",
                    fontSize = 12.sp,
                    color = Color(0xFFFF8A50),
                    fontWeight = FontWeight.Medium,
                    modifier = Modifier.clickable { onMarkAllRead() }
                )
            }
        }
        
        // Filter Tabs
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            FilterTab(
                text = "All",
                isSelected = selectedTab == "All",
                onClick = { selectedTab = "All" },
                modifier = Modifier.weight(1f)
            )
            FilterTab(
                text = "Matches",
                isSelected = selectedTab == "Matches",
                onClick = { selectedTab = "Matches" },
                modifier = Modifier.weight(1f)
            )
            FilterTab(
                text = "Sightings",
                isSelected = selectedTab == "Sightings",
                onClick = { selectedTab = "Sightings" },
                modifier = Modifier.weight(1f)
            )
            FilterTab(
                text = "Alerts",
                isSelected = selectedTab == "Alerts",
                onClick = { selectedTab = "Alerts" },
                modifier = Modifier.weight(1f)
            )
        }
        
        Spacer(modifier = Modifier.height(16.dp))
        
        // Notification List
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp)
        ) {
            NotificationCard(
                icon = Icons.Default.Check,
                iconColor = Color(0xFF4CAF50),
                iconBackground = Color(0xFF4CAF50),
                title = "Possible Match Found!",
                description = "AI found a 95% match for Max near your location",
                timestamp = "5 min ago",
                isUnread = true,
                onClick = { onNotificationClick("match") }
            )
            
            Spacer(modifier = Modifier.height(12.dp))
            
            NotificationCard(
                icon = Icons.Default.LocationOn,
                iconColor = Color(0xFFFF8A50),
                iconBackground = Color(0xFFFF8A50),
                title = "New Sighting Reported",
                description = "Luna was spotted 0.8 mi from last known location",
                timestamp = "12 min ago",
                isUnread = true,
                onClick = { onNotificationClick("sighting") }
            )
            
            Spacer(modifier = Modifier.height(12.dp))
            
            NotificationCard(
                icon = Icons.Default.Info,
                iconColor = Color(0xFFE57373),
                iconBackground = Color(0xFFE57373),
                title = "Lost Pet Alert",
                description = "Charlie reported missing in your area",
                timestamp = "1 hour ago",
                isUnread = false,
                onClick = { onNotificationClick("alert") }
            )
            
            Spacer(modifier = Modifier.height(12.dp))
            
            NotificationCard(
                icon = Icons.Default.Info,
                iconColor = Color(0xFF64B5F6),
                iconBackground = Color(0xFF64B5F6),
                title = "Community Update",
                description = "Sarah commented on your lost pet report",
                timestamp = "2 hours ago",
                isUnread = false,
                onClick = { onNotificationClick("community") }
            )
            
            Spacer(modifier = Modifier.height(12.dp))
            
            NotificationCard(
                icon = Icons.Default.Favorite,
                iconColor = Color(0xFF81C784),
                iconBackground = Color(0xFF81C784),
                title = "Pet Reunited!",
                description = "Bella has been safely reunited with her owner",
                timestamp = "3 hours ago",
                isUnread = false,
                onClick = { onNotificationClick("reunited") }
            )
            
            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

@Composable
fun FilterTab(
    text: String,
    isSelected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .height(36.dp)
            .background(
                if (isSelected) Color(0xFFFF8A50) else Color(0xFFF5F5F5),
                RoundedCornerShape(18.dp)
            )
            .clickable { onClick() },
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            fontSize = 14.sp,
            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
            color = if (isSelected) Color.White else Color.Gray
        )
    }
}

@Composable
fun NotificationCard(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    iconColor: Color,
    iconBackground: Color,
    title: String,
    description: String,
    timestamp: String,
    isUnread: Boolean,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.Top
        ) {
            // Icon
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .background(iconBackground, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier.size(24.dp)
                )
            }
            
            Spacer(modifier = Modifier.width(12.dp))
            
            // Content
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = title,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = description,
                    fontSize = 14.sp,
                    color = Color.Gray
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = timestamp,
                    fontSize = 12.sp,
                    color = Color.Gray
                )
            }
            
            // Unread Dot
            if (isUnread) {
                Spacer(modifier = Modifier.width(8.dp))
                Box(
                    modifier = Modifier
                        .size(8.dp)
                        .background(Color(0xFFFF8A50), CircleShape)
                        .align(Alignment.Top)
                )
            }
        }
    }
}

