package com.veggie.handler.ui.stock

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tabelName = "stock")
data class StockItem(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val name: String,
    val quantity: Int,   // number of bags
    val unit: String,
    val weightKg: Double, // weight per bag (kg)
    val buyPrice: Double  // price per kg
) {
    val taxPerBag: Double
        get() = 20.0

    val totalWeight: Double
        get() = weightKg * quantity

    val materialCost: Double
        get() = buyPrice * totalWeight

    val totalTax: Double
        get() = taxPerBag * quantity

    val totalValue: Double
        get() = materialCost + totalTax
}