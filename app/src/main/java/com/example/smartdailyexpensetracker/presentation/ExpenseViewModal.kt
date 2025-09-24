package com.example.smartdailyexpensetracker.presentation

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.smartdailyexpensetracker.data.dao.ExpenseDao
import com.example.smartdailyexpensetracker.domain.AddExpenseUseCase
import com.example.smartdailyexpensetracker.domain.Expense
import com.example.smartdailyexpensetracker.domain.ExpenseRepository
import com.example.smartdailyexpensetracker.domain.GetExpensesBetweenUseCase
import com.example.smartdailyexpensetracker.domain.GetTodayExpenseUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import javax.inject.Inject


@HiltViewModel
class ExpenseViewModal@Inject constructor(
    private val addExpenseUseCase: AddExpenseUseCase,
    private val getTodayExpenseUseCase: GetTodayExpenseUseCase,
    private val getExpensesBetweenUseCase: GetExpensesBetweenUseCase
):ViewModel() {
    private val _expenses = MutableStateFlow<List<Expense>>(emptyList())
    val expense:StateFlow<List<Expense>> = _expenses

    private val _weeklyExpenses = MutableStateFlow<Map<String, Double>>(emptyMap())
    val weeklyExpenses: StateFlow<Map<String, Double>> = _weeklyExpenses

    init {

        viewModelScope.launch {
            getTodayExpenseUseCase().collect { list ->
                _expenses.value = list
            }
        }
        loadLast7DaysExpenses()

    }
    fun addExpense(expense: Expense) {
        viewModelScope.launch {
            Log.d("getttingExp","$expense")
            addExpenseUseCase(expense)

        }
    }
    private fun loadLast7DaysExpenses() {
        val now = System.currentTimeMillis()
        val sevenDaysAgo = now - 7 * 24 * 60 * 60 * 1000L

        viewModelScope.launch {
            getExpensesBetweenUseCase(sevenDaysAgo, now).collect { expenses ->
                val grouped = expenses.groupBy {
                    SimpleDateFormat("EEE", Locale.getDefault()).format(Date(it.timeStamp))
                }.mapValues { entry ->
                    entry.value.sumOf { it.amount }
                }

                val days = getLast7DaysLabels()
                _weeklyExpenses.value = days.associateWith { grouped[it] ?: 0.0 }

                Log.d("ReportData", "WeeklyExpenses: ${_weeklyExpenses.value}")
            }
        }
    }

    private fun getLast7DaysLabels(): List<String> {
        val calendar = java.util.Calendar.getInstance()
        val days = mutableListOf<String>()

        for (i in 6 downTo 0) {
            val day = calendar.clone() as java.util.Calendar
            day.add(java.util.Calendar.DAY_OF_YEAR, -i)
            days.add(SimpleDateFormat("EEE", Locale.getDefault()).format(day.time))
        }
        return days
    }

}