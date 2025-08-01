package com.example.capstoneapp.repoViewLayer

import com.example.capstoneapp.datalayer.Expense
import kotlinx.coroutines.flow.Flow


class ExpenseRepository(
    private val api : ExpenseApiInterface
)  {

    fun getAllExpenses() : Flow<List<Expense>> {
        return api.getAllExpenses()
    }

    suspend fun addExpense(expense: Expense) {
        api.addExpense(expense)
    }

    suspend fun deleteExpense(expense: Expense) {
        api.deleteExpense(expense)
    }
}