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
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

data class Appointment(
    val id: String,
    val time: String,
    val date: String,
    val petName: String,
    val petBreed: String,
    val ownerName: String,
    val serviceType: String,
    val status: String,
    val statusColor: Color
)

@Composable
fun ClinicOwnerAppointmentsScreen(
    onBack: () -> Unit = {},
    onAppointmentClick: (String) -> Unit = {}
) {
    var selectedFilter by remember { mutableStateOf("Today") }
    
    val appointments = listOf(
        Appointment(
            id = "1",
            time = "09:00 AM",
            date = "Jan 25, 2025",
            petName = "Max",
            petBreed = "Golden Retriever",
            ownerName = "John Smith",
            serviceType = "Vaccination",
            status = "Confirmed",
            statusColor = Color(0xFF50C878)
        ),
        Appointment(
            id = "2",
            time = "10:30 AM",
            date = "Jan 25, 2025",
            petName = "Luna",
            petBreed = "Persian Cat",
            ownerName = "Emily Johnson",
            serviceType = "Checkup",
            status = "Pending",
            statusColor = Color(0xFFFF8A50)
        ),
        Appointment(
            id = "3",
            time = "02:00 PM",
            date = "Jan 25, 2025",
            petName = "Buddy",
            petBreed = "Beagle",
            ownerName = "Michael Brown",
            serviceType = "Dental Cleaning",
            status = "Confirmed",
            statusColor = Color(0xFF50C878)
        ),
        Appointment(
            id = "4",
            time = "03:30 PM",
            date = "Jan 25, 2025",
            petName = "Charlie",
            petBreed = "Labrador",
            ownerName = "Sarah Davis",
            serviceType = "Grooming",
            status = "Confirmed",
            statusColor = Color(0xFF50C878)
        ),
        Appointment(
            id = "5",
            time = "11:00 AM",
            date = "Jan 26, 2025",
            petName = "Milo",
            petBreed = "Siamese Cat",
            ownerName = "David Wilson",
            serviceType = "Vaccination",
            status = "Pending",
            statusColor = Color(0xFFFF8A50)
        ),
        Appointment(
            id = "6",
            time = "04:00 PM",
            date = "Jan 26, 2025",
            petName = "Bella",
            petBreed = "German Shepherd",
            ownerName = "Jessica Martinez",
            serviceType = "Checkup",
            status = "Confirmed",
            statusColor = Color(0xFF50C878)
        )
    )
    
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFFF8F3))
    ) {
        // Header
        HeaderSection(
            onBack = onBack
        )
        
        // Filter Tabs
        FilterTabs(
            selectedFilter = selectedFilter,
            onFilterSelected = { selectedFilter = it }
        )
        
        // Appointments List
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp)
        ) {
            Spacer(modifier = Modifier.height(16.dp))
            
            // Date Group Header
            Text(
                text = "Today - Jan 25, 2025",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF2B2B2B),
                modifier = Modifier.padding(bottom = 12.dp)
            )
            
            // Today's Appointments
            appointments.filter { it.date == "Jan 25, 2025" }.forEach { appointment ->
                AppointmentCard(
                    appointment = appointment,
                    onClick = { onAppointmentClick(appointment.id) }
                )
                Spacer(modifier = Modifier.height(12.dp))
            }
            
            Spacer(modifier = Modifier.height(16.dp))
            
            // Tomorrow's Appointments
            Text(
                text = "Tomorrow - Jan 26, 2025",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF2B2B2B),
                modifier = Modifier.padding(bottom = 12.dp)
            )
            
            appointments.filter { it.date == "Jan 26, 2025" }.forEach { appointment ->
                AppointmentCard(
                    appointment = appointment,
                    onClick = { onAppointmentClick(appointment.id) }
                )
                Spacer(modifier = Modifier.height(12.dp))
            }
            
            Spacer(modifier = Modifier.height(80.dp))
        }
    }
}

@Composable
fun HeaderSection(
    onBack: () -> Unit = {}
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color(0xFF4A90E2))
            .padding(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                IconButton(onClick = onBack) {
                    Icon(
                        imageVector = Icons.Default.ArrowBack,
                        contentDescription = "Back",
                        tint = Color.White,
                        modifier = Modifier.size(24.dp)
                    )
                }
                Text(
                    text = "Appointments",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
            }
        }
    }
}

@Composable
fun FilterTabs(
    selectedFilter: String,
    onFilterSelected: (String) -> Unit
) {
    val filters = listOf("Today", "Upcoming", "Past", "All")
    
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.White)
            .padding(horizontal = 16.dp, vertical = 12.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        filters.forEach { filter ->
            FilterChip(
                selected = selectedFilter == filter,
                onClick = { onFilterSelected(filter) },
                label = {
                    Text(
                        text = filter,
                        fontSize = 14.sp,
                        fontWeight = if (selectedFilter == filter) FontWeight.Bold else FontWeight.Normal
                    )
                },
                colors = FilterChipDefaults.filterChipColors(
                    selectedContainerColor = Color(0xFF4A90E2),
                    selectedLabelColor = Color.White,
                    containerColor = Color(0xFFF5F5F5),
                    labelColor = Color(0xFF2B2B2B)
                ),
                modifier = Modifier.weight(1f)
            )
        }
    }
}

@Composable
fun AppointmentCard(
    appointment: Appointment,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Time Column
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.width(60.dp)
            ) {
                Text(
                    text = appointment.time,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF4A90E2)
                )
                Text(
                    text = appointment.date.split(", ")[0],
                    fontSize = 12.sp,
                    color = Color.Gray
                )
            }
            
            // Divider
            Box(
                modifier = Modifier
                    .width(1.dp)
                    .fillMaxHeight()
                    .background(Color(0xFFE0E0E0))
            )
            
            // Appointment Details
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = appointment.petName,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF2B2B2B)
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "${appointment.petBreed} • ${appointment.serviceType}",
                    fontSize = 14.sp,
                    color = Color.Gray
                )
                Spacer(modifier = Modifier.height(4.dp))
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Person,
                        contentDescription = null,
                        tint = Color.Gray,
                        modifier = Modifier.size(14.dp)
                    )
                    Text(
                        text = appointment.ownerName,
                        fontSize = 12.sp,
                        color = Color.Gray
                    )
                }
            }
            
            // Status Badge
            Surface(
                shape = RoundedCornerShape(8.dp),
                color = appointment.statusColor.copy(alpha = 0.2f)
            ) {
                Text(
                    text = appointment.status,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Medium,
                    color = appointment.statusColor,
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                )
            }
        }
    }
}

