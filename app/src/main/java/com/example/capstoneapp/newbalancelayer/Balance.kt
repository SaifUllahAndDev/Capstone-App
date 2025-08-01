package com.example.capstoneapp.newbalancelayer

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "balance_table")
data class Balance(
    @PrimaryKey val id : Int = 0 ,
    var totalBalance : Int = 0 ,
    var income : Int = 0 ,
    var expense : Int = 0
)
