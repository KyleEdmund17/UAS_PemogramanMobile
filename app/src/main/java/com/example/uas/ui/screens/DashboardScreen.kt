package com.example.uas.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccessTime
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Medication
import androidx.compose.material.icons.filled.NotificationsNone
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuAnchorType
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.uas.model.Medicine
import com.example.uas.model.MedicineStatus
import com.example.uas.ui.theme.AppBgEnd
import com.example.uas.ui.theme.AppBgStart
import com.example.uas.ui.theme.AppPurpleLight
import com.example.uas.ui.theme.AppPurplePrimary
import com.example.uas.ui.theme.CardBg
import com.example.uas.ui.theme.StatusMissedBg
import com.example.uas.ui.theme.StatusUpcomingBg
import com.example.uas.ui.theme.TextDark
import com.example.uas.ui.theme.TextMuted

// Sample Days structure for horizontal strip
data class DayItem(
    val dateNumber: String,
    val dayName: String,
    val isSelected: Boolean = false
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardScreen() {
    // Initial sample list of medicines matching reference image
    val medicineList = remember {
        mutableStateListOf(
            Medicine(name = "Aspirin", time = "3:00pm", status = MedicineStatus.MISSED),
            Medicine(name = "Lisinopril", time = "5:30pm", status = MedicineStatus.UPCOMING),
            Medicine(name = "Amoxicillin", time = "8:00pm", status = MedicineStatus.INTAKE),
            Medicine(name = "Metoprolol", time = "8:20pm", status = MedicineStatus.INTAKE)
        )
    }

    // Days list for strip selector
    var selectedDayIndex by remember { mutableIntStateOf(0) }
    val days = listOf(
        DayItem("14", "Mon"),
        DayItem("15", "Tue"),
        DayItem("16", "Wed"),
        DayItem("17", "Thu"),
        DayItem("18", "Fri")
    )

    // Active bottom tab index
    var selectedTab by remember { mutableIntStateOf(2) }

    // Dialog state for adding medicine
    var showAddDialog by remember { mutableStateOf(false) }

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(
                onClick = { showAddDialog = true },
                containerColor = AppPurplePrimary,
                contentColor = Color.White,
                shape = CircleShape,
                modifier = Modifier.padding(bottom = 60.dp)
            ) {
                Icon(Icons.Default.Add, contentDescription = "Tambah Obat")
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(
                    brush = Brush.verticalGradient(
                        colors = listOf(AppBgStart, AppBgEnd)
                    )
                )
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 20.dp)
            ) {
                Spacer(modifier = Modifier.height(16.dp))

                // Header Profile & Notification
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        // Avatar placeholder
                        Box(
                            modifier = Modifier
                                .size(48.dp)
                                .clip(CircleShape)
                                .background(Color.White.copy(alpha = 0.9f)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.Person,
                                contentDescription = "User Avatar",
                                tint = AppPurplePrimary,
                                modifier = Modifier.size(32.dp)
                            )
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Text(
                            text = "Hello, Liam!",
                            fontSize = 22.sp,
                            fontWeight = FontWeight.Bold,
                            color = TextDark
                        )
                    }

                    // Bell Notification Button
                    Box(
                        modifier = Modifier
                            .size(44.dp)
                            .clip(CircleShape)
                            .background(Color.White)
                            .clickable { },
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.NotificationsNone,
                            contentDescription = "Notification",
                            tint = AppPurplePrimary,
                            modifier = Modifier.size(24.dp)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(20.dp))

                // Section Title: Schedule
                Text(
                    text = "Schedule",
                    fontSize = 32.sp,
                    fontWeight = FontWeight.Bold,
                    color = TextDark
                )

                Spacer(modifier = Modifier.height(16.dp))

                // Date Pill "Dec 14, 2023"
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(20.dp))
                        .background(Color.White)
                        .padding(horizontal = 18.dp, vertical = 10.dp)
                ) {
                    Text(
                        text = "Dec 14, 2023",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Medium,
                        color = TextDark
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Horizontal Days Strip
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    items(days.size) { index ->
                        val day = days[index]
                        val isSelected = index == selectedDayIndex

                        Box(
                            modifier = Modifier
                                .width(64.dp)
                                .height(84.dp)
                                .clip(RoundedCornerShape(32.dp))
                                .background(
                                    if (isSelected) Color.White
                                    else Color.White.copy(alpha = 0.35f)
                                )
                                .clickable { selectedDayIndex = index },
                            contentAlignment = Alignment.Center
                        ) {
                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.Center
                            ) {
                                Text(
                                    text = day.dateNumber,
                                    fontSize = 20.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = if (isSelected) AppPurplePrimary else TextDark
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = day.dayName,
                                    fontSize = 14.sp,
                                    color = if (isSelected) TextDark else TextMuted
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                // Medicine List Cards Container
                LazyColumn(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    contentPadding = PaddingValues(bottom = 90.dp)
                ) {
                    items(medicineList, key = { it.id }) { medicine ->
                        MedicineCardItem(
                            medicine = medicine,
                            onToggleTaken = {
                                val index = medicineList.indexOfFirst { m -> m.id == medicine.id }
                                if (index != -1) {
                                    val current = medicineList[index]
                                    medicineList[index] = current.copy(
                                        isTaken = !current.isTaken,
                                        status = if (!current.isTaken) MedicineStatus.INTAKE else MedicineStatus.UPCOMING
                                    )
                                }
                            }
                        )
                    }
                }
            }

            // Floating Custom Bottom Navigation Bar
            CustomBottomNavigationBar(
                selectedTab = selectedTab,
                onTabSelected = { selectedTab = it },
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(bottom = 16.dp)
            )

            // Add Medicine Dialog
            if (showAddDialog) {
                AddMedicineDialog(
                    onDismiss = { showAddDialog = false },
                    onAddMedicine = { name, time, status ->
                        medicineList.add(
                            Medicine(
                                name = name,
                                time = time,
                                status = status
                            )
                        )
                        showAddDialog = false
                    }
                )
            }
        }
    }
}

@Composable
fun MedicineCardItem(
    medicine: Medicine,
    onToggleTaken: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = CardBg),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            // Pill Icon
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(CircleShape)
                    .background(AppPurpleLight),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.Medication,
                    contentDescription = "Pill Icon",
                    tint = AppPurplePrimary,
                    modifier = Modifier.size(26.dp)
                )
            }

            Spacer(modifier = Modifier.width(12.dp))

            // Medicine Name & Subtitle
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = medicine.name,
                    fontSize = 17.sp,
                    fontWeight = FontWeight.Bold,
                    color = TextDark
                )
                Text(
                    text = "~~~",
                    fontSize = 12.sp,
                    color = AppPurplePrimary,
                    fontWeight = FontWeight.Bold
                )
            }

            // Status Badge & Time
            Column(
                horizontalAlignment = Alignment.End,
                modifier = Modifier.padding(end = 12.dp)
            ) {
                when (medicine.status) {
                    MedicineStatus.MISSED -> {
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(12.dp))
                                .background(StatusMissedBg)
                                .padding(horizontal = 10.dp, vertical = 4.dp)
                        ) {
                            Text(
                                text = "Missed",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = Color.White
                            )
                        }
                    }

                    MedicineStatus.UPCOMING -> {
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(12.dp))
                                .background(StatusUpcomingBg)
                                .padding(horizontal = 10.dp, vertical = 4.dp)
                        ) {
                            Text(
                                text = "Upcoming",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = Color.White
                            )
                        }
                    }

                    MedicineStatus.INTAKE -> {
                        Text(
                            text = "Intake",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Medium,
                            color = TextMuted
                        )
                    }
                }

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = medicine.time,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold,
                    color = TextDark
                )
            }

            // Action Plus / Done Button
            IconButton(
                onClick = onToggleTaken,
                modifier = Modifier.size(32.dp)
            ) {
                Icon(
                    imageVector = if (medicine.isTaken) Icons.Default.Check else Icons.Default.Add,
                    contentDescription = "Action",
                    tint = if (medicine.isTaken) StatusUpcomingBg else AppPurplePrimary,
                    modifier = Modifier.size(22.dp)
                )
            }
        }
    }
}

