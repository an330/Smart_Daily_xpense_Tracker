package com.example.smartdailyexpensetracker.domain

import com.example.smartdailyexpensetracker.data.Entity.ExpenseEntity
import kotlinx.coroutines.flow.Flow

interface ExpenseRepository {
    fun getTodayExpenses():Flow<List<Expense>>
    suspend fun addExpense(expense: Expense)
    fun getExpensesBetween(start: Long, end: Long): Flow<List<ExpenseEntity>>
}