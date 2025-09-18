package com.example.smartdailyexpensetracker.domain

import com.example.smartdailyexpensetracker.data.Entity.ExpenseEntity
import kotlinx.coroutines.flow.Flow

class GetExpensesBetweenUseCase(private val repo: ExpenseRepository) {
    operator fun invoke(start: Long, end: Long): Flow<List<ExpenseEntity>> =
        repo.getExpensesBetween(start, end)
}