@Composable
fun CustomBottomNavigationBar(
    selectedTab: Int,
    onTabSelected: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(32.dp))
            .background(Color.White.copy(alpha = 0.95f))
            .padding(horizontal = 12.dp, vertical = 8.dp)
    ) {
        Row(
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Home Tab (0)
            BottomNavItem(
                isSelected = selectedTab == 0,
                icon = Icons.Default.Home,
                contentDescription = "Home",
                onClick = { onTabSelected(0) }
            )

            // Calendar Tab (1)
            BottomNavItem(
                isSelected = selectedTab == 1,
                icon = Icons.Default.DateRange,
                contentDescription = "Calendar",
                onClick = { onTabSelected(1) }
            )

            // Clock Tab (2 - Active in reference)
            BottomNavItem(
                isSelected = selectedTab == 2,
                icon = Icons.Default.AccessTime,
                contentDescription = "Clock",
                onClick = { onTabSelected(2) }
            )
        }
    }
}

@Composable
fun BottomNavItem(
    isSelected: Boolean,
    icon: ImageVector,
    contentDescription: String,
    onClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .size(48.dp)
            .clip(CircleShape)
            .background(if (isSelected) AppPurplePrimary else Color.Transparent)
            .clickable { onClick() },
        contentAlignment = Alignment.Center
    ) {
        Icon(
            imageVector = icon,
            contentDescription = contentDescription,
            tint = if (isSelected) Color.White else TextDark,
            modifier = Modifier.size(24.dp)
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddMedicineDialog(
    onDismiss: () -> Unit,
    onAddMedicine: (name: String, time: String, status: MedicineStatus) -> Unit
) {
    var name by remember { mutableStateOf("") }
    var time by remember { mutableStateOf("8:00pm") }
    var expanded by remember { mutableStateOf(false) }
    var selectedStatus by remember { mutableStateOf(MedicineStatus.UPCOMING) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(
                text = "Tambah Obat Baru",
                fontWeight = FontWeight.Bold,
                fontSize = 20.sp
            )
        },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                OutlinedTextField(
                    value = name,
                    onValueChange = { name = it },
                    label = { Text("Nama Obat") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                OutlinedTextField(
                    value = time,
                    onValueChange = { time = it },
                    label = { Text("Jam Minum (misal: 8:00pm)") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                // Dropdown for status
                ExposedDropdownMenuBox(
                    expanded = expanded,
                    onExpandedChange = { expanded = !expanded }
                ) {
                    OutlinedTextField(
                        value = selectedStatus.name,
                        onValueChange = {},
                        readOnly = true,
                        label = { Text("Status") },
                        trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
                        modifier = Modifier
                            .menuAnchor(ExposedDropdownMenuAnchorType.PrimaryNotEditable)
                            .fillMaxWidth()
                    )
                    ExposedDropdownMenu(
                        expanded = expanded,
                        onDismissRequest = { expanded = false }
                    ) {
                        MedicineStatus.entries.forEach { status ->
                            DropdownMenuItem(
                                text = { Text(status.name) },
                                onClick = {
                                    selectedStatus = status
                                    expanded = false
                                }
                            )
                        }
                    }
                }
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    if (name.isNotBlank()) {
                        onAddMedicine(name, time, selectedStatus)
                    }
                },
                colors = ButtonDefaults.buttonColors(containerColor = AppPurplePrimary)
            ) {
                Text("Simpan", color = Color.White)
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Batal", color = TextMuted)
            }
        }
    )
}

@Preview(showBackground = true)
@Composable
fun DashboardScreenPreview() {
    DashboardScreen()
}
