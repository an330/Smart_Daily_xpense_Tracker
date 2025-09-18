package com.example.smartdailyexpensetracker.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.smartdailyexpensetracker.data.Entity.ExpenseEntity
import kotlinx.coroutines.flow.Flow


@Dao
interface ExpenseDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertExpense(expenseEntity: ExpenseEntity)

    @Query("SELECT  * FROM expenses expenses WHERE date(timeStamp/1000,'unixepoch') = date('now')")
    fun getTodayExpenses(): Flow<List<ExpenseEntity>>

    @Query("SELECT * FROM expenses WHERE timestamp BETWEEN :start AND :end")
    fun getExpensesBetween(start: Long, end: Long): Flow<List<ExpenseEntity>>

    }
