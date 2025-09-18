package com.example.smartdailyexpensetracker.di.database

import android.content.Context
import androidx.room.Room
import com.example.smartdailyexpensetracker.data.dao.ExpenseDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DataBaseModule {

    @Provides
    @Singleton
    fun provideExpenseDatabase(@ApplicationContext appContext: Context):ExpenseDataBase{
      return Room.databaseBuilder(
          appContext,
          ExpenseDataBase::class.java,
          "expense_database"

      )   .fallbackToDestructiveMigration()
          .build()
    }

    @Provides
    fun provideExpenseDao(dataBase: ExpenseDataBase):ExpenseDao{
        return dataBase.expenseDao()
    }
}