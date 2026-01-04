package com.veggie.handler.data.billing

import androidx.room.*
import kotlinx.coroutines.flow.Flow
import com.veggie.handler.data.customer.TransactionType
import com.veggie.handler.data.customer.CustomerTransactionDao
import com.veggie.handler.data.customer.CustomerTransactionEntity

@Dao
interface BillDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBill(bill: BillEntity): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertItems(items: List<BillItemEntity>)

    /**
     * Creates:
     * 1️⃣ Bill
     * 2️⃣ Bill Items
     * 3️⃣ DEBIT transaction for customer
     */
    @Transaction
    suspend fun createBill(
        bill: BillEntity,
        items: List<BillItemEntity>,
        transactionDao: CustomerTransactionDao
    ) {
        val billId = insertBill(bill).toInt()

        insertItems(
            items.map { it.copy(billId = billId) }
        )

        // 🔥 Customer owes money → DEBIT
        transactionDao.insert(
            CustomerTransactionEntity(
                customerId = bill.customerId,
                amount = bill.totalAmount,
                type = TransactionType.DEBIT,
                billId = billId
            )
        )
    }
}