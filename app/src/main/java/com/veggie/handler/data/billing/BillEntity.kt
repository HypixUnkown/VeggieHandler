package com.veggie.handler.data.billing

import androidx.room.*

@Entity(
    tableName = "bills",
    foreignKeys = [
        ForeignKey(
            entity = com.veggie.handler.data.customer.CustomerEntity::class,
            parentColumns = ["id"],
            childColumns = ["customerId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [
        Index("customerId"),
        Index("createdAt")
    ]
)
data class BillEntity(

    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val customerId: Int,

    // 💰 FINAL amount of this bill (calculated once)
    val totalAmount: Double,

    // 🧾 Optional bill number / display id
    val billNumber: String? = null,

    val createdAt: Long = System.currentTimeMillis()
)