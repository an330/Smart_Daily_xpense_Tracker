package com.example.smartdailyexpensetracker.di

import com.example.smartdailyexpensetracker.domain.AddExpenseUseCase
import com.example.smartdailyexpensetracker.domain.GetExpensesBetweenUseCase
import com.example.smartdailyexpensetracker.domain.GetTodayExpenseUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object UseCaseModule {

    @Provides
    @Singleton
    fun provideAddExpenseUseCase(repo: com.example.smartdailyexpensetracker.domain.ExpenseRepository): AddExpenseUseCase =
        AddExpenseUseCase(repo)

    @Provides
    @Singleton
    fun provideGetTodayExpenseUseCase(repo: com.example.smartdailyexpensetracker.domain.ExpenseRepository): GetTodayExpenseUseCase =
        GetTodayExpenseUseCase(repo)

    @Provides
    @Singleton
    fun provideGetExpensesBetweenUseCase(repo: com.example.smartdailyexpensetracker.domain.ExpenseRepository): GetExpensesBetweenUseCase =
        GetExpensesBetweenUseCase(repo)
}