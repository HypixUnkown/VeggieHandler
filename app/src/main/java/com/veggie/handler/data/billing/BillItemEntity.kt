package com.veggie.handler.data.billing

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey
import com.veggie.handler.data.stock.StockEntity

@Entity(
    tableName = "bill_items",
    foreignKeys = [
        ForeignKey(
            entity = BillEntity::class,
            parentColumns = ["id"],
            childColumns = ["billId"],
            onDelete = ForeignKey.CASCADE
        ),
        ForeignKey(
            entity = StockEntity::class,
            parentColumns = ["id"],
            childColumns = ["stockId"],
            onDelete = ForeignKey.RESTRICT
        )
    ],
    indices = [
        Index("billId"),
        Index("stockId")
    ]
)
data class BillItemEntity(

    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val billId: Int,

    val stockId: Int,

    // 📦 Quantity sold
    val quantity: Double,

    // 💰 Price at time of sale (snapshot)
    val pricePerUnit: Double,

    // 💵 quantity * pricePerUnit (stored)
    val totalPrice: Double
)