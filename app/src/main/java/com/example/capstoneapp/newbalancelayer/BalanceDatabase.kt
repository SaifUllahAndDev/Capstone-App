package com.example.capstoneapp.newbalancelayer

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Database(entities = [Balance::class] , version = 3 )
abstract class BalanceDatabase : RoomDatabase() {
    abstract fun dao() : BalanceApiInterface

    companion object {
        @Volatile
        private var INSTANCE : BalanceDatabase? = null

        fun getDatabase(context: Context) : BalanceDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext ,
                    BalanceDatabase::class.java ,
                    "balance_database"
                )
                    .fallbackToDestructiveMigration()
                    .addCallback(DatabaseCallBack(context))
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }


    private class DatabaseCallBack(private val context: Context) : Callback() {
        override fun onCreate(db: SupportSQLiteDatabase) {
            super.onCreate(db)

            CoroutineScope(Dispatchers.IO).launch {
                getDatabase(context).dao()
                    .insertBalance(Balance(0 , 0 , 0 , 0))
            }
        }
    }

}