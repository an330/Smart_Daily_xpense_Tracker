package com.example.smartdailyexpensetracker.domain

import com.example.smartdailyexpensetracker.data.Entity.ExpenseEntity

data class Expense(
    val id:Int = 0,
    val title:String,
    val amount:Double,
    val category:String,
    val notes:String?,
    val receipntImageUri:String?,
    val timestamp:Long
)

fun ExpenseEntity.toDomain(): Expense {
    return Expense(
        id = this.id,
        title = this.title,
        amount = this.amount,
        category = this.category,
        notes = this.notes,
        receipntImageUri = this.reciptImageUri,
        timestamp = this.timeStamp
    )
}

    fun Expense.toEntity():ExpenseEntity{
        return ExpenseEntity (
            id = id,
            title = title,
            amount = amount,
            notes = notes,
            category = category,
            reciptImageUri = receipntImageUri,
            timeStamp = timestamp
        )
    }
