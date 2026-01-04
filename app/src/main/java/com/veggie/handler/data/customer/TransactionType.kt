package com.veggie.handler.data.customer

enum class TransactionType {
    DEBIT, // +amount (customer owes)
    CREDIT // -amount (customer paid)
}