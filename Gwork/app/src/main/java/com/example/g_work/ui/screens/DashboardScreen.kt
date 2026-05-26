package com.example.g_work.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp

data class DashboardItem(val title: String, val icon: ImageVector, val route: String)

@OptIn(Material3Api::class)
@Composable
fun DashboardScreen(
    onNavigate: (String) -> Unit
) {
    val items = listOf(
        DashboardItem("Présence", Icons.Default.CheckCircle, "presence"),
        DashboardItem("Congés", Icons.Default.DateRange, "leaves"),
        DashboardItem("Fiches de paie", Icons.Default.Description, "payslips"),
        DashboardItem("Frais", Icons.Default.AttachMoney, "expenses"),
        DashboardItem("Dashboard RH", Icons.Default.AdminPanelSettings, "rh_dashboard")
    )

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("G-Work Dashboard") })
        }
    ) { padding ->
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            contentPadding = PaddingValues(16.dp),
            modifier = Modifier.padding(padding),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(items) { item ->
                DashboardCard(item) {
                    onNavigate(item.route)
                }
            }
        }
    }
}

@Composable
fun DashboardCard(item: DashboardItem, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(120.dp)
            .clickable { onClick() },
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Icon(
                imageVector = item.icon, 
                contentDescription = item.title, 
                modifier = Modifier.size(48.dp)
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = item.title, style = MaterialTheme.typography.titleMedium)
        }
    }
}
