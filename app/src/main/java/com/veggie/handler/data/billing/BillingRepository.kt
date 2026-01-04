package com.veggie.handler.data.billing

import androidx.room.Transaction
import com.veggie.handler.data.customer.CustomerTransactionDao
import com.veggie.handler.data.customer.CustomerTransactionEntity
import com.veggie.handler.data.stock.StockDao

class BillingRepository(
    private val billDao: BillDao,
    private val stockDao: StockDao,
    private val transactionDao: CustomerTransactionDao
) {

    @Transaction
    suspend fun createBill(
        customerId: Int,
        items: List<BillItemEntity>,
        paidAmount: Double
    ) {
        val totalAmount = items.sumOf {
            it.quantity * it.pricePerUnit
        }

        val billId = billDao.insertBill(
            BillEntity(
                customerId = customerId,
                totalAmount = totalAmount,
                paidAmount = paidAmount
            )
        ).toInt()

        billDao.insertItems(
            items.map { it.copy(billId = billId) }
        )

        // 🔻 Reduce stock
        items.forEach {
            stockDao.reduceStock(it.stockId, it.quantity)
        }

        // 💰 Add customer due
        val due = totalAmount - paidAmount
        if (due != 0.0) {
            transactionDao.insert(
                CustomerTransactionEntity(
                    customerId = customerId,
                    billId = billId,
                    amount = due,
                    note = "Bill #$billId"
                )
            )
        }
    }
}