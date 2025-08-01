package com.example.capstoneapp.newbalancelayer

import kotlinx.coroutines.flow.Flow

class BalanceRepository(
    private  val api : BalanceApiInterface
) {

    fun getBalance() : Flow<Balance?> {
        return api.getBalance()
    }

    suspend fun insertBalance(balance: Balance) {
        api.insertBalance(balance)
    }

    suspend fun plusBalance(plusVal : Int) {
        api.plusBalance(plusVal)
    }

    suspend fun minusBalance(minusVal : Int) {
        api.minusBalance(minusVal)
    }

    suspend fun plusIncome(plusInc : Int) {
        api.plusIncome(plusInc)
    }

    suspend fun minusIncome(minusInc : Int) {
        api.minusIncome(minusInc)
    }

    suspend fun plusExpense(plusExp : Int) {
        api.plusExpense(plusExp)
    }

    suspend fun minusExpense(minusExp : Int) {
        api.minusExpense(minusExp)
    }
}