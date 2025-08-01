package com.example.capstoneapp.screens.screenscomponents

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.capstoneapp.datalayer.Expense
import com.example.capstoneapp.ui.theme.AppBackground
import com.example.capstoneapp.ui.theme.ExpenseListBoxColor
import com.example.capstoneapp.ui.theme.FabColor
import com.example.capstoneapp.ui.theme.LabelTextColor
import com.example.capstoneapp.ui.theme.LightPink

@Composable
fun TransactionsList(
    transactions : List<Expense> ,
    onClick : () -> Unit
) {
    if (transactions.isNotEmpty()) {
        Column(
            modifier = Modifier
                .padding(32.dp)
        ) {
            Text(
                text = "View All" ,
                fontWeight = FontWeight.Bold ,
                color = FabColor ,
                modifier = Modifier
                    .clickable(
                        onClick = {
                            onClick()
                        }
                    )
                    .align(Alignment.End)
            )
            Box(
                modifier = Modifier
            ) {
                LazyColumn(
                    modifier = Modifier
                        .height(300.dp)
                        .padding(8.dp)
                        .background(
                            color = AppBackground
                        )
                ) {
                    val limitedList = transactions.take(8)
                    val descendingTransactionsList = limitedList.sortedByDescending { it.date }
                    items(descendingTransactionsList) { trans ->
                        TransactionCard(
                            transaction = trans
                        )
                    }
                }
            }
        }
    }
    else {
        Box(
            modifier = Modifier
                .height(300.dp)
                .fillMaxWidth()
                .padding(32.dp)
                .background(
                    color = ExpenseListBoxColor
                )
                .clip(shape = RoundedCornerShape(24.dp)),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "No Transactions Yet" ,
                fontSize = 32.sp ,
                color = LabelTextColor
            )
        }
    }
}