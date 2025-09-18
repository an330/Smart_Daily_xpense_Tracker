package com.example.smartdailyexpensetracker.data.repository

import android.util.Log
import com.example.smartdailyexpensetracker.data.Entity.ExpenseEntity
import com.example.smartdailyexpensetracker.data.dao.ExpenseDao
import com.example.smartdailyexpensetracker.domain.Expense
import com.example.smartdailyexpensetracker.domain.ExpenseRepository
import com.example.smartdailyexpensetracker.domain.toDomain
import com.example.smartdailyexpensetracker.domain.toEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class ExpenseRepositoryImpl@Inject constructor(
    private val expenseDao: ExpenseDao
):ExpenseRepository{
    override fun getTodayExpenses(): Flow<List<Expense>> =
        expenseDao.getTodayExpenses().map { list ->
            Log.d("DBCheck", "Expenses = $list")
            list.map { it.toDomain() }
        }


    override suspend fun addExpense(expense: Expense) {
        Log.d("gettingExpense","$expense")
        expenseDao.insertExpense(expense.toEntity())
    }

    override fun getExpensesBetween(start: Long, end: Long) =
        expenseDao.getExpensesBetween(start, end)

}