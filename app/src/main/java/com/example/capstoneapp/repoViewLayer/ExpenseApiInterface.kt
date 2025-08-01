package com.example.capstoneapp.repoViewLayer

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.capstoneapp.datalayer.Expense
import com.example.capstoneapp.datalayer.ExpenseType
import kotlinx.coroutines.flow.Flow

@Dao
interface ExpenseApiInterface {

    @Query("SELECT * FROM expenses_table")
    fun getAllExpenses() : Flow<List<Expense>>

    @Query("SELECT * FROM expenses_table WHERE date = :date")
    fun filterByDate(date : String) : Flow<List<Expense>>

    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun addExpense(expense: Expense)

    @Delete
    suspend fun deleteExpense(expense: Expense)

}