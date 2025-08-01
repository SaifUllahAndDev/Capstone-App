package com.example.capstoneapp.newbalancelayer

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class BalanceViewModel(
    private val repo : BalanceRepository
) : ViewModel() {

    init {
        viewModelScope.launch {
            repo.getBalance().collect { balance ->
                if (balance == null) {
                    repo.insertBalance(Balance(0,0,0,0))
                }
            }
        }
    }

    val balance  = repo.getBalance()

    val wholeBalance = balance.map { it?.totalBalance }.stateIn(
        scope = viewModelScope ,
        started = SharingStarted.WhileSubscribed(5000) ,
        initialValue = 0

    )
    val totalIncome = balance.map { it?.income }.stateIn(
        scope = viewModelScope ,
        started = SharingStarted.WhileSubscribed(5000) ,
        initialValue = 0
    )
    val totalExpense = balance.map { it?.expense }.stateIn(
        scope = viewModelScope ,
        started = SharingStarted.WhileSubscribed(5000) ,
        initialValue = 0
    )

    fun plusBalance(plusVal : Int) {
        viewModelScope.launch {
            repo.plusBalance(plusVal)
        }
    }
    fun minusBalance(plusVal : Int) {
        viewModelScope.launch {
            repo.minusBalance(plusVal)
        }
    }
    fun plusIncome(plusVal : Int) {
        viewModelScope.launch {
            repo.plusIncome(plusVal)
        }
    }

    fun minusIncome(minusVal : Int) {
        viewModelScope.launch {
            repo.minusIncome(minusVal)
        }
    }
    fun plusExpense(plusVal : Int) {
        viewModelScope.launch {
            repo.plusExpense(plusVal)
        }
    }

    fun minusExpense(minusVal : Int) {
        viewModelScope.launch {
            repo.minusExpense(minusVal)
        }
    }

}