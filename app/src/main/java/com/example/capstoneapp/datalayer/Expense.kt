package com.example.capstoneapp.datalayer

import androidx.room.Entity
import androidx.room.PrimaryKey


@Entity(tableName = "expenses_table")
data class Expense(
    @PrimaryKey(autoGenerate = true) val id : Int = 0,
    val amount : Int,
    val category : Category = Category.OTHERS,
    val description : String ,
    val date : String = "",
    val type : ExpenseType?
)
