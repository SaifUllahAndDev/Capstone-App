package com.example.capstoneapp.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.SnackbarResult
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.capstoneapp.datalayer.Category
import com.example.capstoneapp.datalayer.Expense
import com.example.capstoneapp.datalayer.ExpenseType
import com.example.capstoneapp.newbalancelayer.BalanceViewModel
import com.example.capstoneapp.repoViewLayer.ExpenseViewModel
import com.example.capstoneapp.screens.screenscomponents.AlertDialog
import com.example.capstoneapp.screens.screenscomponents.BalanceCard
import com.example.capstoneapp.screens.screenscomponents.TransactionsList
import com.example.capstoneapp.ui.theme.AppBackground
import com.example.capstoneapp.ui.theme.FabColor
import com.example.capstoneapp.ui.theme.FabIconColor
import com.example.capstoneapp.ui.theme.LabelTextColor
import com.example.capstoneapp.ui.theme.Pink80
import kotlinx.coroutines.launch


@Composable
fun HomeScreen(
    viewModel: ExpenseViewModel,
    balanceViewModel : BalanceViewModel ,
    onNavigateToFullTransactions : () -> Unit
) {
    val allExpenses by viewModel.allExpenses.collectAsState()
    var showDialog by remember { mutableStateOf(false) }
    var inputAmount by remember { mutableStateOf("") }
    var inputDescription by remember { mutableStateOf("") }
    var priorityType by remember { mutableStateOf(ExpenseType.INCOME) }
    var catType by remember { mutableStateOf(Category.OTHERS) }

    // Balance View Model .
    val totalBalance by balanceViewModel.wholeBalance.collectAsState()
    val totalIncome by balanceViewModel.totalIncome.collectAsState()
    val totalExpense by balanceViewModel.totalExpense.collectAsState()

    // Undo SnackBar
    val coroutineScope = rememberCoroutineScope()
    val snackBarHostState = remember { SnackbarHostState() }

    Box(
        modifier = Modifier.background(
            color = FabIconColor
        )
    ){
        Column(
            modifier = Modifier
                .fillMaxSize()
        ) {
            BalanceCard(
                balance = totalBalance  ,
                income = totalIncome  ,
                expense = totalExpense
            )
            TransactionsList(
                transactions = allExpenses ,
                onClick = { onNavigateToFullTransactions() }
            )
        }
        if (showDialog) {
            AlertDialog(
                amount = inputAmount ,
                description = inputDescription ,
                onConfirm = { amount , description , type , category ->
                    val addingAmount = amount.toInt()
                    val currentTimeDate = viewModel.setDateAndTime()
                    viewModel.addExpense(
                        Expense(
                            amount = addingAmount ,
                            description =  description ,
                            type = type ,
                            date = currentTimeDate ,
                            category = category
                    ) )
                    if (type == ExpenseType.INCOME) {
                        balanceViewModel.plusBalance(addingAmount)
                        balanceViewModel.plusIncome(addingAmount)
                    }
                    else {
                        balanceViewModel.minusBalance(addingAmount)
                        balanceViewModel.plusExpense(addingAmount)
                    }
                    showDialog = false
                    coroutineScope.launch {
                        val result = snackBarHostState.showSnackbar(
                            message = "Transaction done" ,
                            actionLabel = "Undo transaction" ,
                            duration = SnackbarDuration.Long
                        )
                        if (result == SnackbarResult.ActionPerformed) {
                            val lastExpense = allExpenses.last()
                            viewModel.deleteExpense(lastExpense)
                            if (lastExpense.type == ExpenseType.INCOME) {
                                balanceViewModel.minusBalance(lastExpense.amount)
                                balanceViewModel.minusIncome(lastExpense.amount)
                            }
                            else {
                                balanceViewModel.plusBalance(lastExpense.amount)
                                balanceViewModel.minusExpense(lastExpense.amount)
                            }
                        }
                    }
                },
                type = priorityType ,
                categoryType = catType,
                setPriority = { type ->
                    priorityType = type
                },
                setCategory = { type ->
                    catType = type
                },
                 onDismiss = {
                    showDialog = false
                }
            )
        }
        SnackbarHost(
            hostState = snackBarHostState ,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(16.dp)
        )
        FloatingActionButton(
            onClick = {
                showDialog = true
            } ,
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(bottom = 8.dp , end =  8.dp) ,
            containerColor = FabColor
        ) {
            Icon(
                imageVector = Icons.Default.Add ,
                contentDescription = "Add transaction" ,
                tint = FabIconColor
            )
        }
    }
}
