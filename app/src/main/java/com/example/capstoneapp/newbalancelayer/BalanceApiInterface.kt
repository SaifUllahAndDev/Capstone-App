package com.example.capstoneapp.newbalancelayer

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface BalanceApiInterface {

    @Query("SELECT * FROM balance_table WHERE id = 0")
    fun getBalance() : Flow<Balance?>

    @Insert
    suspend fun insertBalance(balance: Balance)

    @Query("UPDATE balance_table SET totalBalance = totalBalance + :plusVal WHERE id = 0")
    suspend fun plusBalance( plusVal : Int)

    @Query("UPDATE balance_table SET totalBalance = totalBalance - :minusVal WHERE id = 0")
    suspend fun minusBalance( minusVal : Int)

    @Query("UPDATE balance_table SET income = income + :plusVal WHERE id = 0")
    suspend fun plusIncome( plusVal: Int)

    @Query("UPDATE balance_table SET income = income - :minusVal WHERE id = 0")
    suspend fun minusIncome( minusVal: Int)

    @Query("UPDATE balance_table SET expense = expense + :plusVal WHERE id = 0")
    suspend fun plusExpense(plusVal: Int)

    @Query("UPDATE balance_table SET expense = expense - :minusVal WHERE id = 0")
    suspend fun minusExpense(minusVal: Int)


}