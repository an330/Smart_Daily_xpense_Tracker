package com.example.smartdailyexpensetracker.domain

import javax.inject.Inject

class AddExpenseUseCase@Inject() constructor(
    private val expenseRepo:ExpenseRepository
) {
    suspend operator fun invoke(expense: Expense){
        expenseRepo.addExpense(expense)
    }
}