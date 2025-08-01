package com.example.capstoneapp.screens.transactionscreencomponents

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import com.example.capstoneapp.ui.theme.FabIconColor
import com.example.capstoneapp.ui.theme.TopBarColor
import com.example.capstoneapp.ui.theme.TopBarContentColor

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TransactionScreenTopBar(
    onNavigateBack : () -> Unit
) {
    CenterAlignedTopAppBar(
        navigationIcon = {
            IconButton(
                onClick = { onNavigateBack() }
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Back to Home Screen" ,
                    tint = TopBarContentColor
                )
            }
        },
        title = {
            Text(
                text = "Transaction List" ,
                color = TopBarContentColor
            )
        } ,
        actions = {
        } ,
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = TopBarColor
        )
    )
}