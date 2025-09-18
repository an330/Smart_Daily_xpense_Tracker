package com.example.smartdailyexpensetracker.presentation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.smartdailyexpensetracker.presentation.Screen.Screen
import androidx.compose.foundation.Canvas
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import androidx.hilt.navigation.compose.hiltViewModel


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ExpenseReportScreen(
    viewModel: ExpenseViewModal = hiltViewModel(),
    onNavigate: (String) -> Unit
) {
    val weeklyExpenses by viewModel.weeklyExpenses.collectAsState()

    Scaffold(
        topBar = { TopAppBar(title = { Text("Reports (Last 7 Days)") }) },
        bottomBar = {
            Row(
                Modifier.fillMaxWidth().padding(8.dp),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                Button(onClick = { onNavigate(Screen.Entry.route) }) { Text("Add Expense") }
                Button(onClick = { onNavigate(Screen.List.route) }) { Text("View List") }
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .padding(16.dp)
        ) {
            Text("Daily Totals", style = MaterialTheme.typography.titleMedium)

            Spacer(Modifier.height(16.dp))

            if (weeklyExpenses.isEmpty()) {
                Text("No data available.")
            } else {
                BarChart(data = weeklyExpenses)
            }
        }
    }
}

@Composable
fun BarChart(data: Map<String, Double>) {
    val max = data.values.maxOrNull() ?: 1.0

    Row(
        Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceEvenly
    ) {
        data.forEach { (day, value) ->
            Column(
                horizontalAlignment = androidx.compose.ui.Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Bottom,
                modifier = Modifier.height(180.dp)
            ) {
                Text(text = "₹${value.toInt()}")

                Canvas(
                    modifier = Modifier
                        .height(120.dp)
                        .width(24.dp)
                ) {
                    val barHeight = (value / max).toFloat() * size.height
                    drawRect(
                        color = Color(0xFF4CAF50),
                        size = size.copy(height = barHeight)
                    )
                }

                Text(text = day)
            }
        }
    }
}