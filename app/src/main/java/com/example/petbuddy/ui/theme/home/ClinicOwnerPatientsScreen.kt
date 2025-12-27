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

data class Patient(
    val id: String,
    val petName: String,
    val petBreed: String,
    val petAge: String,
    val petEmoji: String,
    val ownerName: String,
    val ownerPhone: String,
    val lastVisit: String,
    val nextAppointment: String?,
    val totalVisits: Int
)

@Composable
fun ClinicOwnerPatientsScreen(
    onBack: () -> Unit = {},
    onPatientClick: (String) -> Unit = {}
) {
    var searchQuery by remember { mutableStateOf("") }
    
    val patients = listOf(
        Patient(
            id = "1",
            petName = "Max",
            petBreed = "Golden Retriever",
            petAge = "3 years",
            petEmoji = "🐕",
            ownerName = "John Smith",
            ownerPhone = "(555) 123-4567",
            lastVisit = "Jan 15, 2025",
            nextAppointment = "Jan 25, 2025",
            totalVisits = 12
        ),
        Patient(
            id = "2",
            petName = "Luna",
            petBreed = "Persian Cat",
            petAge = "2 years",
            petEmoji = "🐱",
            ownerName = "Emily Johnson",
            ownerPhone = "(555) 234-5678",
            lastVisit = "Jan 10, 2025",
            nextAppointment = "Jan 25, 2025",
            totalVisits = 8
        ),
        Patient(
            id = "3",
            petName = "Buddy",
            petBreed = "Beagle",
            petAge = "4 years",
            petEmoji = "🐕",
            ownerName = "Michael Brown",
            ownerPhone = "(555) 345-6789",
            lastVisit = "Dec 20, 2024",
            nextAppointment = "Jan 25, 2025",
            totalVisits = 15
        ),
        Patient(
            id = "4",
            petName = "Charlie",
            petBreed = "Labrador",
            petAge = "5 years",
            petEmoji = "🐕",
            ownerName = "Sarah Davis",
            ownerPhone = "(555) 456-7890",
            lastVisit = "Jan 18, 2025",
            nextAppointment = "Jan 25, 2025",
            totalVisits = 20
        ),
        Patient(
            id = "5",
            petName = "Milo",
            petBreed = "Siamese Cat",
            petAge = "1 year",
            petEmoji = "🐱",
            ownerName = "David Wilson",
            ownerPhone = "(555) 567-8901",
            lastVisit = "Jan 12, 2025",
            nextAppointment = "Jan 26, 2025",
            totalVisits = 5
        ),
        Patient(
            id = "6",
            petName = "Bella",
            petBreed = "German Shepherd",
            petAge = "6 years",
            petEmoji = "🐕",
            ownerName = "Jessica Martinez",
            ownerPhone = "(555) 678-9012",
            lastVisit = "Jan 20, 2025",
            nextAppointment = "Jan 26, 2025",
            totalVisits = 18
        ),
        Patient(
            id = "7",
            petName = "Rocky",
            petBreed = "Bulldog",
            petAge = "2 years",
            petEmoji = "🐕",
            ownerName = "Robert Taylor",
            ownerPhone = "(555) 789-0123",
            lastVisit = "Dec 15, 2024",
            nextAppointment = null,
            totalVisits = 6
        ),
        Patient(
            id = "8",
            petName = "Whiskers",
            petBreed = "Maine Coon",
            petAge = "3 years",
            petEmoji = "🐱",
            ownerName = "Lisa Anderson",
            ownerPhone = "(555) 890-1234",
            lastVisit = "Jan 8, 2025",
            nextAppointment = null,
            totalVisits = 10
        )
    )
    
    val filteredPatients = if (searchQuery.isBlank()) {
        patients
    } else {
        patients.filter {
            it.petName.contains(searchQuery, ignoreCase = true) ||
            it.ownerName.contains(searchQuery, ignoreCase = true) ||
            it.petBreed.contains(searchQuery, ignoreCase = true)
        }
    }
    
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFFF8F3))
    ) {
        // Header
        PatientsHeaderSection(
            onBack = onBack
        )
        
        // Search Bar
        PatientsSearchBarSection(
            searchQuery = searchQuery,
            onSearchQueryChange = { searchQuery = it }
        )
        
        // Stats Summary
        PatientsStatsSummarySection(
            totalPatients = patients.size,
            upcomingAppointments = patients.count { it.nextAppointment != null }
        )
        
        // Patients List
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp)
        ) {
            Spacer(modifier = Modifier.height(16.dp))
            
            if (filteredPatients.isEmpty()) {
                EmptyStateSection()
            } else {
                filteredPatients.forEach { patient ->
                    PatientCard(
                        patient = patient,
                        onClick = { onPatientClick(patient.id) }
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                }
            }
            
            Spacer(modifier = Modifier.height(80.dp))
        }
    }
}

