package com.example.capstoneapp.screens

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.capstoneapp.newbalancelayer.BalanceDatabase
import com.example.capstoneapp.newbalancelayer.BalanceRepository
import com.example.capstoneapp.newbalancelayer.BalanceViewModel
import com.example.capstoneapp.repoViewLayer.ExpenseDatabase
import com.example.capstoneapp.repoViewLayer.ExpenseRepository
import com.example.capstoneapp.repoViewLayer.ExpenseViewModel
import com.example.capstoneapp.screens.screenscomponents.TopAppBar

sealed class Screens(val route : String) {
    object HomeScreen : Screens("home_screen")
    object FullTransactionsScreen : Screens("full_transactions_screen")
}

@Composable
fun MainNavScreen() {
    val context = LocalContext.current
    // Expense ViewModel .
    val expenseDb = ExpenseDatabase.getDatabase(context.applicationContext)
    val expenseRepo = ExpenseRepository(expenseDb.dao())
    val expenseViewModel = remember {
        ExpenseViewModel(expenseRepo)
    }
    //Balance ViewModel.
    val balanceDb = BalanceDatabase.getDatabase(context.applicationContext)
    val balanceRepo = BalanceRepository(balanceDb.dao())
    val balanceViewModel = remember {
        BalanceViewModel(balanceRepo)
    }


    val navController = rememberNavController()

    Scaffold(
        topBar = {
            TopAppBar()
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Screens.HomeScreen.route ,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(route = Screens.HomeScreen.route) {
                HomeScreen(
                    viewModel = expenseViewModel,
                    balanceViewModel = balanceViewModel,
                    onNavigateToFullTransactions = {
                        navController.navigate(Screens.FullTransactionsScreen.route)
                    }
                )
            }
            composable(route = Screens.FullTransactionsScreen.route) {
                FullTransactionsScreen(
                    viewModel = expenseViewModel,
                    onNavigateBack = {
                        navController.popBackStack()
                    }
                )
            }
        }
    }

}