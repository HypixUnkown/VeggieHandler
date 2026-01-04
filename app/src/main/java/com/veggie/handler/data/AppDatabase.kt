package com.veggie.handler.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.veggie.handler.data.customer.*
import com.veggie.handler.data.stock.StockDao
import com.veggie.handler.data.stock.StockEntity

@Database(
    entities = [
        StockEntity::class,
        CustomerEntity::class,
        CustomerTransactionEntity::class
    ],
    version = 2, // Increment when schema changes
    exportSchema = false
)
@TypeConverters(TransactionTypeConverter::class)
abstract class AppDatabase : RoomDatabase() {

    abstract fun stockDao(): StockDao
    abstract fun customerDao(): CustomerDao
    abstract fun customerTransactionDao(): CustomerTransactionDao

    companion object {

        private const val DB_NAME = "veggie_db"

        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun get(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    DB_NAME
                )
                    // ⚠️ Only for development. Use proper migration in production
                    .fallbackToDestructiveMigration()
                    .build()
                    .also { INSTANCE = it }
            }
        }
    }
}