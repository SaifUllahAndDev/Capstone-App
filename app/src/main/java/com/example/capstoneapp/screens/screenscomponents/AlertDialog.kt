package com.example.capstoneapp.screens.screenscomponents


import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.capstoneapp.datalayer.Category
import com.example.capstoneapp.datalayer.ExpenseType


@Composable
fun AlertDialog(
    amount : String ,
    description : String ,
    type: ExpenseType ,
    categoryType : Category ,
    setPriority : ( ExpenseType ) -> Unit ,
    setCategory : ( Category ) -> Unit ,
    onConfirm : ( String , String , ExpenseType , Category) -> Unit ,
    onDismiss : () -> Unit ,
) {
    var addAmount by remember { mutableStateOf(amount) }
    var addDescription by remember { mutableStateOf(description) }

    AlertDialog(
        onDismissRequest = { /*TODO*/ },
        title = {/*TODO*/},
        text = {
            Column {
                TextField(
                    value = addAmount,
                    onValueChange = { newAmount ->
                        addAmount = newAmount
                    },
                    placeholder = { Text("Enter amount") }
                )
                Spacer(modifier = Modifier.height(12.dp))
                TextField(
                    value = addDescription,
                    onValueChange = { newDescription ->
                        addDescription = newDescription
                    },
                    placeholder = { Text("Enter description") }
                )
                Row(
                    modifier = Modifier.fillMaxWidth() ,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    ExpenseType.entries.forEach { entry ->
                        FilterChip(
                            selected = type == entry,
                            onClick = {
                                setPriority(entry)
                            },
                            label = {
                                Text(text = entry.name)
                            }
                        )
                    }
                }
                Row(
                    modifier = Modifier
                        .horizontalScroll(rememberScrollState()) ,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Category.entries.forEach { entry ->
                        FilterChip(
                            selected = categoryType == entry ,
                            onClick = {
                                setCategory(entry)
                            } ,
                            label = {
                                Text(
                                    text = entry.name
                                )
                            }
                        )
                    }
                }
            }
        },
        confirmButton = {
            IconButton(
                onClick = {
                    addAmount = addAmount.trim()
                    addDescription = addDescription.trim()
                    if(addAmount.isNotBlank() && addDescription.isNotBlank()) {
                        onConfirm( addAmount , addDescription , type , categoryType )
                    }
                    else{
                        onDismiss()
                    }
                }
            ) {
                Icon(
                    imageVector = Icons.Default.Check,
                    contentDescription = "Confirm"
                )
            }
        },
        dismissButton = {
            IconButton(
                onClick = {
                    onDismiss()
                }
            ) {
                Icon(
                    imageVector = Icons.Default.Close ,
                    contentDescription = "Cancel"
                )
            }
        }
    )
}