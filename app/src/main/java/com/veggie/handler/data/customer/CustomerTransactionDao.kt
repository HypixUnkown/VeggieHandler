package com.veggie.handler.data.customer

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface CustomerTransactionDao {

    // 📜 All transactions of one customer
    @Query("""
        SELECT * FROM customer_transactions
        WHERE customerId = :customerId
        ORDER BY timestamp DESC
    """)
    fun getTransactions(customerId: Int): Flow<List<CustomerTransactionEntity>>

    // 💰 Total due of a single customer
    @Query("""
        SELECT COALESCE(SUM(
            CASE 
                WHEN type = 0 THEN amount      -- DEBIT
                WHEN type = 1 THEN -amount     -- CREDIT
                ELSE 0
            END
        ), 0)
        FROM customer_transactions
        WHERE customerId = :customerId
    """)
    fun getCustomerDue(customerId: Int): Flow<Double>

    // 💰 Total due of ALL customers
    @Query("""
        SELECT COALESCE(SUM(
            CASE 
                WHEN type = 0 THEN amount      -- DEBIT
                WHEN type = 1 THEN -amount     -- CREDIT
                ELSE 0
            END
        ), 0)
        FROM customer_transactions
    """)
    fun getAllCustomersTotalDue(): Flow<Double>

    // ➕ Add transaction
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(transaction: CustomerTransactionEntity)

    // ❌ Delete (needed for corrections)
    @Query("DELETE FROM customer_transactions WHERE id = :transactionId")
    suspend fun delete(transactionId: Long)
}