package com.example.capstoneapp.screens.screenscomponents

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.capstoneapp.ui.theme.FabColor
import com.example.capstoneapp.ui.theme.FabIconColor

@Composable
fun BalanceCard(
    balance : Int?,
    income : Int?,
    expense : Int?
) {

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(48.dp) ,
        colors = CardDefaults.cardColors(
            containerColor = FabColor
        )
    ) {
        Text(
            text = "Total Balance : $balance" ,
            color = FabIconColor ,
            fontSize = 24.sp ,
            modifier = Modifier.padding(8.dp)
        )
        Row(modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
        ) {
            Column {
                Text(
                    text = "Income ▲ ",
                    color = FabIconColor,
                    fontSize = 16.sp
                )
                Text(
                    text = "$income",
                    color = FabIconColor,
                    fontSize = 16.sp
                )
            }
            Spacer(modifier = Modifier.weight(1f))
            Column {
                Text(
                    text = "Expense ▼",
                    color = FabIconColor,
                    fontSize = 16.sp
                )
                Text(
                    text = "$expense",
                    color = FabIconColor,
                    fontSize = 16.sp
                )
            }
        }
    }
}