@Composable
fun PatientsHeaderSection(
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
                    text = "Patients",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
            }
        }
    }
}

@Composable
fun PatientsSearchBarSection(
    searchQuery: String,
    onSearchQueryChange: (String) -> Unit
) {
    OutlinedTextField(
        value = searchQuery,
        onValueChange = onSearchQueryChange,
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 12.dp),
        placeholder = { Text("Search patients, owners, or breeds...") },
        leadingIcon = {
            Icon(
                imageVector = Icons.Default.Search,
                contentDescription = "Search",
                tint = Color.Gray
            )
        },
        trailingIcon = {
            if (searchQuery.isNotEmpty()) {
                IconButton(onClick = { onSearchQueryChange("") }) {
                    Icon(
                        imageVector = Icons.Default.Info,
                        contentDescription = "Clear",
                        tint = Color.Gray,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }
        },
        singleLine = true,
        shape = RoundedCornerShape(12.dp),
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = Color(0xFF4A90E2),
            unfocusedBorderColor = Color(0xFFE0E0E0)
        )
    )
}

@Composable
fun PatientsStatsSummarySection(
    totalPatients: Int,
    upcomingAppointments: Int
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        StatSummaryCard(
            title = "Total Patients",
            value = totalPatients.toString(),
            color = Color(0xFF4A90E2),
            modifier = Modifier.weight(1f)
        )
        
        StatSummaryCard(
            title = "Upcoming",
            value = upcomingAppointments.toString(),
            color = Color(0xFF50C878),
            modifier = Modifier.weight(1f)
        )
    }
}

@Composable
fun StatSummaryCard(
    title: String,
    value: String,
    color: Color,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = value,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = color
            )
            Text(
                text = title,
                fontSize = 12.sp,
                color = Color.Gray
            )
        }
    }
}

@Composable
fun PatientCard(
    patient: Patient,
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
            // Pet Avatar
            Box(
                modifier = Modifier
                    .size(64.dp)
                    .background(Color(0xFFF5F5F5), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = patient.petEmoji,
                    fontSize = 32.sp
                )
            }
            
            // Patient Details
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = patient.petName,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF2B2B2B)
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "${patient.petBreed} • ${patient.petAge}",
                    fontSize = 14.sp,
                    color = Color.Gray
                )
                Spacer(modifier = Modifier.height(6.dp))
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
                        text = patient.ownerName,
                        fontSize = 12.sp,
                        color = Color.Gray
                    )
                }
                Spacer(modifier = Modifier.height(4.dp))
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Info,
                        contentDescription = null,
                        tint = Color.Gray,
                        modifier = Modifier.size(14.dp)
                    )
                    Text(
                        text = "Last visit: ${patient.lastVisit}",
                        fontSize = 12.sp,
                        color = Color.Gray
                    )
                }
            }
            
            // Right Side Info
            Column(
                horizontalAlignment = Alignment.End
            ) {
                if (patient.nextAppointment != null) {
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = Color(0xFF4A90E2).copy(alpha = 0.2f)
                    ) {
                        Text(
                            text = "Next: ${patient.nextAppointment}",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Medium,
                            color = Color(0xFF4A90E2),
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                        )
                    }
                }
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "${patient.totalVisits} visits",
                    fontSize = 12.sp,
                    color = Color.Gray
                )
            }
        }
    }
}

@Composable
fun EmptyStateSection() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 48.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "🔍",
            fontSize = 64.sp
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = "No patients found",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF2B2B2B)
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = "Try adjusting your search",
            fontSize = 14.sp,
            color = Color.Gray
        )
    }
}

