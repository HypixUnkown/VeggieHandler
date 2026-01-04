package com.veggie.handler.data.customer

data class Customer(
    val id: Int = 0,

    val name: String,
    val phone: String,
    val address: String = "",

    // 💰 Outstanding balance (due)
    val dueAmount: Double = 0.0
)