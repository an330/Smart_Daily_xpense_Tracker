package com.example.smartdailyexpensetracker.domain

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class GetTodayExpenseUseCase@Inject constructor(
    private val repository: ExpenseRepository
){
    suspend operator fun invoke():Flow<List<Expense>>{
        return repository.getTodayExpenses()
    }

}