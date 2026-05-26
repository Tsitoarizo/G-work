package com.example.g_work.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.g_work.data.model.Leave

@OptIn(Material3Api::class)
@Composable
fun LeavesScreen(onBack: () -> Unit) {
    val mockedLeaves = listOf(
        Leave(1, "Congé annuel", "2023-11-01", "2023-11-05", "approved", "Vacances en famille"),
        Leave(2, "Maladie", "2023-10-10", "2023-10-11", "approved", "Grippe"),
        Leave(3, "Congé exceptionnel", "2023-12-20", "2023-12-22", "pending", "Mariage"),
        Leave(4, "Congé annuel", "2023-08-01", "2023-08-15", "rejected", "Période de forte activité")
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Mes Congés") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Retour")
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = { /* TODO: Formulaire demande congé */ }) {
                Icon(Icons.Default.Add, contentDescription = "Demander un congé")
            }
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(mockedLeaves) { leave ->
                LeaveItem(leave)
            }
        }
    }
}

@Composable
fun LeaveItem(leave: Leave) {
    val statusColor = when (leave.status) {
        "approved" -> Color(0xFF4CAF50)
        "pending" -> Color(0xFFFFC107)
        "rejected" -> Color(0xFFF44336)
        else -> MaterialTheme.colorScheme.onSurface
    }

    val statusText = when (leave.status) {
        "approved" -> "Approuvé"
        "pending" -> "En attente"
        "rejected" -> "Refusé"
        else -> leave.status
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(text = leave.type, style = MaterialTheme.typography.titleMedium)
                Surface(
                    color = statusColor.copy(alpha = 0.1f),
                    shape = MaterialTheme.shapes.small
                ) {
                    Text(
                        text = statusText,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                        color = statusColor,
                        style = MaterialTheme.typography.labelMedium
                    )
                }
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = "Du ${leave.start_date} au ${leave.end_date}", style = MaterialTheme.typography.bodyMedium)
            if (!leave.reason.isNullOrEmpty()) {
                Spacer(modifier = Modifier.height(4.dp))
                Text(text = "Motif: ${leave.reason}", style = MaterialTheme.typography.bodySmall)
            }
        }
    }
}
