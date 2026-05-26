package com.example.g_work.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.FileDownload
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

data class Payslip(val id: Long, val month: String, val year: Int, val amount: Double)

@OptIn(Material3Api::class)
@Composable
fun PayslipsScreen(onBack: () -> Unit) {
    val mockedPayslips = listOf(
        Payslip(1, "Septembre", 2023, 2500.0),
        Payslip(2, "Août", 2023, 2500.0),
        Payslip(3, "Juillet", 2023, 2450.0),
        Payslip(4, "Juin", 2023, 2500.0)
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Mes Fiches de Paie") },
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
            items(mockedPayslips) { payslip ->
                PayslipItem(payslip)
            }
        }
    }
}

@Composable
fun PayslipItem(payslip: Payslip) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(text = "${payslip.month} ${payslip.year}", style = MaterialTheme.typography.titleMedium)
                Text(text = "Montant net: ${payslip.amount} €", style = MaterialTheme.typography.bodyMedium)
            }
            IconButton(onClick = { /* TODO: Download PDF */ }) {
                Icon(Icons.Default.FileDownload, contentDescription = "Télécharger")
            }
        }
    }
}
