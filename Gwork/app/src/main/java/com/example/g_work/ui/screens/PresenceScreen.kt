package com.example.g_work.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.g_work.data.model.Attendance

@OptIn(Material3Api::class)
@Composable
fun PresenceScreen(onBack: () -> Unit) {
    val mockedAttendances = listOf(
        Attendance(1, "2023-10-25", "08:00", "17:00", "Present"),
        Attendance(2, "2023-10-24", "08:15", "17:05", "Present"),
        Attendance(3, "2023-10-23", "08:05", "16:55", "Present"),
        Attendance(4, "2023-10-22", null, null, "Absent"),
        Attendance(5, "2023-10-21", "09:00", "18:00", "Present")
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Historique de Présence") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Retour")
                    }
                }
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(mockedAttendances) { attendance ->
                AttendanceItem(attendance)
            }
        }
    }
}

@Composable
fun AttendanceItem(attendance: Attendance) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(text = attendance.date, style = MaterialTheme.typography.titleMedium)
                Text(
                    text = attendance.status,
                    color = if (attendance.status == "Present") MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.error
                )
            }
            Spacer(modifier = Modifier.height(4.dp))
            if (attendance.check_in != null && attendance.check_out != null) {
                Text(text = "Entrée: ${attendance.check_in} | Sortie: ${attendance.check_out}")
            } else {
                Text(text = "Aucun enregistrement")
            }
        }
    }
}
