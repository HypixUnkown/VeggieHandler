package com.veggie.handler.data.customer

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "customer_transactions",
    foreignKeys = [
        ForeignKey(
            entity = CustomerEntity::class,
            parentColumns = ["id"],
            childColumns = ["customerId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [
        Index("customerId"),
        Index("billId")
    ]
)
data class CustomerTransactionEntity(

    @PrimaryKey(autoGenerate = true)
    val id: Long = 0L,

    // 🔗 Customer reference
    val customerId: Int,

    // 💰 Always positive
    val amount: Double,

    // DEBIT -> customer owes you (sale)
    // CREDIT -> customer paid you
    val type: TransactionType,

    // 🔗 Optional bill reference
    val billId: Long? = null,

    // 📝 Optional note
    val note: String = "",

    // ⏱️ Transaction time
    val timestamp: Long = System.currentTimeMillis()
)