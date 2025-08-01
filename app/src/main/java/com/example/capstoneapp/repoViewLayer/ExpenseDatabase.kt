package com.example.capstoneapp.repoViewLayer

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.capstoneapp.datalayer.Expense


@Database(entities = [Expense::class], version = 14 )
abstract class ExpenseDatabase : RoomDatabase() {
    abstract fun dao() : ExpenseApiInterface

    companion object{
        @Volatile
        private var INSTANCE : ExpenseDatabase? = null

        fun getDatabase(context: Context) : ExpenseDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context ,
                    ExpenseDatabase::class.java ,
                    "expense_database.db"
                )
                    .fallbackToDestructiveMigration()
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}