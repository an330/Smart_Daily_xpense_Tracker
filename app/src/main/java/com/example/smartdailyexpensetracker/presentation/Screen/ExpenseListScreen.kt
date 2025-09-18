package com.example.smartdailyexpensetracker.presentation.Screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.smartdailyexpensetracker.domain.Expense
import com.example.smartdailyexpensetracker.presentation.ExpenseViewModal
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import kotlin.math.exp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ExpenseListScreen(viewModal: ExpenseViewModal= hiltViewModel(), onNavigate:(String)->Unit) {
    val expenses by viewModal.expense.collectAsState()
    val totalAmount = expenses.sumOf { it.amount }

    Scaffold(
        topBar = { TopAppBar(title = { Text("Expense List") }) },
        bottomBar = {
            Row(modifier = Modifier.fillMaxWidth().padding(8.dp),
            horizontalArrangement = Arrangement.SpaceEvenly) {
                 Button(onClick = {onNavigate(Screen.Entry.route)}) { Text("Add New") }
                Button(onClick = { onNavigate(Screen.Report.route) }) { Text("Reports") }
            }
        }
    ){padding->
        Column(modifier =  Modifier.padding(padding).fillMaxWidth().padding(16.dp)) {
            Text("Total Expenses Today: ₹$totalAmount", style = MaterialTheme.typography.titleMedium)
            if (expenses.isEmpty()){
                Text("No expenses yet.", Modifier.padding(top = 20.dp))
            }else{
                LazyColumn() {
                    items(expenses){expense->
                       ExpenseItem(expense)
                    }
                }
            }
        }
    }

}

@Composable
fun ExpenseItem(expense: Expense){
    val dateFormat = SimpleDateFormat("hh:mm a", Locale.getDefault())
    val time = dateFormat.format(Date(expense.timestamp))
    Card(
        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
         Column(modifier = Modifier.padding(12.dp)) {
             Text(expense.title, style = MaterialTheme.typography.titleMedium)
             Text("₹${expense.amount} | ${expense.category} | $time")
             expense.notes?.let { Text("Notes: $it") }
         }
    }
}