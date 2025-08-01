package com.example.capstoneapp.screens.screenscomponents


import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import com.example.capstoneapp.R
import com.example.capstoneapp.datalayer.Category
import com.example.capstoneapp.datalayer.Expense
import com.example.capstoneapp.datalayer.ExpenseType
import com.example.capstoneapp.ui.theme.AppBackground
import com.example.capstoneapp.ui.theme.ExpenseColor
import com.example.capstoneapp.ui.theme.ExpenseListBorderColor
import com.example.capstoneapp.ui.theme.FabColor
import com.example.capstoneapp.ui.theme.IncomeColor


@Composable
fun TransactionCard(
    transaction : Expense ,
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 24.dp, vertical = 8.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        )
    ) {
        Row(
            modifier = Modifier.fillMaxWidth()
                .padding(start = 12.dp , end = 12.dp)
        ) {
            AndroidView(
                factory = { ctx ->
                    android.widget.ImageView(ctx).apply {
                        when (transaction.category) {
                            Category.FOOD -> setImageResource(R.drawable.food)
                            Category.TRAVEL -> setImageResource(R.drawable.travel)
                            Category.HEALTH -> setImageResource(R.drawable.health)
                            Category.SHOPPING -> setImageResource(R.drawable.shopping)
                            Category.ENTERTAINMENT -> setImageResource(R.drawable.entertainment)
                            Category.OTHERS -> setImageResource(R.drawable.others)
                        }
                    }
                },
                modifier = Modifier
                    .padding(top = 16.dp)
                    .weight(1f)
                    .size(40.dp)
                    .clip(
                        shape = RoundedCornerShape(10.dp)
                    )
                    .background(
                        color = AppBackground
                    )
            )
            Text(
                text = transaction.description,
                modifier = Modifier.weight(3f).padding(top = 16.dp , start = 16.dp , end = 8.dp ) ,
                color = FabColor
            )
            Text(
                text = "$${transaction.amount}",
                modifier = Modifier.padding(top = 16.dp) ,
                color = if (transaction.type == ExpenseType.INCOME) IncomeColor else ExpenseColor
            )
        }
        Row(
            modifier = Modifier.fillMaxWidth()
                .padding(end = 8.dp)
        ) {
            Spacer(modifier = Modifier.weight(1f))
            Text(
                text = transaction.date,
                modifier = Modifier
                    .padding(start = 8.dp) ,
                color = ExpenseListBorderColor
            )
        }
    }
}