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

data class Expense(val id: Long, val title: String, val date: String, val amount: Double, val status: String)

@OptIn(Material3Api::class)
@Composable
fun ExpensesScreen(onBack: () -> Unit) {
    val mockedExpenses = listOf(
        Expense(1, "Repas client", "2023-10-20", 45.50, "approved"),
        Expense(2, "Fournitures bureau", "2023-10-15", 22.00, "pending"),
        Expense(3, "Déplacement Lyon", "2023-10-05", 120.00, "rejected")
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Notes de Frais") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Retour")
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = { /* TODO: Nouvelle note de frais */ }) {
                Icon(Icons.Default.Add, contentDescription = "Ajouter une dépense")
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
            items(mockedExpenses) { expense ->
                ExpenseItem(expense)
            }
        }
    }
}

@Composable
fun ExpenseItem(expense: Expense) {
    val statusColor = when (expense.status) {
        "approved" -> Color(0xFF4CAF50)
        "pending" -> Color(0xFFFFC107)
        "rejected" -> Color(0xFFF44336)
        else -> MaterialTheme.colorScheme.onSurface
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
                Text(text = expense.title, style = MaterialTheme.typography.titleMedium)
                Text(text = "${expense.amount} €", style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.primary)
            }
            Spacer(modifier = Modifier.height(4.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(text = expense.date, style = MaterialTheme.typography.bodySmall)
                Text(
                    text = expense.status.replaceFirstChar { it.uppercase() },
                    color = statusColor,
                    style = MaterialTheme.typography.labelMedium
                )
            }
        }
    }
}
