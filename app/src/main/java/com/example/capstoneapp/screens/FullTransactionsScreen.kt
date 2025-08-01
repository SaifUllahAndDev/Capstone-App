package com.example.capstoneapp.screens


import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import com.example.capstoneapp.repoViewLayer.ExpenseViewModel
import com.example.capstoneapp.screens.screenscomponents.TransactionCard
import com.example.capstoneapp.screens.transactionscreencomponents.TransactionScreenTopBar
import com.example.capstoneapp.ui.theme.AppBackground

@Composable
fun FullTransactionsScreen(
    viewModel: ExpenseViewModel ,
    onNavigateBack: () -> Unit
) {
    val allExpenses = viewModel.allExpenses.collectAsState().value
    val orderExpenses = allExpenses.sortedByDescending { it.date }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
                color = AppBackground
            )
    ) {
        TransactionScreenTopBar(
            onNavigateBack = {
                onNavigateBack()
            }
        )
        LazyColumn {
            items(orderExpenses) { order ->
                TransactionCard(
                    transaction = order
                )
            }
        }
    }
}